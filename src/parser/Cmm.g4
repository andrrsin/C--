grammar Cmm;	

@header{
import ast.*;
import ast.expression.*;
import ast.expression.literal.*;
import ast.type.*;
import ast.program.*;
import ast.statement.*;
}

program returns [List<Definition> ast = new ArrayList<>()]:
        (definition     {$ast.addAll($definition.ast);})+
       ;


definition returns [List<Definition> ast = new ArrayList<>()] //TODO
           locals [List<VarDefinition> vdfs = new ArrayList<>(),
                   List<Statement> stmnts = new ArrayList<>()]:
            varDefinition    {$ast.addAll($varDefinition.ast);}
          | rt=returnType ID '(' p=parameters ')' '{' (vd=varDefinition {$vdfs.add($vd.ast);})* (st=statement {$stmnts.add($st.ast);})* '}' //TODO
                             {$ast.add(new FunctionDefinition($ID.getLine(),$ID.getCharPositionInLine()+1,$ID.text,$vdfs,$stmnts, new Function($rt.ast,new ArrayList<VarDefinition>($p.ast))));}
          ;

returnType returns [Type ast]:
            'void'                                              {&ast = new Void();}
          | type                                                {&ast = $type.ast;}
          ;

parameters returns [List<VarDefinition> ast = new ArrayList<>()]:
          | t1=type i1=ID           {$ast.add(new VarDefinition($i1.getLine(),$i1.getCharPositionInLine()+1,$i1.text,$t1.ast));}
          (',' type ID              {$ast.add(new VarDefinition($i1.getLine(),$i1.getCharPositionInLine()+1,$ID.text,$type.ast));})*
          ;

varDefinition returns [List<VarDefinition> ast = new ArrayList<>()]:
              type i1=ID            {$ast.add(new VarDefinition($op.getLine(),$op.getCharPositionInLine()+1,$i1.text,$type.ast));}
              (op=',' i2=ID         {$ast.add(new VarDefinition($op.getLine(),$op.getCharPositionInLine()+1,$i2.text,$type.ast));})* ';'

             ;

type returns [Type ast]: 'int'
    | 'double'
    | 'char'
    | 'struct' '{' (type ID ';')+ '}'
    | type '[' INT_CONSTANT ']'
    ;
expression returns [Expression ast]:
            '(' e1=expression ')'                               {$ast = $e1.ast;}
          | funcInvocation                                      {$ast = $funcInvocation.ast;}
          | e1=expression '[' e2=expression ']'                 {$ast = new ArrayIndexer($e1.ast.getLine(),$e1.ast.getColumn(),$e1.ast,$e2.ast);}
          | e1=expression '.' ID                                {$ast = new FieldAccess($e1.ast.getLine(),$e1.ast.getColumn(),$e1.ast,$ID.text);}
          | op='(' type ')' e1=expression                       {$ast = new Cast($op.getLine(),$op.getCharPositionInLine()+1,$type.ast,$e1.ast);}
          | op='-' e1=expression                                {$ast = new UnaryMinus($op.getLine(),$op.getCharPositionInLine()+1, $e1.ast);}
          | op='!' e1=expression                                {$ast = new Negation($op.getLine(),$op.getCharPositionInLine()+1, $e1.ast);}
          | e1=expression op=('*'|'/'|'%') e2=expression        {$ast = new ArithmeticExpression($e1.ast.getLine(),$e1.ast.getColumn(), $op.text, $e1.ast, $e2.ast);}
          | e1=expression op=('+'|'-') e2=expression            {$ast = new ArithmeticExpression($e1.ast.getLine(),$e1.ast.getColumn(), $op.text, $e1.ast, $e2.ast);}
          | e1=expression op=('>'|'>='|'<'|'<='|'!='|'==') e1=expression
                                                                {$ast = new ArithmeticComparison($e1.ast.getLine(),$e1.ast.getColumn(), $op.text, $e1.ast, $e2.ast);}
          | e1=expression op=('&&'| '||') e2=expression         {$ast = new LogicalComparison($e1.ast.getLine(),$e1.ast.getColumn(), $op.text, $e1.ast, $e2.ast);}
          | REAL_CONSTANT                                       {$ast = new RealLiteral($ic.getLine(),$ic.getCharPositionInLine()+1,LexerHelper.lexemeToReal($ic.getText()));}
          | ic=INT_CONSTANT                                     {$ast = new IntLiteral($ic.getLine(),$ic.getCharPositionInLine()+1,LexerHelper.lexemeToInt($ic.getText()));}
          | ID                                                  {$ast = new Variable($ID.getLine(),$ID.getCharPositionInLine()+1,$ID.getText());}
          | CHAR_CONSTANT                                       {$ast = new CharLiteral($ic.getLine(),$ic.getCharPositionInLine()+1,LexerHelper.lexemeToChar($ic.getText()));}
          ;

statement returns [Statement ast]:
           funcInvocation ';'
         | expression '=' expression ';'
         | 'write' arguments ';'
         | 'read' arguments ';'
         | 'return' expression ';'
         | 'while' '(' expression ')' block
         | 'if' '(' expression ')' block ('else' block)?
         ;

block returns [List<Statement> ast = new ArrayList<>()]:
       statement
     | '{' statement* '}'
     ;

funcInvocation returns [FuncInvocation ast]:
                ID '('')'
              | ID '('arguments')'
              ;
arguments returns [List<Expression> ast = new ArrayList<>()]:
        expression ( ',' expression)*
      ;
REAL_CONSTANT: [0-9]+ '.' [0-9]* ([eE] [-+]? [0-9]+)?
             | [0-9]* '.' [0-9]+ ([eE] [-+]? [0-9]+)?
             | [0-9]+ [eE] [-+]? [0-9]+
             ;

INT_CONSTANT: '0'
            | [1-9][0-9]*
            ;

ID: [a-zA-Z_] [0-9a-zA-Z_]*
  ;

CHAR_CONSTANT: '\'' . '\''
             | '\'' '\\' [0-9]+ '\''
             | '\'\\n\''
             | '\'\\t\''
             ;

SKIPPABLE: ( ' ' | '\n' | '\r' | '\t') -> skip
    ;

COMMENT: ('//' .*? ('\r'|'\n'|EOF)
       | '/*' .*? '*/' ) -> skip
       ;



