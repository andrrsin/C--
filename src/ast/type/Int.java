package ast.type;

import semantic.Visitor;

public class Int implements Type{

    public Int(){

    }

    public String toString(){
        String aux = "Int Type";
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
