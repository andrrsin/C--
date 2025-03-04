package ast.program;

import ast.type.Type;

public class VarDefinition extends AbstractLocatable implements Definition{
    private String name;
    private Type type;
    public VarDefinition(int line, int column, String name, Type type){
        super(line,column);
        this.name = name;
        this.type = type;
    }
    @Override
    public String getName() {
        return name;
    }

    public String toString(){
        String aux = "Var Definition (" + getLine() +", "+ getColumn() +")";
        return aux;
    }
}
