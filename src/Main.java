import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            String contenido = new String(Files.readAllBytes(Paths.get("datos/fuente.txt")));
            
            Tokenizador lexer = new Tokenizador(contenido);
            List<Token> tokens = lexer.scan();
            
            System.out.println("=== LISTA SECUENCIAL DE TOKENS ===");
            for (Token t : tokens) {
                System.out.println(t);
            }
            
            SymbolTable.imprimir(tokens);
            
        } catch (Exception e) {
            System.out.println("Error: No se encontró el archivo en 'datos/fuente.txt'");
        }
    }
}