package codegeneration;

import ast.expression.Variable;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CodeGenerator {

    private BufferedWriter outputFile;
    public CodeGenerator(String output) {
        File file = new File(output);
        try {

            if(!file.createNewFile()){
                FileWriter myWriter = new FileWriter(output);
                myWriter.write("");
                myWriter.close();
            }
            this.outputFile = new BufferedWriter(new FileWriter(output,true));
        } catch (IOException e) {
            throw new RuntimeException("Output File could not be created correctly");
        }
    }

    private void appendCode(String code){
        try {
            this.outputFile.write(code);
            this.outputFile.close();
        } catch (IOException e) {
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
}
