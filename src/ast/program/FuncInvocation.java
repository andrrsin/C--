package ast.program;

import ast.expression.AbstractExpression;
import ast.expression.Expression;
import ast.expression.Variable;
import ast.statement.Statement;
import ast.type.Type;
import semantic.Visitor;

import java.util.List;

public class FuncInvocation extends AbstractExpression implements Expression, Statement {
    private Variable variable;
    public List<Expression> invocations;

    public FuncInvocation(int line,int column, Variable variable, List<Expression> invocations){
        super(line,column);
        this.variable = variable;
        this.invocations = invocations;
    }

    public String toString(){
        String aux = "Function Invocation (" + getLine() +", "+ getColumn() +"): "+ variable.getName() + "(";
        for(Expression exp:invocations)
            aux+=exp.toString() + " ";
        return aux;
    }

    public Variable getVariable(){
        return variable;
    }



    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }


    public Type returnType;

    @Override
    public Type getReturnType() {
        return returnType;
    }

    @Override
    public void setReturnType(Type returnType) {
        this.returnType = returnType;
    }
}
