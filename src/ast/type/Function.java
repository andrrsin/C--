package ast.type;

import ast.program.VarDefinition;
import semantic.Visitor;

import java.util.List;

public class Function implements Type{
    public List<VarDefinition> varDefinitions;
    public Type type;

    public Function(Type type, List<VarDefinition> varDefinitions){
        this.type=type;
        this.varDefinitions=varDefinitions;
    }

    public String toString(){
        String aux = "Function Type";
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
