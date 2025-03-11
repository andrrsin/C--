package ast.type;

import semantic.Visitor;

public class Char implements Type{
    public Char(){

    }

    public String toString(){
        String aux = "Char Type";
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

}
