package ast.program;

import ast.expression.Expression;
import ast.expression.Variable;
import ast.statement.Statement;

import java.util.List;

public class FuncInvocation extends AbstractLocatable implements Expression, Statement {
    private Variable variable;
    private List<Expression> invocations;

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
}
