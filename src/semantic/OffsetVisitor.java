package semantic;

import ast.program.Definition;
import ast.program.FunctionDefinition;
import ast.program.VarDefinition;
import ast.statement.Statement;
import ast.type.Function;
import ast.type.RecordField;
import ast.type.Struct;

public class OffsetVisitor extends AbstractVisitor<Void, Void> implements  Visitor<Void,Void>{
    private int globalOffset = 0;
    /* Global Offset
     * P:
     * (1) FuncDefinition: definition -> type ID definition* statement*
     * (2) VarDefinition:  definition -> type ID
     * (3) Function: type1 -> type2 definition*
     * (4) Struct: type1 -> recordField*
     * R:
     * (1) int numberOfBytes = 0;
     *     for(Definition def:defintion*) {
     *         numberOfBytes += type.numberOfBytes
     *         def.offset -= numberOfBytes
     *     };
     * (2) if(scope == 0) {
     *          definition.offset = globalOffset
     *          globalOffset += type.getNumberOfBytes()
     *     }
     * (3) int numberOfBytes = 0;
     *     for(int i = definition*.size();i>=0;i--){
     *          definition*.get(i).offset += 4 + numberOfBytes
     *          numberOfBytes+=definition*.get(i).type.getNumberOfBytes()
     *     }
     * (4) int numberOfBytes = 0;
     *     for(RecordField rf:recordField*){
     *        rf.offset = numberOfBytes
     *        numberOfBytes += rf.type.getNumberOfBytes()
     *     }
     */

    @Override
    public Void visit(FunctionDefinition funcDefinition, Void param){
        funcDefinition.type.accept(this,param);

        for(VarDefinition def:funcDefinition.varDefinitions)
            def.accept(this,param);

        for(Statement stmt:funcDefinition.statements)
            stmt.accept(this,param);

        int numberOfBytes = 0;

        for(Definition def: funcDefinition.varDefinitions){
            numberOfBytes += def.getType().getNumberOfBytes();
            def.setOffset(-numberOfBytes);
        }
        return null;
    }

    @Override
    public Void visit(VarDefinition vdef, Void param) {
        vdef.type.accept(this,param);

        if (vdef.getScope() == 0) {
            vdef.setOffset(globalOffset);
            globalOffset += vdef.type.getNumberOfBytes();
        }
        return null;
    }

    @Override
    public Void visit(Function function, Void param) {
        function.type.accept(this,param);

        for(VarDefinition vd:function.varDefinitions)
            vd.accept(this,param);

        int numberOfBytes = 0;
        for(int i = function.varDefinitions.size()-1;i>=0;i--){
            function.varDefinitions.get(i).setOffset(+4 + numberOfBytes);
            numberOfBytes+=function.varDefinitions.get(i).type.getNumberOfBytes();
        }
        return null;
    }

    @Override
    public Void visit(Struct struct, Void param) {
//        for(RecordField rf:struct.fields)
//            rf.accept(this,param);
        int numberOfBytes = 0;
        for(RecordField rf:struct.fields){
        rf.setOffset(numberOfBytes);
        numberOfBytes += rf.type.getNumberOfBytes();
        }
        return null;
    }
}
