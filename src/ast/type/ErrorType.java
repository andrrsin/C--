package ast.type;

import ast.errorhandler.ErrorHandler;
import ast.expression.Expression;
import ast.program.AbstractLocatable;
import ast.program.Locatable;
import semantic.Visitor;

import java.util.List;

public class ErrorType extends AbstractLocatable implements Type, Locatable {
    private String message;


    public ErrorType(int line, int column,String message) {
        super(line, column);
        this.message=message;

        ErrorHandler.getInstance().addError(this);
    }

    public String toString(){

        return "ERROR line "+getLine()+":"+ getColumn() +" "+message;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

    public int getNumberOfBytes(){return 0;}
    public boolean sameType(Type type){return false;}

    @Override
    public String suffix() {
        return "";
    }

    @Override
    public Type superType(Type type) {
        return null;
    }

    public Type arithmetic(Type type, Locatable exp){
        return null;
    }
    public Type squareBrackets(Type type, Locatable exp){
        return null;
    }
    public Type parenthesis(List<Type> types, Locatable exp){
        return null;
    }
    public Type modulus(Type type, Locatable exp){
        return null;
    }
    public Type logicalComparison(Type type, Locatable exp){
        return null;
    }
    public Type comparison(Type type, Locatable exp){
        return null;
    }
    public Type unaryMinus(Locatable exp){
        return null;
    }
    public Type negation(Locatable exp){
        return null;
    }
    public Type cast(Locatable exp){
        return null;
    }
    public Type fieldAccess(String type, Locatable exp){
        return null;
    }
    public Type mustBeAssignable(Type type, Locatable exp){
        return null;
    }
    public Type mustBeReadable(Locatable exp){
        return null;
    }
    public Type mustBeWritable(Locatable exp){
        return null;
    }
    public Type mustBeCondition(Locatable exp) {
        return null;
    }
    public Type returns(Type type, Locatable exp){
        return null;
    }
}
