package ast.type;

import ast.errorhandler.ErrorHandler;

import java.util.ArrayList;
import java.util.List;

public class Struct implements Type{
    private List<RecordField> fields;

    public Struct(List<RecordField> fields){
        ArrayList<String> ids = new ArrayList<>();
        for(RecordField field:fields){
            if(ids.contains(field.getName()))
                ErrorHandler.getInstance().addError(new ErrorType(0,0,"Structs cannot have any duplicated IDs"));
            ids.add(field.getName());
        }
        this.fields=new ArrayList<>(fields);
    }

    public String toString(){
        String aux = "Struct: [";
        for(RecordField rf:fields){
            aux+= rf.toString();
        }
        return aux+"]";
    }
}
