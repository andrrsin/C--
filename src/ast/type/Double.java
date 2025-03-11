package ast.type;

import semantic.Visitor;

public class Double implements Type{

    public Double(){

    }

    public String toString(){
        String aux = "Double Type";
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
