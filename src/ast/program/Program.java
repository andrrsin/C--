package ast.program;

import semantic.Visitor;

import java.util.ArrayList;
import java.util.List;

public class Program implements ASTNode{
    public List<Definition> varDefinitions;
    public List<Definition> funcDefinitions;
    public String file = "";
    public Program(List<Definition> definitions){

        //this.definitions = new ArrayList<>(definitions);
        this.funcDefinitions = new ArrayList<>();
        this.varDefinitions = new ArrayList<>();
        for(Definition def:definitions)
            if(def instanceof VarDefinition)
                varDefinitions.add(def);
            else
                funcDefinitions.add(def);
    }

    public String toString(){
        String aux = "Program: ";
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

}
