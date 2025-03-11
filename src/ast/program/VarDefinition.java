package ast.program;

import ast.type.Type;
import semantic.Visitor;

public class VarDefinition extends AbstractLocatable implements Definition{
    private String name;
    public Type type;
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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
