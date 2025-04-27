package codegeneration;

import ast.program.FunctionDefinition;
import ast.program.Program;
import ast.program.VarDefinition;
import ast.statement.Assignement;
import ast.statement.Read;
import ast.statement.Write;

public class ExecuteCGVisitor extends AbstractCGVisitor<Void,Void>{
    private AddressCGVisitor address;
    private ValueCGVisitor value;
    public ExecuteCGVisitor(String arg) {
        super(arg);
        address = new AddressCGVisitor(arg);
        value = new ValueCGVisitor(arg);
    }

    /*
     * execute[[Read: statement -> expression]]()=
     *      value[[expression]]
     *      <in> expression.type.suffix();
     */
    @Override
    public Void visit(Read statement, Void param) {
        return null;
    }

    /*
     * execute[[Write: statement -> expression]]()=
     *      value[[expression]]
     *      <out> expression.type.suffix();
     */
    @Override
    public Void visit(Write statement, Void param) {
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
        return null;
    }
    /*
     * execute[[VarDefintion: vardefinition -> type ID]]() =
	 *      <' * > type.offset
	 */

    @Override
    public Void visit(VarDefinition program, Void param) {
        return null;
    }
    /*
     * execute[[FuncDefinition: funcdefinition -> type ID vardefinition* statements*]]() =
     *      <' * Parameters:>
     *      execute[[type]]()
	 *      <' * Local Variables:>
     *      vardefinition*.ferEach(varDef -> execute[[varDef]]())
     *      if(vardefinition*.size() > 0)
	 *	        <enter> -vardefinition*.get(vardefinition.size()-1).offset
     */

    @Override
    public Void visit(FunctionDefinition program, Void param) {
        return null;
    }
}
