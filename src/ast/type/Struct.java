package ast.type;

import java.util.List;

public class Struct implements Type{
    private List<RecordField> fields;

    public Struct(List<RecordField> fields){
        this.fields=fields;
    }

    public String toString(){
        String aux = "Struct: [";
        for(RecordField rf:fields){
            aux+= rf.toString();
        }
        return aux+"]";
    }
}
