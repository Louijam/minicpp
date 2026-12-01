grammar Cexpr;

@header {
package cexpr.antlr.gen;
}

programm : expr EOF ;

expr : term(('+'|'-') term)* ;
term : atom(('*'|'/') atom)* ;
atom : '-' atom
     | INT
     | '(' expr ')'
     ;

INT : [0-9]+ ;
WS : [\t\n\r]+ -> skip ;
COMMENT : '//' ~[\r\n]* -> skip;