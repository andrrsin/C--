package codegeneration;

import ast.program.Definition;
import ast.program.FunctionDefinition;
import ast.program.Program;
import ast.program.VarDefinition;
import ast.statement.*;
import ast.type.Function;

public class ExecuteCGVisitor extends AbstractCGVisitor<Void,Void>{
    private AddressCGVisitor address;
    private ValueCGVisitor value;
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
    public Void visit(Read statement, Void param) {
        statement.expression.accept(address,param);
        cg.read(statement);
        return null;
    }

    /*
     * execute[[Write: statement -> expression]]()=
     *      value[[expression]]
     *      <out> expression.type.suffix();
     */
    @Override
    public Void visit(Write statement, Void param) {
        statement.expression.accept(value,param);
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
    public Void visit(Assignement statement, Void param) {
        statement.left.accept(address,param);
        statement.right.accept(value,param);
        cg.assignment(statement);
        return null;
    }

    /*
     *  execute[[Program: program -> vardefinition* funcdefinition*]]() =
	 *	    <' * Global Variables:>
     *      vardefinition*.forEach(vd -> execute[[vd]]())
     *      funcdefinition*.forEach(fd -> execute[[fd]]())
     */
    @Override
    public Void visit(Program program, Void param) {
        cg.program(program);
        program.definitions.forEach(def->def.accept(this,param));
        return null;
    }
    /*
     * execute[[VarDefintion: vardefinition -> type ID]]() =
	 *      <' * > type.offset
	 */

    @Override
    public Void visit(VarDefinition program, Void param) {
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
     *      if(vardefinition*.size() > 0)
	 *	        <enter> -vardefinition*.get(vardefinition.size()-1).offset
	 *      statement*.forEach(st->execute[[st]])
     */
    @Override
    public Void visit(FunctionDefinition program, Void param) {
        //TODO: Posible eliminacion/añadir a Program
        if(program.getName().equals("main")){
            cg.initMain();
        }

        cg.initFuncDef(program);
        ((Function) program.type).varDefinitions.forEach(vd->vd.accept(this,param));
        cg.localVariable();
        program.varDefinitions.forEach(vd->vd.accept(this,param));
        cg.fundef(program);
        program.statements.forEach(st->st.accept(this,param));
        return null;
    }
    /*
     * execute[[IfElse: statement -> expression statement1* statement2*]]()=
     *      value[[expression]]
     *      <jz label1>
     *      statement1*.forEach(stm->execute[[stm]])
     *      <label1:>
     *      statement2*.forEach(stm->execute[[stm]])
     */
    @Override
    public Void visit(IfElse statement, Void param) {
        statement.condition.accept(value,param);
        cg.condition(1);
        statement.ifBody.forEach(stm->stm.accept(this,param));
        cg.createLabel(1);
        statement.elseBody.forEach(stm->stm.accept(this,param));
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
    public Void visit(While statement, Void param) {
        cg.createLabel(0);
        statement.expression.accept(value,param);
        cg.condition(1);
        statement.statements.forEach(stm->stm.accept(this,param));
        cg.jump("label0");
        cg.createLabel(1);
        return null;
    }
    /*
     * execute[[FuncInvocation: statement -> expression1 expression2*]]=
     *      expression2*.forEach(exp->value[[exp]])
     *      <call > expression1.name
     *      if(!(expresion1.type.returnType instanceof Void))
     *          <pop> expression1.type.returntype.suffix()
     */

    /*
     * execute[[Return: statement -> exp]]()=
     *      value[[exp]]
     *      <ret >
     */



}
