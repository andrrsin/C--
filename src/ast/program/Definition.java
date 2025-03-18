package ast.program;

public interface Definition extends Locatable{
    public String getName();

    void setScope(int scope);
    int getScope();
}
