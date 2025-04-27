package ast.type;

import ast.expression.Expression;
import ast.program.AbstractLocatable;
import ast.program.Locatable;
import semantic.Visitor;

import java.util.List;

public class RecordField extends AbstractLocatable implements Type, Locatable {
    public Type type;
    private String name;
    public Type returnType;
    private int offset;

    public RecordField(int line, int column,Type type, String name){
        super(line,column);
        this.name=name;
        this.type=type;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public String getName(){
        return name;
    }

    public String toString(){
        String aux = "RecordField: ";
        aux+= type.toString() + " = " +name.toString();
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

    public Type getReturnType() {
        return returnType;
    }

    public void setReturnType(Type returnType) {
        this.returnType = returnType;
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

    public Type negation(Locatable exp){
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

    @Override
    public int getNumberOfBytes() {
        return type.getNumberOfBytes();
    }

    @Override
    public boolean sameType(Type type) {
        return false;
    }

    @Override
    public String suffix() {
        return "";
    }

    @Override
    public Type superType(Type type) {
        return null;
    }
}
