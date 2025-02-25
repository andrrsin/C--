package ast.type;

public class RecordField {
    private Type type;
    private String name;
    public RecordField(Type type, String name){
        this.name=name;
        this.type=type;
    }
}
