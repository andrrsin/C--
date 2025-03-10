grammar Cmm;	

@header{

import ast.expression.*;
import ast.expression.literal.*;
import ast.type.*;
import ast.type.Void;
import ast.type.Double;
import ast.program.*;
import ast.statement.*;
}

program returns [Program ast]
        locals[List<Definition> defs = new ArrayList<>()]:
        (definition {$defs.addAll($definition.ast);}  )+         {$ast = new Program($defs);}
       ;


definition returns [List<Definition> ast = new ArrayList<>()]
           locals [List<VarDefinition> vdfs = new ArrayList<>(),
                   List<Statement> stmnts = new ArrayList<>()]:
            varDefinition {$ast.addAll($varDefinition.ast);}
          | rt=returnType ID '(' p=parameters ')' '{' (vd=varDefinition {$vdfs.addAll($vd.ast);})* (st=statement {$stmnts.addAll($st.ast);})* '}' //TODO
                          {$ast.add(new FunctionDefinition($ID.getLine(),$ID.getCharPositionInLine()+1,$ID.text,$vdfs,$stmnts, new Function($rt.ast,new ArrayList<VarDefinition>($p.ast))));}
          ;

returnType returns [Type ast]:
            'void'                                              {$ast = Void.getInstance();}
          | type                                                {$ast = $type.ast;}
          ;

parameters returns [List<VarDefinition> ast = new ArrayList<>()]:
          | t1=type i1=ID           {$ast.add(new VarDefinition($i1.getLine(),$i1.getCharPositionInLine()+1,$i1.text,$t1.ast));}
          (',' type ID              {$ast.add(new VarDefinition($i1.getLine(),$i1.getCharPositionInLine()+1,$ID.text,$type.ast));})*
          ;

varDefinition returns [List<VarDefinition> ast = new ArrayList<>()]:
              type i1=ID            {$ast.add(new VarDefinition($i1.getLine(),$i1.getCharPositionInLine()+1,$i1.text,$type.ast));}
              (op=',' i2=ID         {$ast.add(new VarDefinition($op.getLine(),$op.getCharPositionInLine()+1,$i2.text,$type.ast));})* ';'

             ;

type returns [Type ast]
     locals [List<RecordField> rf = new ArrayList<>()]:
      'int'                                                                             {$ast = new Int();}
    | 'double'                                                                          {$ast = new Double();}
    | 'char'                                                                            {$ast = new Char();}
    | 'struct' '{' (type ID {$rf.add(new RecordField($ID.getLine(),$ID.getCharPositionInLine()+1,$type.ast,$ID.text));}
       (',' i2=ID {$rf.add(new RecordField($ID.getLine(),$ID.getCharPositionInLine()+1,$type.ast,$i2.text));})*';'  )+ '}'
                                                                                        {$ast = new Struct($rf);} //Not able to do int a,b; FIXED

    | t1=type '[' ic=INT_CONSTANT ']'                                                   {$ast = new Array($t1.ast,LexerHelper.lexemeToInt($ic.getText()));}
    | t1=type '[' ic=INT_CONSTANT ']'                                                   {$ast = new Array($t1.ast,LexerHelper.lexemeToInt($ic.getText()));}
    ;
