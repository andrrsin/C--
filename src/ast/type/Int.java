package ast.type;

import ast.expression.Expression;
import ast.program.Locatable;
import semantic.Visitor;

public class Int extends AbstractType implements Type{

    public Int(){

    }

    public String toString(){
        String aux = "Int Type";
        return aux;
    }

    @Override
    public int getNumberOfBytes() {
        return 2;
    }

    public String suffix(){
        return "i";
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

    @Override
    public Type arithmetic(Type type, Locatable exp){
        if(type instanceof Int)
            return new Int();
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Arithmetic operation with int can only be applied with another int");

    }

    @Override
    public Type modulus(Type type, Locatable exp){
        if(type instanceof Int)
            return new Int();
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Modulus operation with Int can only be applied to another Int");
    }

    @Override
    public Type logicalComparison(Type type, Locatable exp){
        if(type instanceof Int)
            return new Int();
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Logical Comparison operation with Int can only be applied to another Int");
    }

    @Override
    public Type comparison(Type type, Locatable exp){
        if(type instanceof Int)
            return new Int();
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Comparison operation with Int can only be applied to another Int");
    }

    @Override
    public Type unaryMinus(Locatable exp){
        return new Int();
    }

    @Override
    public Type negation(Locatable exp){
        return new Int();
    }


    @Override
    public Type cast(Locatable exp){
        return new Int();
    }

    @Override
    public Type mustBeAssignable(Type type,Locatable exp){
        if(type instanceof Int)
            return new Int();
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
    public Type mustBeCondition(Locatable exp){
        return new Int();
    }

    @Override
    public Type returns(Type type, Locatable exp){
        if(type instanceof Int){
            return new Int();
        }
        else
            return new ErrorType(exp.getLine(), exp.getColumn(), "Return type does not match");
    }

    public boolean sameType(Type type){
        return type instanceof Int;
    }
    public Type superType(Type type){
        if(type instanceof Double)
            return type;
        else
            return this;
    }

}
