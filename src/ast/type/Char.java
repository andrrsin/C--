package ast.type;

import ast.expression.Expression;
import ast.program.Locatable;
import semantic.Visitor;

public class Char extends AbstractType implements Type{
    public Char(){

    }

    //usado en code generation
    public String toString(){
        String aux = "Char Type";
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

    @Override
    public Type arithmetic(Type type, Locatable exp){
        if(type instanceof Char)
            return new Int();
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Arithmetic operation with char can only be applied with another char");
    }

    public Type superType(Type type){
        if(type instanceof Double)
            return type;
        else
            return new Int();
    }

    @Override
    public Type modulus(Type type, Locatable exp){
        if(type instanceof Char)
            return new Int();
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Modulus operation with char can only be applied to another char");
    }

    @Override
    public Type comparison(Type type, Locatable exp){
        if(type instanceof Char)
            return new Int();
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Comparison operation with Char can only be applied to another Char");
    }

    @Override
    public Type unaryMinus(Locatable exp){
        return new Int();
    }

    @Override
    public Type cast(Locatable exp){
        return new Char();
    }

    @Override
    public Type mustBeAssignable(Type type,Locatable exp){
        if(type instanceof Char)
            return new Char();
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
        if(type instanceof Char){
            return new Char();
        }
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Return type does not match");
    }
    public boolean sameType(Type type){
        return type instanceof Char;
    }

    @Override
    public int getNumberOfBytes() {
        return 1;
    }

    public String suffix(){
        return "b";
    }
}
