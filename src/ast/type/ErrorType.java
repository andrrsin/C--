package ast.type;

import ast.program.AbstractLocatable;
import ast.program.Locatable;

public class ErrorType extends AbstractLocatable implements Type, Locatable {
    private String message;


    public ErrorType(int line, int column,String message) {
        super(line, column);
        this.message=message;
    }

    public String toString(){

        return "ERROR line "+getLine()+":"+ getColumn() +" "+message;
    }
}
