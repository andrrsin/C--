package ast.statement;

import ast.program.Locatable;
import ast.type.Type;

public interface Statement extends Locatable {
    public Type getReturnType();
    public void setReturnType(Type type);
}
