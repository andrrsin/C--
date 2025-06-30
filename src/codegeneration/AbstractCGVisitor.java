package codegeneration;

import ast.expression.*;
import ast.expression.literal.CharLiteral;
import ast.expression.literal.IntLiteral;
import ast.expression.literal.RealLiteral;
import ast.program.*;
import ast.statement.*;
import ast.type.*;
import ast.type.Void;
import semantic.Visitor;

public abstract class AbstractCGVisitor<TP,TR> implements Visitor<TP,TR> {
    public CodeGenerator cg;
    public AbstractCGVisitor(String outputfile){
        cg = new CodeGenerator(outputfile);
    }
    //-----------------Expression---------------
    @Override
    public TR visit(CharLiteral expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(IntLiteral expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(RealLiteral expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(ArithmeticComparison expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(ArithmeticExpression expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(ArrayIndexer expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Cast expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(FieldAccess expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(LogicalComparison expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Modulus expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Negation expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(UnaryMinus expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Variable expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(FuncInvocation expression, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    //-----------Program---------------
    @Override
    public TR visit(FunctionDefinition program, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Program program, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(VarDefinition program, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    //---------------Statements------------
    @Override
    public TR visit(Assignement statement, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(IfElse statement, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Read statement, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Return statement, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(While statement, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Write statement, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    //---------------Type------------------
    @Override
    public TR visit(Array type, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Char type, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(ast.type.Double type, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(ErrorType type, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Function type, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Int type, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(RecordField type, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Struct type, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }

    @Override
    public TR visit(Void type, TP param) {
        assert false:"Unsupported Operation";
        return null;
    }
}
