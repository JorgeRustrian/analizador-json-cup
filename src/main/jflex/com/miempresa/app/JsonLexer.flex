/* JsonLexer.flex
   Lexer para JSON, integrado con CUP.
   - Devuelve java_cup.runtime.Symbol (CUP los consume).
   - El campo Symbol.value guarda el Token original (lexema, fila, columna).
   Paquete: com.miempresa.app
*/
package com.miempresa.app;

import java_cup.runtime.Symbol;

%%

%public
%class JsonLexer

/* %cup activa modo CUP:
   - implementa java_cup.runtime.Scanner
   - renombra yylex() -> next_token()
   - tipo de retorno = java_cup.runtime.Symbol */
%cup

%unicode
%line
%column

%{
  /** Crea un Symbol para CUP, guardando un Token completo en .value. */
  private Symbol sym(int symId, String pattern, TokenType ttype) {
    Token t = new Token(ttype, yytext(), pattern, yyline + 1, yycolumn + 1);
    return new Symbol(symId, yyline + 1, yycolumn + 1, t);
  }
%}

/* ===== MACROS ===== */
WS      = [ \t\r\n]+
HEX     = [0-9A-Fa-f]
ESC     = \\([\"\\/bfnrt]|u{HEX}{HEX}{HEX}{HEX})
STRING  = \"([^\"\\\n\r]|{ESC})*\"
NUMBER  = -?(0|[1-9][0-9]*)(\.[0-9]+)?([eE][+\-]?[0-9]+)?

%%

/* ===== REGLAS ===== */

/* Espacios: se ignoran */
{WS}                { /* ignorar */ }

/* Simbolos */
"{"                 { return sym(sym.LLAVE_ABRE,      "\"{\"",  TokenType.LLAVE_ABRE); }
"}"                 { return sym(sym.LLAVE_CIERRA,    "\"}\"",  TokenType.LLAVE_CIERRA); }
"["                 { return sym(sym.CORCHETE_ABRE,   "\"[\"",  TokenType.CORCHETE_ABRE); }
"]"                 { return sym(sym.CORCHETE_CIERRA, "\"]\"",  TokenType.CORCHETE_CIERRA); }
":"                 { return sym(sym.DOS_PUNTOS,      "\":\"",  TokenType.DOS_PUNTOS); }
","                 { return sym(sym.COMA,            "\",\"",  TokenType.COMA); }

/* Literales */
"true"              { return sym(sym.TRUE,  "\"true\"",  TokenType.TRUE); }
"false"             { return sym(sym.FALSE, "\"false\"", TokenType.FALSE); }
"null"              { return sym(sym.NULL,  "\"null\"",  TokenType.NULL); }

/* Valores con contenido */
{STRING}            { return sym(sym.STRING, "STRING", TokenType.STRING); }
{NUMBER}            { return sym(sym.NUMBER, "NUMBER", TokenType.NUMBER); }

/* Fin de archivo: requerido por CUP */
<<EOF>>             { Token t = new Token(TokenType.EOF, "", "EOF", yyline + 1, yycolumn + 1);
                      return new Symbol(sym.EOF, yyline + 1, yycolumn + 1, t); }

/* Cualquier otra cosa: error lexico */
.                   { throw new RuntimeException(
                          "Caracter no reconocido: '" + yytext() +
                          "' en linea " + (yyline + 1) +
                          ", columna " + (yycolumn + 1)); }
