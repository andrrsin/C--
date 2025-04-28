package codegeneration;

import ast.expression.ArrayIndexer;
import ast.expression.FieldAccess;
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

    /*
     * address[[ArrayIndexer: expression1 -> expression2 expression3]]=
     *      address[[expression2]]
     *      value[[expression3]]
     *      <pushi > expression3.type.offset
     *      <muli>
     *      <addi>
     */
    @Override
    public Void visit(ArrayIndexer expression, Void param) {
        expression.left.accept(this,param);
        expression.right.accept(value,param);
        cg.arrayIndex(expression);
        return null;
    }
    /*
     * address[[FieldAccess:expression1 -> expression2 ID]]=
     *      address[[expression2]]
     *      <pushi > expression2.definition.type.getOffset()
     *      <addi>
     *      <pushi >
     *      <addi>
     */

    @Override
    public Void visit(FieldAccess expression, Void param) {
        expression.expression.accept(this,param);
        cg.fieldAccess(expression);
        return null;
    }
}
