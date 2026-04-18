# mi-app

Analizador léxico (JFlex) y sintáctico (CUP) de JSON, con generación del árbol de análisis sintáctico y exportación a Graphviz.

## Estructura de carpetas

```text
mi-app/
├── pom.xml                                          # Configuración Maven (dependencias y plugins)
├── README.md
│
├── input/
│   └── entrada.json                                 # Archivo JSON de entrada
│
├── output/                                          # Archivos generados al ejecutar la app
│   ├── tokens.txt                                   #   Tabla de tokens (fase léxica)
│   ├── arbol.dot                                    #   Código Graphviz del árbol sintáctico
│   └── arbol.png                                    #   Imagen del árbol sintáctico
│
├── src/
│   ├── main/
│   │   ├── jflex/com/miempresa/app/
│   │   │   └── JsonLexer.flex                       # Especificación léxica (JFlex)
│   │   │
│   │   ├── cup/
│   │   │   └── parser.cup                           # Gramática sintáctica (CUP)
│   │   │
│   │   └── java/com/miempresa/app/
│   │       ├── App.java                             # Punto de entrada (main)
│   │       ├── Token.java                           # Modelo de token (lexema, tipo, fila, columna)
│   │       ├── TokenType.java                       # Enum con los tipos de token
│   │       ├── NodoArbol.java                       # Nodo del árbol sintáctico
│   │       └── GeneradorDot.java                    # Convierte el árbol a formato Graphviz
│   │
│   └── test/java/com/miempresa/app/
│       └── AppTest.java                             # Pruebas unitarias
│
└── target/                                          # Generado por Maven (no se versiona)
    └── generated-sources/
        ├── jflex/com/miempresa/app/
        │   └── JsonLexer.java                       # Lexer auto-generado por JFlex
        └── cup/com/miempresa/app/
            ├── parser.java                          # Parser auto-generado por CUP
            └── sym.java                             # Constantes de símbolos auto-generadas por CUP
```
