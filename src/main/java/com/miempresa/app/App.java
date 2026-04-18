package com.miempresa.app;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

import java_cup.runtime.Symbol;

public class App {

    public static void main(String[] args) {
        String inputPath  = "input/entrada.json";
        String tokensPath = "output/tokens.txt";
        String dotPath    = "output/arbol.dot";
        String pngPath    = "output/arbol.png";

        // 1) FASE LEXICA
        ejecutarLexico(inputPath, tokensPath);

        // 2) FASE SINTACTICA + ARBOL + DOT + PNG
        ejecutarSintactico(inputPath, dotPath, pngPath);
    }

    private static void ejecutarLexico(String inputPath, String outputPath) {
        try (
            BufferedReader br = new BufferedReader(new FileReader(inputPath));
            PrintWriter out  = new PrintWriter(new FileWriter(outputPath))
        ) {
            JsonLexer lexer = new JsonLexer(br);
            out.println("Nombre token\tLexema\tPatrón/Expresión regular\tFila\tColumna");

            while (true) {
                Symbol s = lexer.next_token();
                if (s.sym == sym.EOF) break;
                Token t = (Token) s.value;
                out.println(t.toTsvRow());
            }

            System.out.println("OK lexico:    tokens en " + outputPath);

        } catch (Exception e) {
            System.out.println("ERROR lexico: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void ejecutarSintactico(String inputPath, String dotPath, String pngPath) {
        NodoArbol raiz;
        try (BufferedReader br = new BufferedReader(new FileReader(inputPath))) {

            JsonLexer lexer = new JsonLexer(br);
            parser p = new parser(lexer);

            Symbol resultado = p.parse();
            raiz = (NodoArbol) resultado.value;

            System.out.println("OK sintactico: arbol construido");

        } catch (Exception e) {
            System.out.println("ERROR sintactico: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        // Escribir .dot
        try (PrintWriter out = new PrintWriter(new FileWriter(dotPath))) {
            String dot = new GeneradorDot().generar(raiz);
            out.print(dot);
            System.out.println("OK dot:       " + dotPath);
        } catch (Exception e) {
            System.out.println("ERROR escribiendo .dot: " + e.getMessage());
            return;
        }

        // Intentar generar PNG con Graphviz (dot.exe)
        try {
            ProcessBuilder pb = new ProcessBuilder("dot", "-Tpng", dotPath, "-o", pngPath);
            pb.redirectErrorStream(true);
            Process proc = pb.start();
            int code = proc.waitFor();
            if (code == 0) {
                System.out.println("OK png:       " + pngPath);
            } else {
                System.out.println("AVISO: 'dot' termino con codigo " + code +
                                   ". Genera manualmente con:  dot -Tpng " + dotPath + " -o " + pngPath);
            }
        } catch (Exception e) {
            System.out.println("AVISO: no se pudo invocar Graphviz ('dot' no esta en el PATH).");
            System.out.println("       Genera la imagen manualmente con:");
            System.out.println("       dot -Tpng " + dotPath + " -o " + pngPath);
        }
    }
}
