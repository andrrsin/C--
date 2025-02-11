package expression.literal;

import expression.Expression;
import program.AbstractLocatable;

public class RealLiteral extends AbstractLocatable implements Expression {
    private double value;
    public RealLiteral(int line, int column, double value){
        super(line,column);
        this.value = value;
    }
}
