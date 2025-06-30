package ast.expression;

import ast.program.Locatable;
import ast.type.Type;

public interface Expression extends Locatable {
    public boolean getLvalue();
    public void setLvalue(Boolean lvalue);
    public Type getType();
}
