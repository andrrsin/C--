package codegeneration;

import ast.expression.Variable;
import semantic.AbstractVisitor;

public class AddressCGVisitor extends AbstractCGVisitor<Void,Void>{
    private ExecuteCGVisitor execute;
    private ValueCGVisitor value;
    public AddressCGVisitor(String arg) {
        super(arg);
    }

    public void setExecute(ExecuteCGVisitor execute) {
        this.execute = execute;
    }

    public void setValue(ValueCGVisitor value) {
        this.value = value;
    }

    /*
         * address[[Variable: expression -> ID]]()=
         *      if(expression.scope!=0){
         *          <push bp>
                    <pushi > + expression.definition.offset
         *          <addi>
         *      }else
         *          <pusha > expression.definition.offset
         */
    @Override
    public Void visit(Variable expression, Void param) {
        cg.addressVar(expression);
        return null;
    }
}
