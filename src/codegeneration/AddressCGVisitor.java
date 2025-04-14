package codegeneration;

import ast.expression.Variable;
import semantic.AbstractVisitor;

public class AddressCGVisitor extends AbstractCGVisitor<Void,Void>{
    /* //TODO: check scope
     * address[[Variable: expression -> ID]]()=
     *      <pusha > expression.definition.offset
     */
    @Override
    public Void visit(Variable expression, Void param) {
        return null;
    }
}
