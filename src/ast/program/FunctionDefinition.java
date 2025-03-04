package ast.program;

import ast.expression.Expression;
import ast.statement.Statement;
import ast.type.Function;
import ast.type.Type;

import java.util.ArrayList;
import java.util.List;

public class FunctionDefinition extends AbstractLocatable implements Definition{
    private List<VarDefinition> varDefinitions;
    private String name;
    private Type type;
    private List<Statement> statements;
    public FunctionDefinition(int line, int column, String name, List<VarDefinition> varDefinitions, List<Statement> statements, Function type){
        super(line,column);
        this.name = name;
        this.varDefinitions = new ArrayList<>(varDefinitions);
        this.type = type;
        this.statements=statements;
    }
    @Override
    public String getName() {
        return name;
    }


    public String toString(){
        String aux = "Function Definition (" + getLine() +", "+ getColumn() +")";
        return aux;
    }

}
