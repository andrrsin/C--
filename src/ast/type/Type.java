package ast.type;

import ast.expression.Expression;
import ast.program.ASTNode;
import ast.program.Locatable;

import java.util.List;

public interface Type extends ASTNode {
    public int getNumberOfBytes();

    public Type arithmetic(Type type, Locatable expression);
    public Type squareBrackets(Type type, Locatable expression);
    public Type parenthesis(List<Type> types, Locatable expression);
    public Type modulus(Type type, Locatable expression);
    public Type logicalComparison(Type type, Locatable expression);
    public Type comparison(Type type, Locatable expression);
    public Type unaryMinus(Locatable expression);
    public Type negation(Locatable expression);
    public Type cast(Locatable expression);
    public Type fieldAccess(String name, Locatable expression);
    public Type mustBeAssignable(Type type, Locatable expression);
    public Type mustBeReadable(Locatable expression);
    public Type mustBeWritable(Locatable expression);
    public Type mustBeCondition(Locatable expression);
    public Type returns(Type type, Locatable expression);
    public boolean sameType(Type type);

    public String suffix();
    public Type superType(Type type);
}
