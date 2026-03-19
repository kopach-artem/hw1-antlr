grammar StateModel;

model
    : statesBlock transitionsBlock EOF
    ;

statesBlock
    : 'states' '{' stateDecl* '}'
    ;

stateDecl
    : 'initial' ? STATE_ID labelBlock 'error'?
    ;

labelBlock
    : '{' idList? '}'
    ;

idList
    : LOW_ID (',' LOW_ID)*
    ;

transitionsBlock
    : 'transitions' '{' transitionStmt* '}'
    ;

transitionStmt
    : transitionsSchemeDecl
    | transitionDecl
    ;

transitionsSchemeDecl
    : 'trans' transitionType LOW_ID
    ;

transitionDecl
    : LOW_ID ':' STATE_ID '->' STATE_ID
    ;

transitionType
    : 'normal'
    | 'error'
    ;

STATE_ID
    : [A-Z] [A-Z0-9]*
    ;

LOW_ID
    : [a-z] [a-z0-9]*
    ;

COMMENT
    : '//' ~[\r\n]* -> skip
    ;

WS
    : [ \t\r\n]+ -> skip
    ;