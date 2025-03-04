package ast.type;

import ast.program.VarDefinition;

import java.util.List;

public class Function implements Type{
    private List<VarDefinition> varDefinitions;
    private Type type;

    public Function(Type type, List<VarDefinition> varDefinitions){
        this.type=type;
        this.varDefinitions=varDefinitions;
    }

    public String toString(){
        String aux = "Function Type";
        return aux;
    }
}
