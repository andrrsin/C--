package semantic;

import ast.expression.*;
import ast.expression.literal.CharLiteral;
import ast.expression.literal.IntLiteral;
import ast.expression.literal.RealLiteral;
import ast.program.*;
import ast.statement.*;
import ast.type.*;
import ast.type.Double;
import ast.type.Void;

public class TypeCheckingVisitor extends AbstractVisitor<Void,Void>{

    /* --------------ATTRIBUTE GRAMMAR--------------
     * P:
     * (01) Arithmetic: expression1 -> expression2 expression3
     * (02) ArrayIndexer: expression1 -> expression2 expression3
     * (03) FuncInvocation: expression1 -> expression2 expression3*
     * (04) Modulus: expression1 -> expression2 expression3
     * (05) LogicalComparison: expression1 -> expression2 expression3
     * (06) ArithmeticComparison: expression1 -> expression2 expression3
     * (07) UnaryMinus: expression1 -> expression2
     * (08) Cast: expression1 -> type expression2
     * (09) FieldAccess: expression1 -> expression2 expression3
     *
     * (10) Assignment: statement -> expression1 expression2
     * (11) Read: statement -> expression
     * (12) Write: statement -> expression
     * (13) While: statement1 -> expression statement2
     * (14) IfElse: statement1 -> expression statement2* statement3*
     * (15) FuncInvocation: statement -> expression1 expression2*
     * (16) Return: statement -> expression
     * (17) FuncDefinition: definition -> type ID definition* statement*
     *
     * R:
     * (01) expression1.type = expression2.type.arithmetic(expression3.type)
     * (02) expression1.type = expression2.type.squareBrackets(expression3.type)
     * (03) expression1.type = expression2.type.parenthesis(expression3*.stream().map(exp->exp.type).toList())
     * (04) expression1.type = expression2.type.modulus(expression3.type)
     * (05) expression1.type = expression2.type.logicalComparison(expression3.type)
     * (06) expression1.type = expression2.type.comparison(expression3.type)
     * (07) expression1.type = expression2.type.unaryMinus()
     * (08) expression1.type = type.cast(expression2.type)
     * (09) expression1.type = expression2.type.fieldAccess(expression3.type)
     *
     * (10) expression1.type.mustBeAssignable(expression2.type)
     * (11) expression.type.mustBeReadable()
     * (12) expression.type.mustBeWritable()
     * (13) expression.type.mustBeCondition()
     *      statement2*.stream().forEach(st -> st.returnType=type)
     * (14) expression.type.mustBeCondition()
     *      statement2*.stream().forEach(st -> st.returnType=type)
     *      statement3*.stream().forEach(st -> st.returnType=type)
     * (15) expression1.type.parenthesis(expression2*.stream().map(exp->exp.type).toList())
     * (16) expression.type.return(statement.returnType)
     * (17) statement*.stream().forEach(st -> st.returnType=type)
     */

    //-----------------Expression---------------
    @Override
    public Void visit(CharLiteral expression, Void param) {
        expression.setLvalue(false);
        return null;
    }

    @Override
    public Void visit(IntLiteral expression, Void param) {
        expression.setLvalue(false);
        return null;
    }

    @Override
    public Void visit(RealLiteral expression, Void param) {
        expression.setLvalue(false);
        return null;
    }

    @Override
    public Void visit(ArithmeticComparison expression, Void param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);

        expression.setLvalue(false);
        return null;
    }

    @Override
    public Void visit(ArithmeticExpression expression, Void param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);

        expression.setLvalue(false);
        return null;
    }

    @Override
    public Void visit(ArrayIndexer expression, Void param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);

        expression.setLvalue(true);

        return null;
    }

    @Override
    public Void visit(Cast expression, Void param) {
        expression.castType.accept(this,param);
        expression.expression.accept(this,param);

        expression.setLvalue(false);
        return null;
    }

    @Override
    public Void visit(FieldAccess expression, Void param) {
        expression.expression.accept(this,param);

        expression.setLvalue(true);
        return null;
    }

    @Override
    public Void visit(LogicalComparison expression, Void param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);

        expression.setLvalue(false);
        return null;
    }

    @Override
    public Void visit(Modulus expression, Void param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);

        expression.setLvalue(false);
        return null;
    }

    @Override
    public Void visit(Negation expression, Void param) {
        expression.expression.accept(this,param);

        expression.setLvalue(false);
        return null;
    }

    @Override
    public Void visit(UnaryMinus expression, Void param) {
        expression.expression.accept(this,param);

        expression.setLvalue(false);
        return null;
    }

    @Override
    public Void visit(Variable expression, Void param) {

        expression.setLvalue(true);
        return null;
    }

    @Override
    public Void visit(FuncInvocation expression, Void param) {
        expression.getVariable().accept(this,param);

        for(Expression e2:expression.invocations)
            e2.accept(this,param);

        expression.setLvalue(false);
        return null;
    }



    //---------------Statements------------
    @Override
    public Void visit(Assignement statement, Void param) {
        statement.left.accept(this,param);
        statement.right.accept(this,param);

        if(!statement.left.getLvalue())
            new ErrorType(statement.left.getLine(),statement.left.getColumn(),"Lvalue required in assignment");

        return null;
    }



    @Override
    public Void visit(Read statement, Void param) {
        statement.expression.accept(this,param);

        if(!statement.expression.getLvalue())
            new ErrorType(statement.expression.getLine(),statement.expression.getColumn(),"Lvalue required in read");
        return null;
    }


}
