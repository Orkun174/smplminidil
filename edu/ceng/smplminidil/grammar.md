# MiniLang Turkish Grammar (EBNF)

program       = { statement } ;

statement     = varDecl | assign | printStmt | ifStmt | whileStmt | forStmt | block ;

/* Değişken Tanımlama: tanım x = 10; */
varDecl       = "tanım" IDENT "=" expression ";" ;

/* Atama: x = 20; */
assign        = IDENT "=" expression ";" ;

/* Yazdırma: yaz x; */
printStmt     = "yaz" expression ";" ;

/* Koşul: eğer (x < 10) ise { ... } değilse { ... } */
ifStmt        = "eğer" "(" expression ")" "ise" block [ "değilse" block ] ;

/* While Döngüsü: (x < 10) doğruyken { ... } */
whileStmt     = "(" expression ")" "doğruyken" block ;

/* For Döngüsü: dön (i=0, i<10, i=i+1) { ... } */
/* Not: Başlangıç kısmı 'tanım', atama veya boş olabilir. Adım kısmı noktalı virgülsüz atamadır. */
forStmt       = "dön" "(" ( varDecl | assign | "," ) expression "," [ IDENT "=" expression ] ")" block ;

block         = "{" { statement } "}" ;

/* İfadeler ve İşlem Öncelikleri */
expression    = logicOr ;
logicOr       = logicAnd { "||" logicAnd } ;
logicAnd      = equality { "&&" equality } ;
equality      = comparison { ( "==" | "!=" ) comparison } ;
comparison    = term { ( "<" | "<=" | ">" | ">=" ) term } ;
term          = factor { ( "+" | "-" ) factor } ;
factor        = unary  { ( "*" | "/" | "%" ) unary } ;
unary         = ( "!" | "-" ) unary | primary ;
primary       = NUMBER | "doğru" | "yanlış" | IDENT | "(" expression ")" ;

/* Lexical Kurallar */
IDENT         = letter { letter | digit | "_" } ;
NUMBER        = digit { digit } ;
letter        = "A" | ... | "Z" | "a" | ... | "z" | "ç" | "ğ" | "ı" | "ö" | "ş" | "ü" | "Ç" | "Ğ" | "İ" | "Ö" | "Ş" | "Ü";
digit         = "0" | ... | "9" ;