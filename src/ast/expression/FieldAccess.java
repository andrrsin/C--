package ast.expression;

import ast.program.AbstractLocatable;
import semantic.Visitor;

public class FieldAccess extends AbstractExpression implements Expression {
    public Expression expression;
    private String name;
    public FieldAccess(int line, int column, Expression expression,String variable){
        super(line,column);
        this.name=variable;
        this.expression=expression;
    }

    public String toString(){
        return "Field Access(" + getLine() +", "+ getColumn() +"): "+expression.toString()+ "." + name;
    }

    public String getName() {
        return name;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
