package ast.expression;

import ast.program.Locatable;

public interface Expression extends Locatable {
    public boolean getLvalue();
    public void setLvalue(Boolean lvalue);
}
