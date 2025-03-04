package ast.expression;

import ast.program.AbstractLocatable;

public class Variable extends AbstractLocatable implements Expression {
    private String name;
    public Variable(int line, int column, String name){
        super(line,column);
        this.name = name;
    }

    public String getName(){
        return name;
    }
    public String toString(){
        return "Variable (" + getLine() +", "+ getColumn() +"): "+ name;
    }
}
