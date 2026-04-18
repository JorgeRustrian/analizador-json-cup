package com.miempresa.app;

/**
 * Convierte un NodoArbol en codigo Graphviz (.dot).
 * - Nodos internos (con hijos)  -> caja blanca   (no terminales)
 * - Nodos hoja  (sin hijos)     -> elipse celeste (terminales)
 */
public class GeneradorDot {

    private final StringBuilder sb = new StringBuilder();
    private int contadorId = 0;

    public String generar(NodoArbol raiz) {
        sb.setLength(0);
        contadorId = 0;

        sb.append("digraph ArbolSintactico {\n");
        sb.append("  rankdir=TB;\n");
        sb.append("  node [fontname=\"Courier New\", fontsize=10];\n\n");

        if (raiz != null) {
            recorrer(raiz);
        }

        sb.append("}\n");
        return sb.toString();
    }

    /** Devuelve el id ("nN") asignado al nodo. */
    private String recorrer(NodoArbol nodo) {
        String id = "n" + (contadorId++);
        boolean esHoja = nodo.getHijos().isEmpty();

        // Declaracion del nodo con estilo segun sea hoja o no
        sb.append("  ").append(id).append(" [");
        if (esHoja) {
            sb.append("shape=ellipse, style=filled, fillcolor=\"#cfe8ff\", ");
        } else {
            sb.append("shape=box, style=filled, fillcolor=\"#ffffff\", ");
        }
        sb.append("label=\"").append(escapar(nodo.getEtiqueta())).append("\"];\n");

        // Conexiones a los hijos
        for (NodoArbol hijo : nodo.getHijos()) {
            String idHijo = recorrer(hijo);
            sb.append("  ").append(id).append(" -> ").append(idHijo).append(";\n");
        }

        return id;
    }

    /** Escapa caracteres problematicos para una etiqueta de Graphviz. */
    private String escapar(String texto) {
        if (texto == null) return "";
        StringBuilder out = new StringBuilder(texto.length() + 8);
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            switch (c) {
                case '\\': out.append("\\\\"); break;
                case '"':  out.append("\\\""); break;
                case '\n': out.append("\\n");  break;
                case '\r': /* omitir */         break;
                default:   out.append(c);
            }
        }
        return out.toString();
    }
}
