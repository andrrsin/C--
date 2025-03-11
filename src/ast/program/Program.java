package ast.program;

import semantic.Visitor;

import java.util.ArrayList;
import java.util.List;

public class Program implements ASTNode{
    public List<Definition> definitions;

    public Program(List<Definition> definitions){
        this.definitions = new ArrayList<>(definitions);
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
