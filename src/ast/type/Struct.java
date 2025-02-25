package ast.type;

import java.util.List;

public class Struct {
    private List<RecordField> fields;

    public Struct(List<RecordField> fields){
        //DUDA si añadir excepcion but should be syntax analyzer?
        this.fields=fields;
    }
}
