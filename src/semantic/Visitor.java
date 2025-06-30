package semantic;

import ast.expression.*;
import ast.expression.literal.CharLiteral;
import ast.expression.literal.IntLiteral;
import ast.expression.literal.RealLiteral;
import ast.program.FuncInvocation;
import ast.program.FunctionDefinition;
import ast.program.Program;
import ast.program.VarDefinition;
import ast.statement.*;
import ast.type.*;
import ast.type.Array;
import ast.type.Char;
import ast.type.Double;
import ast.type.ErrorType;
import ast.type.Void;

public interface Visitor<TP,TR> {

    //Expression
    public TR visit(CharLiteral e, TP param);
    public TR visit(IntLiteral e, TP param);
    public TR visit(RealLiteral e, TP param);
    public TR visit(ArithmeticComparison e,TP param);
    public TR visit(ArithmeticExpression e, TP param);
    public TR visit(ArrayIndexer e, TP param);
    public TR visit(Cast e, TP param);
    public TR visit(FieldAccess e, TP param);
    public TR visit(LogicalComparison e,TP param);
    public TR visit(Modulus e,TP param);
    public TR visit(Negation e,TP param);
    public TR visit(UnaryMinus e,TP param);
    public TR visit(Variable e,TP param);

    //Program
    public TR visit(FuncInvocation e, TP param);
    public TR visit(FunctionDefinition e, TP param);
    public TR visit(Program e, TP param);
    public TR visit(VarDefinition e, TP param);

    //Statement
    public TR visit(Assignement e, TP param);
    public TR visit(IfElse e, TP param);
    public TR visit(Read e, TP param);
    public TR visit(Return e, TP param);
    public TR visit(While e, TP param);
    public TR visit(Write e, TP param);

    //Type
    public TR visit(Array e, TP param);
    public TR visit(Char e, TP param);
    public TR visit(Double e, TP param);
    public TR visit(ErrorType e, TP param);
    public TR visit(Function e, TP param);
    public TR visit(Int e, TP param);
    public TR visit(RecordField e, TP param);
    public TR visit(Struct e, TP param);
    public TR visit(Void e, TP param);


}
