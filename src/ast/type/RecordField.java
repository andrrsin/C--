package ast.type;

public class RecordField implements Type{
    private Type type;
    private String name;
    public RecordField(Type type, String name){
        this.name=name;
        this.type=type;
    }

    public String getName(){
        return name;
    }

    public String toString(){
        String aux = "RecordField: ";
        aux+= type.toString() + " = " +name.toString();
        return aux;
    }
}
