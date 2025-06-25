package ast.type;

import ast.expression.Expression;
import ast.program.Locatable;
import ast.program.VarDefinition;
import semantic.Visitor;

import java.util.List;

public class Function extends AbstractType implements Type{
    public List<VarDefinition> varDefinitions;
    public Type type;

    public Function(Type type, List<VarDefinition> varDefinitions){
        this.type=type;
        this.varDefinitions=varDefinitions;
    }

    public String toString(){
        String aux = "Function Type";
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

    @Override
    public int getNumberOfBytes(){
        return 0;
    }
    @Override
    public Type parenthesis(List<Type> types, Locatable exp){
        if(types.size()>varDefinitions.size())
            return new ErrorType(exp.getLine(),exp.getColumn(),"Too many parameters");
        if(types.size()<varDefinitions.size())
            return new ErrorType(exp.getLine(),exp.getColumn(),"Too few parameters");
        for(int i = types.size()-1;i>=0;i--){
                if(!varDefinitions.get(i).type.sameType(types.get(i)))
                    return new ErrorType(exp.getLine(),exp.getColumn(),"Parameter type does not match");
            }
        return this;
        }

    //What happens when function invocations are  for writing output? My take was for the func invocation to pass the return type of itself
    @Override
    public Type mustBeWritable(Locatable exp){
        return this.type.mustBeWritable(exp);
    }
}

