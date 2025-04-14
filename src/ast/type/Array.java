package ast.type;

import ast.expression.Expression;
import ast.program.Locatable;
import semantic.Visitor;

public class Array extends AbstractType implements Type{
    public Type type;
    private int size;
    private Array(Type type, int size){
        this.size=size;
        this.type=type;
    }

    public static Array create(Type type, int size){
        if(type instanceof Array)
            return new Array(new Array(((Array) type).type,size),((Array) type).size);
        return  new Array(type,size);
    }

    public String toString(){
        String aux = "Array: ";
        aux+= type.toString() + "[" + size + "]";
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

    @Override
    public Type squareBrackets(Type type, Locatable exp){
        if(type instanceof Int)
            return this;
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Array size must be specified with an integer");
    }

    @Override
    public int getNumberOfBytes() {
        return type.getNumberOfBytes()*size;
    }
}
