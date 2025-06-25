import ast.errorhandler.ErrorHandler;
import codegeneration.AddressCGVisitor;
import codegeneration.CodeGenerator;
import codegeneration.ExecuteCGVisitor;
import codegeneration.ValueCGVisitor;
import introspector.model.IntrospectorModel;
import introspector.view.IntrospectorView;
import parser.*;

import org.antlr.v4.runtime.*;
import ast.program.Program;
import semantic.IdentificationVisitor;
import semantic.OffsetVisitor;
import semantic.TypeCheckingVisitor;
import semantic.Visitor;

public class Main {
	
	public static void main(String... args) throws Exception {
		   if (args.length<1) {
		        System.err.println("Please, pass me the input file.");
		        return;
		    }
		   		 			
		 // create a lexer that feeds off of input CharStream
		CharStream input = CharStreams.fromFileName(args[0]);
		CmmLexer lexer = new CmmLexer(input);

		// create a parser that feeds off the tokens buffer
		CommonTokenStream tokens = new CommonTokenStream(lexer); 
		CmmParser parser = new CmmParser(tokens);
		Program ast = parser.program().ast;
		ast.file = args[0];
		TypeCheckingVisitor typeCheckvisitor = new TypeCheckingVisitor();
		IdentificationVisitor identificationVisitor = new IdentificationVisitor();
		OffsetVisitor offsetVisitor = new OffsetVisitor();
		identificationVisitor.visit(ast,null);
		typeCheckvisitor.visit(ast,null);
		offsetVisitor.visit(ast,null);
		if (ErrorHandler.getInstance().anyErrors())
			ErrorHandler.getInstance().showErrors(System.err);
		else {
			ExecuteCGVisitor ecgv = new ExecuteCGVisitor(args[1]);
			ValueCGVisitor vcgv = new ValueCGVisitor(args[1]);
			AddressCGVisitor acgv = new AddressCGVisitor(args[1]);

			ecgv.setValue(vcgv);
			ecgv.setAddress(acgv);

			vcgv.setAddress(acgv);
			vcgv.setExecute(ecgv);

			acgv.setValue(vcgv);
			acgv.setExecute(ecgv);

			ecgv.visit(ast,null);
			// * The AST is shown if no errors exist
			IntrospectorModel model=new IntrospectorModel(
					"Program", ast);
			new IntrospectorView("Introspector", model);
		}

	}
	

}
