package ast.type;

import ast.expression.Expression;
import ast.program.Locatable;
import semantic.Visitor;

import java.util.List;

public abstract class AbstractType implements Type{
    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return null;
    }


    public boolean sameType(Type type){
        return false;
    }

    public String suffix(){
        return "";
    }

    public Type superType(Type type){
        return null;
    }

    public Type arithmetic(Type type, Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type squareBrackets(Type type, Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type parenthesis(List<Type> types, Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type modulus(Type type, Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type logicalComparison(Type type, Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type comparison(Type type, Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type unaryMinus(Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type cast(Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type fieldAccess(String name, Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type mustBeAssignable(Type type, Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type mustBeReadable(Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type mustBeWritable(Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type mustBeCondition(Locatable exp) {
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }
    public Type returns(Type type, Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }

    public Type negation(Locatable exp){
        return new ErrorType(exp.getLine(), exp.getColumn(),"This is not a valid type for the operation");
    }

}
