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

public class TypeCheckingVisitor implements Visitor<Void,Void>{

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
        for(Expression e2:expression.invocations)
            e2.accept(this,param);

        expression.setLvalue(false);
        return null;
    }

    //-----------Program---------------
    @Override
    public Void visit(FunctionDefinition program, Void param) {
        program.type.accept(this,param);

        for(VarDefinition def:program.varDefinitions)
            def.accept(this,param);

        for(Statement stmt:program.statements)
            stmt.accept(this,param);

        return null;
    }

    @Override
    public Void visit(Program program, Void param) {
        for(Definition def:program.definitions)
            def.accept(this,param);
        return null;
    }

    @Override
    public Void visit(VarDefinition program, Void param) {
        program.type.accept(this,param);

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
    public Void visit(IfElse statement, Void param) {
        statement.condition.accept(this,param);

        for(Statement stmt:statement.ifBody)
            stmt.accept(this,param);

        for(Statement stmt:statement.elseBody)
            stmt.accept(this,param);
        return null;
    }

    @Override
    public Void visit(Read statement, Void param) {
        statement.expression.accept(this,param);

        if(!statement.expression.getLvalue())
            new ErrorType(statement.expression.getLine(),statement.expression.getColumn(),"Lvalue required in read");
        return null;
    }

    @Override
    public Void visit(Return statement, Void param) {
        statement.expression.accept(this,param);
        return null;
    }

    @Override
    public Void visit(While statement, Void param) {
        statement.expression.accept(this,param);

        for(Statement stmt:statement.statements)
            stmt.accept(this,param);
        return null;
    }

    @Override
    public Void visit(Write statement, Void param) {
        statement.expression.accept(this,param);

        return null;
    }

    //---------------Type------------------
    @Override
    public Void visit(Array type, Void param) {
        type.type.accept(this,param);
        return null;
    }

    @Override
    public Void visit(Char type, Void param) {
        return null;
    }

    @Override
    public Void visit(Double type, Void param) {
        return null;
    }

    @Override
    public Void visit(ErrorType type, Void param) {
        return null;
    }

    @Override
    public Void visit(Function type, Void param) {
        type.type.accept(this,param);

        for(VarDefinition vd:type.varDefinitions)
            vd.accept(this,param);

        return null;
    }

    @Override
    public Void visit(Int type, Void param) {
        return null;
    }

    @Override
    public Void visit(RecordField type, Void param) {
        type.type.accept(this,param);

        return null;
    }

    @Override
    public Void visit(Struct type, Void param) {
        for(RecordField rf:type.fields)
            rf.accept(this,param);

        return null;
    }

    @Override
    public Void visit(Void type, Void param) {
        return null;
    }
}
