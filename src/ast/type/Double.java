package ast.type;

import ast.expression.Expression;
import ast.program.Locatable;
import semantic.Visitor;

public class Double extends AbstractType implements Type{

    public Double(){

    }

    //Usado para code generation
    public String toString(){
        String aux = "Double Type";
        return aux;
    }

    public Type superType(Type type){
        if(type instanceof Double)
            return type;
        else
            return this;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

    @Override
    public Type arithmetic(Type type, Locatable exp){
        if(type instanceof Double)
            return new Double();
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Arithmetic operation with double can only be applied with another double");

    }
    @Override
    public Type comparison(Type type, Locatable exp){
        if(type instanceof Double)
            return new Int();
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Comparison operation with Double can only be applied to another Double");
    }

    @Override
    public Type unaryMinus(Locatable exp){
        return new Double();
    }

    @Override
    public Type cast(Locatable exp){
        return new Double();
    }

    @Override
    public Type mustBeAssignable(Type type,Locatable exp){
        if(type instanceof Double)
            return new Double();
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Cannot make an assignment with a different type");
    }

    @Override
    public Type mustBeReadable(Locatable exp){
        return new Double();
    }

    @Override
    public Type mustBeWritable(Locatable exp){
        return new Double();
    }

    @Override
    public Type returns(Type type, Locatable exp){
        if(type instanceof Double){
            return new Double();
        }
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Return type does not match");
    }

    public boolean sameType(Type type){
        return type instanceof Double;
    }

    @Override
    public int getNumberOfBytes() {
        return 4;
    }

    public String suffix(){
        return "f";
    }
}
