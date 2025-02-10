package program;

public class VarDefinition extends AbstractLocatable implements Definition{
    private String name;

    public VarDefinition(int line, int column, String name, Type type){
        super(line,column);
        this.name = name;
        this.type = type;
    }
    @Override
    public String getName() {
        return name;
    }
}
