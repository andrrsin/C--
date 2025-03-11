package ast.type;

import ast.program.AbstractLocatable;
import ast.program.Locatable;
import semantic.Visitor;

public class RecordField extends AbstractLocatable implements Type, Locatable {
    public Type type;
    private String name;
    public RecordField(int line, int column,Type type, String name){
        super(line,column);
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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
