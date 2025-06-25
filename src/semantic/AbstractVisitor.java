package semantic;

import ast.expression.*;
import ast.expression.literal.CharLiteral;
import ast.expression.literal.IntLiteral;
import ast.expression.literal.RealLiteral;
import ast.program.*;
import ast.statement.*;
import ast.type.Double;
import ast.type.Void;
import ast.type.*;
import symboltable.SymbolTable;

public abstract class AbstractVisitor<TP,TR> implements Visitor<TP,TR>{

    //-----------------Expression---------------
    @Override
    public TR visit(CharLiteral expression, TP param) {

        return null;
    }

    @Override
    public TR visit(IntLiteral expression, TP param) {

        return null;
    }

    @Override
    public TR visit(RealLiteral expression, TP param) {
        return null;
    }

    @Override
    public TR visit(ArithmeticComparison expression, TP param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);

        return null;
    }

    @Override
    public TR visit(ArithmeticExpression expression, TP param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);

        return null;
    }

    @Override
    public TR visit(ArrayIndexer expression, TP param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);


        return null;
    }

    @Override
    public TR visit(Cast expression, TP param) {
        expression.castType.accept(this,param);
        expression.expression.accept(this,param);

        return null;
    }

    @Override
    public TR visit(FieldAccess expression, TP param) {
        expression.expression.accept(this,param);

        return null;
    }

    @Override
    public TR visit(LogicalComparison expression, TP param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);

        return null;
    }

    @Override
    public TR visit(Modulus expression, TP param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);

        return null;
    }

    @Override
    public TR visit(Negation expression, TP param) {
        expression.expression.accept(this,param);

        return null;
    }

    @Override
    public TR visit(UnaryMinus expression, TP param) {
        expression.expression.accept(this,param);

        return null;
    }

    @Override
    public TR visit(Variable expression, TP param) {

        return null;
    }

    @Override
    public TR visit(FuncInvocation expression, TP param) {
        expression.getVariable().accept(this,param);

        for(Expression e2:expression.invocations)
            e2.accept(this,param);

        return null;
    }

    //-----------Program---------------
    @Override
    public TR visit(FunctionDefinition program, TP param) {
        program.type.accept(this,param);

        for(VarDefinition def:program.varDefinitions)
            def.accept(this,param);

        for(Statement stmt:program.statements)
            stmt.accept(this,param);

        return null;
    }

    @Override
    public TR visit(Program program, TP param) {
        for(Definition def:program.varDefinitions)
            def.accept(this,param);
        for(Definition def:program.funcDefinitions)
            def.accept(this,param);
        return null;
    }

    @Override
    public TR visit(VarDefinition program, TP param) {
        program.type.accept(this,param);

        return null;
    }

    //---------------Statements------------
    @Override
    public TR visit(Assignement statement, TP param) {
        statement.left.accept(this,param);
        statement.right.accept(this,param);


        return null;
    }

    @Override
    public TR visit(IfElse statement, TP param) {
        statement.condition.accept(this,param);

        for(Statement stmt:statement.ifBody)
            stmt.accept(this,param);

        for(Statement stmt:statement.elseBody)
            stmt.accept(this,param);
        return null;
    }

    @Override
    public TR visit(Read statement, TP param) {
        statement.expression.accept(this,param);

        return null;
    }

    @Override
    public TR visit(Return statement, TP param) {
        statement.expression.accept(this,param);
        return null;
    }

    @Override
    public TR visit(While statement, TP param) {
        statement.expression.accept(this,param);

        for(Statement stmt:statement.statements)
            stmt.accept(this,param);
        return null;
    }

    @Override
    public TR visit(Write statement, TP param) {
        statement.expression.accept(this,param);

        return null;
    }

    //---------------Type------------------
    @Override
    public TR visit(Array type, TP param) {
        type.type.accept(this,param);
        return null;
    }

    @Override
    public TR visit(Char type, TP param) {
        return null;
    }

    @Override
    public TR visit(Double type, TP param) {
        return null;
    }

    @Override
    public TR visit(ErrorType type, TP param) {
        return null;
    }

    @Override
    public TR visit(Function type, TP param) {
        type.type.accept(this,param);

        for(VarDefinition vd:type.varDefinitions)
            vd.accept(this,param);

        return null;
    }

    @Override
    public TR visit(Int type, TP param) {
        return null;
    }

    @Override
    public TR visit(RecordField type, TP param) {
        type.type.accept(this,param);

        return null;
    }

    @Override
    public TR visit(Struct type, TP param) {
        for(RecordField rf:type.fields)
            rf.accept(this,param);

        return null;
    }

    @Override
    public TR visit(Void type, TP param) {
        return null;
    }
}
