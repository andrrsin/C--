package ast.program;

import java.util.ArrayList;
import java.util.List;

public class Program implements ASTNode{
    private List<Definition> definitions;

    public Program(List<Definition> definitions){
        this.definitions = new ArrayList<>(definitions);
    }

    public String toString(){
        String aux = "Program: ";
        return aux;
    }

}
