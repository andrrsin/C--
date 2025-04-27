package ast.program;

import ast.type.Type;

public interface Definition extends Locatable{
    public String getName();
    public Type getType();
    void setScope(int scope);
    int getScope();
    void setOffset(int offset);
    int getOffset();
}
