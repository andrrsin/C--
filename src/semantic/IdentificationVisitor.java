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
import symboltable.SymbolTable;

public class IdentificationVisitor extends AbstractVisitor<Void,Void>{
    private SymbolTable symbolTable = new SymbolTable();

    @Override
    public Void visit(Variable expression, Void param) {
        Definition definition = symbolTable.find(expression.getName());
        if(definition==null)
            new ErrorType(expression.getLine(), expression.getColumn(), "The Variable \""+expression.getName()+"\" is not declared");
        expression.setDefinition(definition);
        return null;
    }


    @Override
    public Void visit(FunctionDefinition program, Void param) {
        symbolTable.insert(program);
        symbolTable.set();

        program.type.accept(this,param);



        for(VarDefinition def:program.varDefinitions) {

            def.accept(this, param);

        }

        for(Statement stmt:program.statements)
            stmt.accept(this,param);

        symbolTable.reset();
        return null;
    }

    @Override
    public Void visit(VarDefinition program, Void param) {
        program.type.accept(this,param);

        symbolTable.insert(program);
        return null;
    }

}
