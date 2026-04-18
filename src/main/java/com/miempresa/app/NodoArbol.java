package com.miempresa.app;

import java.util.ArrayList;
import java.util.List;

/**
 * Nodo del arbol de analisis sintactico.
 * Cada nodo tiene una etiqueta (texto) y una lista ordenada de hijos.
 * Las hojas son nodos sin hijos (tipicamente terminales: "{", "STRING ...", etc.).
 * Los nodos internos representan no terminales (valor, objeto, pares, ...).
 */
public class NodoArbol {

    private final String etiqueta;
    private final List<NodoArbol> hijos = new ArrayList<>();

    public NodoArbol(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    /** Agrega un hijo al final y devuelve este mismo nodo (encadenable). */
    public NodoArbol agregar(NodoArbol hijo) {
        if (hijo != null) hijos.add(hijo);
        return this;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public List<NodoArbol> getHijos() {
        return hijos;
    }

    /** Representacion indentada del arbol, util para depurar en consola. */
    public String aTextoIndentado() {
        StringBuilder sb = new StringBuilder();
        construirTextoIndentado(sb, 0);
        return sb.toString();
    }

    private void construirTextoIndentado(StringBuilder sb, int nivel) {
        for (int i = 0; i < nivel; i++) sb.append("  ");
        sb.append(etiqueta).append('\n');
        for (NodoArbol h : hijos) {
            h.construirTextoIndentado(sb, nivel + 1);
        }
    }
}
