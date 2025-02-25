package ast.expression;

import ast.program.AbstractLocatable;

import java.util.List;

public class FuncInvocation extends AbstractLocatable implements Expression {
    private Variable variable;
    private List<Expression> invocations;

    public FuncInvocation(int line,int column, Variable variable, List<Expression> invocations){
        super(line,column);
        this.variable = variable;
        this.invocations = invocations;
    }
}
