package ast.type;

import ast.errorhandler.ErrorHandler;
import ast.program.Locatable;
import semantic.Visitor;

import java.util.ArrayList;
import java.util.List;

public class Struct extends AbstractType implements Type{
    public List<RecordField> fields;


    public Struct(List<RecordField> fields){
        ArrayList<String> ids = new ArrayList<>();
        for(RecordField field:fields){
            if(ids.contains(field.getName()))
                new ErrorType(field.getLine(),field.getColumn(),"Duplicated ID \""+field.getName()+"\" in Struct");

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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

    @Override
    public Type fieldAccess(String name, Locatable exp){
        for(RecordField field:fields){
            if(name.equals(field.getName()))
                return field.type;
        }
        return new ErrorType(exp.getLine(), exp.getColumn(), "This field does not exist on the struct");
    }

    @Override
    public int getNumberOfBytes() {
        int aux = 0;
        for(RecordField rf:fields)
            aux+=rf.type.getNumberOfBytes();
        return aux;
    }

    public RecordField getRecordField(String name) {
        for(RecordField rf:fields)
            if(rf.getName().equals(name))
                return rf;
        return null;
    }
}
