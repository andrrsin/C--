package program;

import java.util.ArrayList;
import java.util.List;

public class FunctionDefinition extends AbstractLocatable implements Definition{
    private List<VarDefinition> varDefinitions;
    private String name;

    public FunctionDefinition(int line, int column, String name, List<VarDefinition> varDefinitions, Type type){
        super(line,column);
        this.name = name;
        this.varDefinitions = new ArrayList<>(varDefinitions);
        this.type = type;
    }
    @Override
    public String getName() {
        return name;
    }


}
