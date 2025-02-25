package ast.statement;

import ast.program.AbstractLocatable;

public class FuncInvocation extends AbstractLocatable implements Statement {
    public FuncInvocation(int line, int column){
        super(line,column);
    }
}
