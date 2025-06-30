package ast.expression;

import ast.program.AbstractLocatable;
import ast.program.Definition;
import semantic.Visitor;

public class Variable extends AbstractExpression implements Expression {
    private String name;
    private Definition definition;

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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

    public Definition getDefinition() {
        return definition;
    }

    public void setDefinition(Definition definition) {
        this.definition = definition;
    }


}
