package codegeneration;

import ast.expression.*;
import ast.expression.literal.CharLiteral;
import ast.expression.literal.IntLiteral;
import ast.expression.literal.RealLiteral;
import ast.program.FuncInvocation;
import ast.type.Function;
import ast.type.Type;

public class ValueCGVisitor extends AbstractCGVisitor<Void,Void>{
    private AddressCGVisitor address;
    private ExecuteCGVisitor execute;
    public ValueCGVisitor(String arg) {
        super(arg);
    }

    public void setAddress(AddressCGVisitor address) {
        this.address = address;
    }

    public void setExecute(ExecuteCGVisitor execute) {
        this.execute = execute;
    }

    /*
     *  value[[IntLiteral: expression -> INT_CONSTANT]]()=
     *      <pushi > INT_CONSTANT
     */
    @Override
    public Void visit(IntLiteral expression, Void param) {
        cg.push(expression.value);
        return null;
    }

    /*
     * value[[CharLiteral: expression -> CHAR_CONSTANT]]()=
     *      <pushb > (int) CHAR_CONSTANT
     */
    @Override
    public Void visit(CharLiteral expression, Void param) {
        cg.push(expression.value);
        return null;
    }

    /*
     * value[[RealLiteral: expression -> REAL_CONSTANT]]()=
     *      <pushf > REAL_CONSTANT
     */
    @Override
    public Void visit(RealLiteral expression, Void param) {
        cg.push(expression.value);
        return null;
    }

    /*
     * value[[Variable: expression -> ID]]()=
     *      address[[expression]]
     *      <load> expression.type.suffix()
     */
    @Override
    public Void visit(Variable expression, Void param) {
        expression.accept(address,param);
        cg.load(expression.type.suffix());
        return null;
    }

    /*
     * value[[ArithmeticExpression: expression1 -> expression2 expression3]]()=
     *      value[[expression2]]
     *      expression2.type.convertTo(expression1);
     *      value[[expression3]]
     *      expression3.type.convertTo(expression1);
     *      switch(expression1.operator){
     *          case("+"):
     *              <add> expression1.type.suffix();
     *              break;
     *          case("-"):
     *              <sub> expression1.type.suffix();
     *              break;
     *          case("*"):
     *              <mul> expression1.type.suffix();
     *              break;
     *          case("/"):
     *              <div> expression1.type.suffix();
     *              break;
     *      }
     */
    @Override
    public Void visit(ArithmeticExpression expression, Void param) {
        expression.left.accept(this,param);
        cg.convert(expression.left.getType(),expression.type);
        expression.right.accept(this,param);
        cg.convert(expression.right.getType(),expression.type);
        cg.arithmetic(expression);
        return null;
    }

    /*
     * value[[Modulus: expression1 -> expression2 expression3]]()=
     *      value[[expression2]]
     *      expression2.type.convertTo(expression1.type);
     *      value[[expression3]]
     *      expression3.type.convertTo(expression1.type);
     *      <mod> expression1.type.suffix();
     */
    @Override
    public Void visit(Modulus expression, Void param) {
        expression.left.accept(this,param);
        cg.convert(expression.left.getType(),expression.type);
        expression.right.accept(this,param);
        cg.convert(expression.right.getType(),expression.type);
        cg.modulus(expression);
        return null;
    }

    /*
     * value[[LogicalComparison: expression1 -> expression2 expression3]]()=
     *      value[[expression2]]
	 *	    value[[expression3]]
	 *	    switch(expression1.operator){
     *          case("&&"):
     *              <and>
     *              break;
     *          case("||"):
     *               <or>
     *               break;
     *           default:
     *              assert False:"Error while generating code";
	 *     }
     */
    @Override
    public Void visit(LogicalComparison expression, Void param) {
        expression.left.accept(this,param);
        expression.right.accept(this,param);
        cg.logicalComparison(expression);
        return null;
    }

    /*
     * value[[Cast: expression1 -> type expression2]]()=
     *      value[[expression2]]
     *      expression2.type.convertTo(type)
     */
    @Override
    public Void visit(Cast expression, Void param) {
        expression.expression.accept(this,param);
        cg.convert(expression.expression.getType(),expression.castType);
        return null;
    }

    /*
     * value[[Negation: expression1 -> expression2]]()=
     *      value[[expression2]]
     *      <not>
     */
    @Override
    public Void visit(Negation expression, Void param) {
        expression.expression.accept(this,param);
        cg.negation();
        return null;
    }

    /*
     * value[[Comparison: expression1 -> expression2 expression3]]()=
	 * Type superType = expression2.type.superType(expression1);
	 * value[[expression2]]
	 * expression2.type.convertTo(superType);
	 * value[[expression3]]
	 * expression3.type.convertTo(superType);
	 * switch(expression1.operator){
	 *      case ">":
	 *          <gt> superType.suffix()
	 *          break;
	 * 	    case "<":
	 *          <lt> superType.suffix()
	 *          break;
	 *      case ">=":
	 *          <ge> superType.suffix()
     *          break;
     *      case "<=":
     *          <le> superType.suffix()
     *          break;
     *      case "<=":
     *          <le> superType.suffix()
     *          break;
     *      case "==":
     *          <eq> superType.suffix()
     *          break;
     *      case "!=":
     *          <ne> superType.suffix()
     *          break;
	 * }
     */
    public Void visit(ArithmeticComparison expression, Void param){
        Type superType = expression.left.getType().superType(expression.type);
        expression.left.accept(this,param);
        cg.convert(expression.left.getType(),superType);
        expression.right.accept(this,param);
        cg.convert(expression.right.getType(),superType);
        cg.arithmeticComparison(expression,superType);
        return null;
    }


    /*
     * value[[FuncInvocation: expression1 -> expression2 expression3*]]=
     *      expression3.forEach(exp->value[[exp]])
     *      <call> exp2.name
     */

    /*
     * value[[ArrayIndexer: expression1 -> expression2 expression3]]=
     *      address[[expression1]]
     *      <load> expression1.type.suffix()
     */
    @Override
    public Void visit(ArrayIndexer expression, Void param) {
        expression.accept(address,param);
        cg.load(expression.getType().suffix());
        return null;
    }

    /*
     * value[[FieldAccess:expression1 -> expression2 ID]]=
     *      address[[expression1]]
     *      <load> expression2.type.suffix
     */

    @Override
    public Void visit(FieldAccess expression, Void param) {
        expression.accept(address,param);
        cg.load(expression.getType().suffix());
        return null;
    }

    /*
     * value[[FuncInvocation: expression1->expression1 expression3*]]=
     *      expression3*.forEach(exp->value[[exp]])
     *      <call > expression2.name
     */
    @Override
    public Void visit(FuncInvocation expression, Void param) {
        expression.invocations.forEach(exp->exp.accept(this,null));
        cg.call(expression.getVariable().getName());

        return null;
    }
}
