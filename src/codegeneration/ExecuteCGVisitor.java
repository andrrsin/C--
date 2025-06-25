package codegeneration;

import ast.program.*;
import ast.statement.*;
import ast.type.Function;

public class ExecuteCGVisitor extends AbstractCGVisitor<ExecuteCGVisitor.ExecuteDTO, Void>{
    private AddressCGVisitor address;
    private ValueCGVisitor value;
    private int labelnum=0;
    public record ExecuteDTO(int bytesLocals,int bytesParams,int bytesReturn){
    }
    public ExecuteCGVisitor(String arg) {
        super(arg);
    }

    public void setAddress(AddressCGVisitor address) {
        this.address = address;
    }

    public void setValue(ValueCGVisitor value) {
        this.value = value;
    }

    /*
     * execute[[Read: statement -> expression]]()=
     *      value[[expression]]
     *      <in> expression.type.suffix();
     */
    @Override
    public Void visit(Read statement, ExecuteDTO param) {

        statement.expression.accept(address,null);
        cg.read(statement);
        return null;
    }

    /*
     * execute[[Write: statement -> expression]]()=
     *      value[[expression]]
     *      <out> expression.type.suffix();
     */
    @Override
    public Void visit(Write statement, ExecuteDTO param) {
        statement.expression.accept(value,null);
        cg.write(statement);
        return null;
    }

    /*
     * execute[[Assignment: statement -> expression1 expression2]]()=
     *      address[[expression1]]
     *      value[[expression2]]
     *      <store> expression2.type.suffix
     */

    @Override
    public Void visit(Assignement statement, ExecuteDTO param) {
        statement.left.accept(address,null);
        statement.right.accept(value,null);
        cg.assignment(statement);
        return null;
    }

    /*
     *  execute[[Program: program -> vardefinition* funcdefinition*]]() =
	 *	    <' * Global Variables:>
     *      vardefinition*.forEach(vd -> execute[[vd]]())
     *      <' Invocation to the main function>
     *      <call main>
     *      <halt>
     *      funcdefinition*.forEach(fd -> execute[[fd]]())
     */
    @Override
    public Void visit(Program program, ExecuteDTO param) {
        cg.program(program);
        program.varDefinitions.forEach(def->def.accept(this,param));
        cg.initMain();
        program.funcDefinitions.forEach(def->{cg.line(def);def.accept(this,param);});

        return null;
    }
    /*
     * execute[[VarDefintion: vardefinition -> type ID]]() =
	 *      <' * > type.offset
	 */

    @Override
    public Void visit(VarDefinition program, ExecuteDTO param) {
        cg.varDef(program);
        return null;
    }

    /*
     * execute[[FuncDefinition: funcdefinition -> type ID vardefinition* statement*]]() =
     *      ID.name<:>
     *      <' * Parameters:>
     *      execute[[type]]()
	 *      <' * Local Variables:>
     *      vardefinition*.ferEach(varDef -> execute[[varDef]]())
     *      int bytesLocals = -vardefinition*.getLast().offset
     *      if(vardefinition*.size() > 0)
	 *	        <enter> bytesLocals
	 *      int bytesParams = type.parameters.stream().mapToInt(
     *          param -> param.type.numberOfBytes() ).sum();
     *      int bytesReturn=type.returnType.numberOfBytes();
	 *      statement*.forEach(st->execute[[st]])
	 *      if (type.returnType instanceof VoidType)
     *          // no explicit return statement
     *          ret bytesReturn , bytesLocals , bytesParams
     */
    @Override
    public Void visit(FunctionDefinition program, ExecuteDTO param) {

        cg.initFuncDef(program);
        ((Function) program.type).varDefinitions.forEach(vd->vd.accept(this,param));
        cg.localVariable();
        program.varDefinitions.forEach(vd->vd.accept(this,param));
        int bytesLocals;

        if(!program.varDefinitions.isEmpty())
            bytesLocals=-(program.varDefinitions.getLast().getOffset());
        else
            bytesLocals = 0;

        cg.fundef(program);
        int bytesParams = ((Function) program.type).varDefinitions.stream().mapToInt(
                parm -> parm.type.getNumberOfBytes()).sum();
        int bytesReturn = ((Function) program.type).type.getNumberOfBytes();
        program.statements.forEach(st->{cg.line(st);st.accept(this,new ExecuteDTO(bytesLocals,bytesParams,bytesReturn));});
        if(((Function) program.type).type instanceof ast.type.Void)
            cg.returns(bytesReturn,bytesLocals,bytesParams);
        return null;
    }
    /*
     * execute[[IfElse: statement -> expression statement1* statement2*]]()=
     *      value[[expression]]
     *      <jz label0>
     *      statement1*.forEach(stm->execute[[stm]])
     *      <jmp label1>
     *      <label0:>
     *      statement2*.forEach(stm->execute[[stm]])
     *      <label1:>
     */
    @Override
    public Void visit(IfElse statement, ExecuteDTO param) {
        int label = labelnum;
        labelnum+=2;
        statement.condition.accept(value,null);
        cg.condition(label);
        cg.body();
        statement.ifBody.forEach(stm->{cg.line(stm);stm.accept(this,param);});
        cg.jump(label+1);
        cg.createLabel(label);
        statement.elseBody.forEach(stm->{cg.line(stm);stm.accept(this,param);});
        cg.createLabel(label+1);
        return null;
    }

    /*
     * execute[[While: while -> expression statement*]]()=
     *      <label0:>
     *      value[[expression]]
     *      <jz label1>
     *      statement*.forEach(stm->execute[[stm]])
     *      <jmp label0>
     *      <label1:>
     */

    @Override
    public Void visit(While statement, ExecuteDTO param) {
        int label = labelnum;
        labelnum+=2;
        cg.createLabel(label);
        statement.expression.accept(value,null);
        cg.condition(label+1);
        cg.body();
        statement.statements.forEach(stm->{cg.line(stm);stm.accept(this,param);});
        cg.jump(label);
        cg.createLabel(label+1);
        return null;
    }
    /*
     * execute[[FuncInvocation: statement -> expression1 expression2*]]=
     *      expression2*.forEach(exp->value[[exp]])
     *      <call > expression1.name
     *      if(!(expresion1.type.returnType instanceof Void))
     *          <pop> expression1.type.returntype.suffix()
     */

    @Override
    public Void visit(FuncInvocation statement, ExecuteDTO param) {
        statement.invocations.forEach(exp->exp.accept(value,null));
        cg.call(statement.getVariable().getName());
        if(!(((Function) statement.getVariable().type).type instanceof ast.type.Void))
            cg.pop(((Function) statement.getVariable().type).type.suffix());
        return null;
    }
    /*
     * execute[[Return: statement -> exp]]()=
     *      value[[exp]]
     *      <ret >
     */

    @Override
    public Void visit(Return statement, ExecuteDTO param) {
        statement.expression.accept(value,null);
        cg.returns(param.bytesReturn,param.bytesLocals,param.bytesParams);
        return null;
    }
}