expression returns [Expression ast]:
            '(' e1=expression ')'                               {$ast = $e1.ast;}
          | funcInvocation                                      {$ast = $funcInvocation.ast;}
          | e1=expression '[' e2=expression ']'                 {$ast = new ArrayIndexer($e1.ast.getLine(),$e1.ast.getColumn(),$e1.ast,$e2.ast);}
          | e1=expression '.' ID                                {$ast = new FieldAccess($e1.ast.getLine(),$e1.ast.getColumn(),$e1.ast,$ID.text);}
          | op='(' type ')' e1=expression                       {$ast = new Cast($op.getLine(),$op.getCharPositionInLine()+1,$type.ast,$e1.ast);}
          | op='-' e1=expression                                {$ast = new UnaryMinus($op.getLine(),$op.getCharPositionInLine()+1, $e1.ast);}
          | op='!' e1=expression                                {$ast = new Negation($op.getLine(),$op.getCharPositionInLine()+1, $e1.ast);}
          | e1=expression op=('*'|'/') e2=expression            {$ast = new ArithmeticExpression($e1.ast.getLine(),$e1.ast.getColumn(), $op.text, $e1.ast, $e2.ast);}
          | e1=expression op='%' e2=expression                  {$ast = new Modulus($e1.ast.getLine(),$e1.ast.getColumn(), $e1.ast, $e2.ast);}
          | e1=expression op=('+'|'-') e2=expression            {$ast = new ArithmeticExpression($e1.ast.getLine(),$e1.ast.getColumn(), $op.text, $e1.ast, $e2.ast);}
          | e1=expression op=('>'|'>='|'<'|'<='|'!='|'==') e2=expression
                                                                {$ast = new ArithmeticComparison($e1.ast.getLine(),$e1.ast.getColumn(), $op.text, $e1.ast, $e2.ast);}
          | e1=expression op=('&&'| '||') e2=expression         {$ast = new LogicalComparison($e1.ast.getLine(),$e1.ast.getColumn(), $op.text, $e1.ast, $e2.ast);}
          | rc=REAL_CONSTANT                                    {$ast = new RealLiteral($rc.getLine(),$rc.getCharPositionInLine()+1,LexerHelper.lexemeToReal($rc.getText()));}
          | ic=INT_CONSTANT                                     {$ast = new IntLiteral($ic.getLine(),$ic.getCharPositionInLine()+1,LexerHelper.lexemeToInt($ic.getText()));}
          | ID                                                  {$ast = new Variable($ID.getLine(),$ID.getCharPositionInLine()+1,$ID.getText());}
          | cc=CHAR_CONSTANT                                    {$ast = new CharLiteral($cc.getLine(),$cc.getCharPositionInLine()+1,LexerHelper.lexemeToChar($cc.getText()));}
          ;

statement returns [List<Statement> ast = new ArrayList<>()]:
           funcInvocation ';'                                   {$ast.add($funcInvocation.ast);}
         | e1=expression '=' e2=expression ';'                  {$ast.add(new Assignement($e1.ast.getLine(),$e1.ast.getColumn(),$e1.ast,$e2.ast));}
         | txt='write' a=arguments ';'                          {$a.ast.stream().forEach(w->{$ast.add(new Write($txt.getLine(),$txt.getCharPositionInLine()+1,w));});}
         | txt='read' a=arguments ';'                           {$a.ast.stream().forEach(r->{$ast.add(new Read($txt.getLine(),$txt.getCharPositionInLine()+1,r));});}
         | txt='return' e=expression ';'                        {$ast.add(new Return($txt.getLine(),$txt.getCharPositionInLine()+1,$e.ast));}
         | txt='while' '(' e=expression ')' b=block             {$ast.add(new While($txt.getLine(),$txt.getCharPositionInLine()+1,$e.ast, $b.ast));}
         | txt='if' '(' e1=expression ')' b1=block
                                                                {$ast.add(new IfElse($txt.getLine(),$txt.getCharPositionInLine()+1,$e1.ast, $b1.ast,new ArrayList<Statement>()));}
         | txt='if' '(' e1=expression ')' b1=block 'else' b2=block
                                                                {$ast.add(new IfElse($txt.getLine(),$txt.getCharPositionInLine()+1,$e1.ast, $b1.ast,$b2.ast));}
         ;

block returns [List<Statement> ast = new ArrayList<>()]:
       s=statement              {$ast.addAll($s.ast);}
     | '{' (s=statement         {$ast.addAll($s.ast);}     )* '}'
     ;

funcInvocation returns [FuncInvocation ast]:
                ID '('')'
               {$ast = new FuncInvocation($ID.getLine(),$ID.getCharPositionInLine()+1,new Variable($ID.getLine(),$ID.getCharPositionInLine()+1,$ID.text), new ArrayList<Expression>());}
              | ID '('a=arguments')'
               {$ast = new FuncInvocation($ID.getLine(),$ID.getCharPositionInLine()+1,new Variable($ID.getLine(),$ID.getCharPositionInLine()+1,$ID.text), $a.ast);}
              ;
arguments returns [List<Expression> ast = new ArrayList<>()]:
        e1=expression {$ast.add($e1.ast);}  ( ',' e2=expression {$ast.add($e2.ast);})*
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



