package expression.literal;

import expression.Expression;
import program.AbstractLocatable;

public class IntLiteral extends AbstractLocatable implements Expression {
    private int value;
    public IntLiteral(int line, int column, int value){
        super(line,column);
        this.value = value;
    }
}
