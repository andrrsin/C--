package type;

import java.util.List;

public class Function implements Type{
    private List<VariableDefinition> varDefinitions;
    private Type type;

    public Function(Type type, List<VariableDefinition> varDefinitions){
        this.type=type;
        this.varDefinitions=varDefinitions;
    }
}
