grammar Cmm;	

program: CHAR_CONSTANT
       ;


REAL_CONSTANT: [0-9]+ '.' [0-9]* ([eE] [-+]? [0-9]+)?
             | [0-9]* '.' [0-9]+ ([eE] [-+]? [0-9]+)?
             | [0-9]+ [eE] [-+]? [0-9]+
             ;

INT_CONSTANT: '0'
            | [1-9]+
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



