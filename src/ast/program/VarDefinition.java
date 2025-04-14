package ast.program;

import ast.type.Type;
import semantic.Visitor;

public class VarDefinition extends AbstractLocatable implements Definition{
    private String name;
    public Type type;
    //annotated AST
    private int scope;
    private int offset;

    public VarDefinition(int line, int column, String name, Type type){
        super(line,column);
        this.name = name;
        this.type = type;
    }
    @Override
    public String getName() {
        return name;
    }

    @Override
    public Type getType() {
        return type;
    }

    @Override
    public void setScope(int scope) {
        this.scope=scope;
    }

    @Override
    public int getScope() {
        return scope;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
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
