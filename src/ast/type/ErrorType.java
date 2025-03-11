package ast.type;

import ast.errorhandler.ErrorHandler;
import ast.program.AbstractLocatable;
import ast.program.Locatable;
import semantic.Visitor;

public class ErrorType extends AbstractLocatable implements Type, Locatable {
    private String message;


    public ErrorType(int line, int column,String message) {
        super(line, column);
        this.message=message;

        ErrorHandler.getInstance().addError(this);
    }

    public String toString(){

        return "ERROR line "+getLine()+":"+ getColumn() +" "+message;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
