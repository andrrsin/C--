package codegeneration;

import ast.statement.Read;
import ast.statement.Write;

public class ExecuteCGVisitor extends AbstractCGVisitor<Void,Void>{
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
     *
     */
}
