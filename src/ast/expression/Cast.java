package ast.expression;

import ast.program.AbstractLocatable;
import ast.type.Type;
import semantic.Visitor;

public class Cast extends AbstractExpression implements Expression {
    public Expression expression;
    public Type castType;

    public Cast(int line, int column, Type castType,Expression expression){
        super(line,column);
        this.castType=castType;
        this.expression=expression;
    }

    public String toString(){
        return  "Cast (" + getLine() +", "+ getColumn() +"): ("+ castType.toString() + ") " + expression.toString();
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
