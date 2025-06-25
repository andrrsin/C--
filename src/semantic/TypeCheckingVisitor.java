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

public class TypeCheckingVisitor extends AbstractVisitor<Type,Void>{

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
     * (09) expression1.type = expression2.type.fieldAccess(expression3.name)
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
     * (16) expression.type.returns(statement.returnType)
     * (17) statement*.stream().forEach(st -> st.returnType=type)
     */

    //-----------------Expression---------------
    @Override
    public Void visit(CharLiteral expression, Type returnType) {
        expression.setLvalue(false);

        expression.type = new Char();
        return null;
    }

    @Override
    public Void visit(IntLiteral expression, Type returnType) {
        expression.setLvalue(false);

        expression.type = new Int();
        return null;
    }

    @Override
    public Void visit(RealLiteral expression, Type returnType) {
        expression.setLvalue(false);

        expression.type = new Double();
        return null;
    }

    @Override
    public Void visit(ArithmeticComparison expression, Type returnType) {
        expression.left.accept(this,returnType);
        expression.right.accept(this,returnType);

        expression.setLvalue(false);
        expression.type = expression.left.getType().comparison(expression.right.getType(),expression);
        return null;
    }

    @Override
    public Void visit(ArithmeticExpression expression, Type returnType) {
        expression.left.accept(this,returnType);
        expression.right.accept(this,returnType);

        expression.setLvalue(false);
        expression.type = expression.left.getType().arithmetic(expression.right.getType(),expression);
        return null;
    }

    @Override
    public Void visit(ArrayIndexer expression, Type returnType) {
        expression.left.accept(this,returnType);
        expression.right.accept(this,returnType);

        expression.setLvalue(true);
        expression.type = expression.left.getType().squareBrackets(expression.right.getType(),expression);
        return null;
    }

    @Override
    public Void visit(Cast expression, Type returnType) {
        expression.castType.accept(this,returnType);
        expression.expression.accept(this,returnType);

        expression.setLvalue(false);
        expression.type = expression.castType.cast(expression);
        return null;
    }

    @Override
    public Void visit(FieldAccess expression, Type returnType) {
        expression.expression.accept(this,returnType);

        expression.setLvalue(true);
        expression.type = expression.expression.getType().fieldAccess(expression.getName(),expression);

        return null;
    }

    @Override
    public Void visit(LogicalComparison expression, Type returnType) {
        expression.left.accept(this,returnType);
        expression.right.accept(this,returnType);

        expression.setLvalue(false);
        expression.type = expression.left.getType().logicalComparison(expression.right.getType(),expression);
        return null;
    }


    @Override
    public Void visit(Modulus expression, Type returnType) {
        expression.left.accept(this,returnType);
        expression.right.accept(this,returnType);

        expression.setLvalue(false);
        expression.type = expression.left.getType().modulus(expression.right.getType(),expression);
        return null;
    }

    @Override
    public Void visit(Negation expression, Type returnType) {
        expression.expression.accept(this,returnType);

        expression.setLvalue(false);

        expression.type = expression.expression.getType().negation(expression);
        return null;
    }

    @Override
    public Void visit(UnaryMinus expression, Type returnType) {
        expression.expression.accept(this,returnType);

        expression.setLvalue(false);
        expression.type = expression.expression.getType().unaryMinus(expression);
        return null;
    }

    @Override
    public Void visit(Variable expression, Type returnType) {

        expression.setLvalue(true);

        //TODO:Get nullability
        expression.type = expression.getDefinition().getType();
        return null;
    }
    //expression1.type = expression2.type.parenthesis(expression3*.stream().map(exp->exp.type).toList())
    @Override
    public Void visit(FuncInvocation expression, Type returnType) {
        expression.getVariable().accept(this,returnType);

        for(Expression e2:expression.invocations)
            e2.accept(this,returnType);

        expression.setLvalue(false);
        expression.type = expression.getVariable().getType()
                         .parenthesis(expression.invocations.stream()
                                 .map(Expression::getType).toList(),expression);

        return null;
    }



    //---------------Statements------------
    @Override
    public Void visit(Assignement statement, Type returnType) {
        statement.left.accept(this,returnType);
        statement.right.accept(this,returnType);

        if(!statement.left.getLvalue())
            new ErrorType(statement.left.getLine(),statement.left.getColumn(),"Lvalue required in assignment");
        statement.left.getType().mustBeAssignable(statement.right.getType(),statement);
        return null;
    }



    @Override
    public Void visit(Read statement, Type returnType) {
        statement.expression.accept(this,returnType);

        if(!statement.expression.getLvalue())
            new ErrorType(statement.expression.getLine(),statement.expression.getColumn(),"Lvalue required in read");
        statement.expression.getType().mustBeReadable(statement);
        return null;
    }
    @Override
    public Void visit(Write statement, Type returnType) {
        statement.expression.accept(this,returnType);
        //What happens when function invocations are called? My take was for the func invocation to pass the return type of itself
        statement.expression.getType().mustBeWritable(statement);
        return null;
    }

    @Override
    public Void visit(While statement, Type returnType) {
        statement.expression.accept(this,returnType);
        for(Statement stmt:statement.statements)
            stmt.accept(this,returnType);

        statement.expression.getType().mustBeCondition(statement);
        return null;
    }

    @Override
    public Void visit(IfElse statement, Type returnType) {
        statement.condition.accept(this,returnType);
        for(Statement stmt:statement.ifBody)
            stmt.accept(this,returnType);

        for(Statement stmt:statement.elseBody)
            stmt.accept(this,returnType);

        statement.condition.getType().mustBeCondition(statement);
        return null;
    }

    @Override
    public Void visit(Return statement, Type returnType) {
        statement.expression.accept(this,returnType);
        statement.expression.getType().returns(returnType,statement);
        return null;
    }

    @Override
    public Void visit(FunctionDefinition program, Type returnType) {
        program.type.accept(this,returnType);

        for(VarDefinition def:program.varDefinitions) {

            def.accept(this, returnType);

        }
        for(Statement stmt:program.statements)
            stmt.accept(this,((Function)program.getType()).type);

        return null;
    }




}
