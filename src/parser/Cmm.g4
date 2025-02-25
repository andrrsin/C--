grammar Cmm;	

program: definition+
       ;


definition: varDefinition
          | returnType ID '(' parameters ')' '{' varDefinition* statement* '}'
          ;

returnType: 'void'
          | type
          ;

parameters:
          | type ID (',' type ID)*
          ;

varDefinition: type ID (',' ID)* ';'
             ;
type: 'int'
    | 'double'
    | 'char'
    | 'struct' '{' (type ID ';')+ '}'
    | type '[' INT_CONSTANT ']'
    ;
expression: '(' expression ')'
          | funcInvocation
          | expression '[' expression ']'
          | expression '.' ID
          | '(' type ')' expression
          | '-' expression
          | '!' expression
          | expression ('*'|'/'|'%') expression
          | expression ('+'|'-') expression
          | expression ('>'|'>='|'<'|'<='|'!='|'==') expression
          | expression ('&&'| '||') expression
          | REAL_CONSTANT
          | INT_CONSTANT
          | ID
          | CHAR_CONSTANT
          ;

statement: funcInvocation ';'
         | expression '=' expression ';'
         | 'write' arguments ';'
         | 'read' arguments ';'
         | 'return' expression ';'
         | 'while' '(' expression ')' block
         | 'if' '(' expression ')' block ('else' block)?
         ;

block: statement
     | '{' statement* '}'
     ;

funcInvocation: ID '('')'
              | ID '('arguments')'
              ;
arguments: expression ( ',' expression)*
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



