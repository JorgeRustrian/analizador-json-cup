package com.miempresa.app;

public enum TokenType {
    // Símbolos JSON
    LLAVE_ABRE,
    LLAVE_CIERRA,
    CORCHETE_ABRE,
    CORCHETE_CIERRA,
    DOS_PUNTOS,
    COMA,

    // Literales / valores
    STRING,
    NUMBER,
    TRUE,
    FALSE,
    NULL,

    // Control / errores
    ERROR,
    EOF
}