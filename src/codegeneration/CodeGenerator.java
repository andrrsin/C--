package codegeneration;

import ast.expression.*;
import ast.program.FunctionDefinition;
import ast.program.Locatable;
import ast.program.Program;
import ast.program.VarDefinition;
import ast.statement.Assignement;
import ast.statement.Read;
import ast.statement.Write;
import ast.type.RecordField;
import ast.type.Struct;
import ast.type.Type;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CodeGenerator {

    private BufferedWriter outputFile;
    private String location;
    public CodeGenerator(String output) {
        File file = new File(output);
        try {

            if(!file.createNewFile()){

                FileWriter myWriter = new FileWriter(output);
                myWriter.write("");
                myWriter.close();
            }

            this.outputFile = new BufferedWriter(new FileWriter(output,true));
            this.location=output;
        } catch (IOException e) {

            throw new RuntimeException("Output File could not be created correctly");

        }
    }

    private void appendCode(String code){
        try {
            this.outputFile=new BufferedWriter(new FileWriter(location,true));
            this.outputFile.append(code);
            this.outputFile.close();

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Error while writing the output file");
        }
    }


    public void push(int value) {
        String code = "pushi " + value+"\n";
        appendCode(code);
    }

    public void push(double value) {
        String code = "pushf " + value+"\n";
        appendCode(code);
    }

    public void push(char value) {
        String code = "pushb " + (int) value+"\n";
        appendCode(code);
    }

    public void load(String suffix) {
        String code = "load"+suffix+"\n";
        appendCode(code);
    }

    public void addressVar(Variable expression) {
        String code = "";
        if(expression.getDefinition().getScope()!=0){
            code += "push bp\n";
            code += "pushi "+expression.getDefinition().getOffset()+"\n";
            code += "addi\n";
        }
        else
            code+= "pusha "+expression.getDefinition().getOffset()+"\n";
        appendCode(code);
    }

    public void convert(Type original, Type objective) {
        if(!original.sameType(objective)){
            if(original.toString().equals("Char Type") && objective.toString().equals("Double Type") ||
            original.toString().equals("Double Type") && objective.toString().equals("Char Type")){
                String code = original.suffix()+"2i\n";
                code+="i2"+objective.suffix()+"\n";
                appendCode(code);
            }else{
                String code = original.suffix()+"2"+objective.suffix()+"\n";
                appendCode(code);
        }
        }
    }

    public void arithmetic(ArithmeticExpression expression) {
        String code = "";
        switch(expression.operator){
            case("+"):
                code+="add"+expression.type.suffix()+"\n";
                break;
            case("-"):
                code+="sub"+expression.type.suffix()+"\n";
                break;
            case("*"):
                code+="mul"+expression.type.suffix()+"\n";
                break;
            case("/"):
                code+="div"+expression.type.suffix()+"\n";
                break;
        }
        appendCode(code);
    }

    public void modulus(Modulus expression) {
        String code = "mod"+expression.type.suffix()+"\n";
        appendCode(code);
    }

    public void logicalComparison(LogicalComparison expression) {
        String code = "";
        switch(expression.operator){
            case("&&"):
                code+="and\n";
                break;
            case("||"):
                code+="or\n";
                break;
         default:
            assert false:"Error while generating code";
	    }
        appendCode(code);
    }

    public void negation() {
        appendCode("not\n");
    }

    public void arithmeticComparison(ArithmeticComparison expression,Type superType) {
        String code = "";

        switch (expression.operator) {
            case ">":
                code += "gt" + superType.suffix() + "\n";
                break;
            case "<":
                code += "lt" + superType.suffix() + "\n";
                break;
            case ">=":
                code += "ge" + superType.suffix() + "\n";
                break;
            case "<=":
                code += "le" + superType.suffix() + "\n";
                break;
            case "==":
                code += "eq" + superType.suffix() + "\n";
                break;
            case "!=":
                code += "ne" + superType.suffix() + "\n";
                break;
        }
        appendCode(code);
    }

    public void read(Read statement) {
        appendCode("in"+statement.expression.getType().suffix()+"\n");
        //duda
        appendCode("store"+statement.expression.getType().suffix()+"\n");
    }

    public void write(Write statement) {
        appendCode("out"+statement.expression.getType().suffix()+"\n");
    }

    public void assignment(Assignement statement) {
        appendCode("store"+statement.right.getType().suffix()+"\n");
    }

    public void program(Program program) {
        appendCode("' * Global Variables:\n");
        

    }

    /*
     * execute[[VarDefintion: vardefinition -> type ID]]() =
     *      <' * > type.offset
     */
    public void varDef(VarDefinition program) {
        appendCode("' * "+program.type+" "+program.getName()+" (offset "+program.getOffset()+")\n");
    }

    /*
     * execute[[FuncDefinition: funcdefinition -> type ID vardefinition* statements*]]() =
     *      <' * Parameters:>
     *      execute[[type]]()
     *      <' * Local Variables:>
     *      vardefinition*.ferEach(varDef -> execute[[varDef]]())
     *      if(vardefinition*.size() > 0)
     *	        <enter> -vardefinition*.get(vardefinition.size()-1).offset
     */
    public void initFuncDef(FunctionDefinition def) {
        appendCode(def.getName()+":\n");
        appendCode("' * Parameters:\n");
    }

    public void localVariable() {
        appendCode("' * Local Variables:\n");
    }

    public void fundef(FunctionDefinition program) {
        if(program.varDefinitions.size()>0)
            appendCode("enter "+-program.varDefinitions.getLast().getOffset()+"\n");
    }

    public void initMain() {
        appendCode("' Invocation to the main function\n"+
                "call main\n"+
                "halt\n");
    }

    /*
     * address[[ArrayIndexer: expression1 -> expression2 expression3]]=
     *      address[[expression2]]
     *      value[[expression3]]
     *      <pushi > expression1.type.numofBytes
     *      <muli>
     *      <addi>
     */
    public void arrayIndex(ArrayIndexer expression) {
        String code = "pushi "+expression.getType().getNumberOfBytes()+"\n";
        code+="muli\naddi\n";
        appendCode(code);

    }
    /*
     * address[[FieldAccess:expression1 -> expression2 ID]]=
     *      address[[expression2]]
     *      <pushi > expression2.definition.type.getOffset()
     *      <addi>
     *      <pushi >
     *      <addi>
     */
    public void fieldAccess(FieldAccess expression) {

        String code = "pushi "+ ((Struct)((Variable) expression.expression).type).getRecordField(expression.getName()).getOffset()+"\n";
        code+="addi\n";
        appendCode(code);
    }

    /*
     * execute[[While: while -> expression statement*]]()=
     *      <label0:>
     *      value[[expression]]
     *      <jz label1>
     *      statement*.forEach(stm->execute[[stm]])
     *      <jmp label0>
     *      <label1:>
     */
    public void createLabel(int i) {
        appendCode("label"+i+":\n");
    }

    public void condition(int i) {
        appendCode("jz label"+i+":\n");
    }

    public void jump(String label) {
        appendCode("jmp"+label+"\n");
    }

    public void returns(int bytesLocals, int bytesParams, int bytesReturn) {
        appendCode("ret "+bytesLocals+", "+bytesParams+", "+bytesReturn+";\n");
    }

    public void line(Locatable locatable){
        appendCode("# line: "+locatable.getLine());
    }

    public void comment(String comment){
        appendCode(comment+"\n");
    }

    public void call(String name) {
        appendCode("call "+name+"\n");
    }

    public void pop(String suffix) {
        appendCode("pop"+suffix+"\n");
    }
}
