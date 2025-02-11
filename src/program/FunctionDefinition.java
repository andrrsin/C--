package program;

import statement.Statement;
import type.Type;

import java.util.ArrayList;
import java.util.List;

public class FunctionDefinition extends AbstractLocatable implements Definition{
    private List<VarDefinition> varDefinitions;
    private String name;
    private Type type;
    private List<Statement> statements;
    public FunctionDefinition(int line, int column, String name, List<VarDefinition> varDefinitions, List<Statement> statements, Type type){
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


}
