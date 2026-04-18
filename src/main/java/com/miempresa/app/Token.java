package com.miempresa.app;

public class Token {
    private final TokenType type;   // Nombre token
    private final String lexeme;    // Lexema
    private final String pattern;   // Patrón / regla aplicada
    private final int row;          // Fila (1..)
    private final int col;          // Columna (1..)

    public Token(TokenType type, String lexeme, String pattern, int row, int col) {
        this.type = type;
        this.lexeme = lexeme;
        this.pattern = pattern;
        this.row = row;
        this.col = col;
    }

    public TokenType getType() { return type; }
    public String getLexeme() { return lexeme; }
    public String getPattern() { return pattern; }
    public int getRow() { return row; }
    public int getCol() { return col; }

    // Para escribir en tokens.txt como TSV (tab separado)
    public String toTsvRow() {
        return type + "\t" + lexeme + "\t" + pattern + "\t" + row + "\t" + col;
    }
}
