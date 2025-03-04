package ast.expression.literal;

import ast.expression.Expression;
import ast.program.AbstractLocatable;

public class CharLiteral extends AbstractLocatable implements Expression {
    private char value;
    public CharLiteral(int line, int column, char value){
        super(line,column);
        this.value = value;
    }

    public String toString(){
        return  "Char Literal (" + getLine() +", "+ getColumn() +"): " + Character.toString(value);
    }

}
