package ast.program;

import ast.expression.Expression;
import ast.statement.Statement;
import ast.type.Function;
import ast.type.Type;
import semantic.Visitor;

import java.util.ArrayList;
import java.util.List;

public class FunctionDefinition extends AbstractLocatable implements Definition{
    public List<VarDefinition> varDefinitions;
    private String name;
    public Type type;
    public List<Statement> statements;
    public FunctionDefinition(int line, int column, String name, List<VarDefinition> varDefinitions, List<Statement> statements, Function type){
        super(line,column);
        this.name = name;
        this.varDefinitions = new ArrayList<>(varDefinitions);
        this.type = type;
        this.statements=statements;
    }
    @Override
    public String getName() {
        return name;
    }


    public String toString(){
        String aux = "Function Definition (" + getLine() +", "+ getColumn() +")";
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

}
