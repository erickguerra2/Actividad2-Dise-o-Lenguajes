import java.util.*;

public class SymbolTable {
    public static void imprimir(List<Token> tokens) {
        Set<String> identificadores = new TreeSet<>();
        for (Token t : tokens) {
            if (t.tipo.equals("IDENTIFICADOR")) {
                identificadores.add(t.lexema);
            }
        }
        
        System.out.println("\n=== CONTENIDO DE LA TABLA DE SÍMBOLOS ===");
        for (String id : identificadores) {
            System.out.println("ID: " + id);
        }
    }
}