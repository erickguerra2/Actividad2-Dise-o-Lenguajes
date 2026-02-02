import java.util.*;

public class Tokenizador {
    private String fuente;
    private int pos = 0;
    private int linea = 1;
    private int col = 1;
    
    private final List<String> RESERVADAS = Arrays.asList(
        "public", "class", "static", "final", "private", "double", "int", 
        "void", "if", "else", "this", "new", "return", "String", "System", "out", "println"
    );

    public Tokenizador(String fuente) {
        this.fuente = fuente;
    }

    public List<Token> scan() {
        List<Token> tokens = new ArrayList<>();
        while (pos < fuente.length()) {
            char c = fuente.charAt(pos);

            if (Character.isWhitespace(c)) {
                if (c == '\n') { linea++; col = 1; }
                else col++;
                pos++;
            } else if (c == '/' && peek() == '/') { // Comentario simple
                while (pos < fuente.length() && fuente.charAt(pos) != '\n') { pos++; }
            } else if (c == '/' && peek() == '*') { // Comentario bloque [cite: 76]
                while (pos < fuente.length() && !(fuente.charAt(pos) == '*' && peek() == '/')) {
                    if (fuente.charAt(pos) == '\n') linea++;
                    pos++;
                }
                pos += 2; // Saltar */
            } else if (Character.isLetter(c)) {
                tokens.add(extraerPalabra());
            } else if (Character.isDigit(c)) {
                tokens.add(extraerNumero());
            } else if (c == '"') {
                tokens.add(extraerString());
            } else {
                tokens.add(extraerSimbolo());
            }
        }
        return tokens;
    }

    private Token extraerPalabra() {
        int inicioCol = col;
        StringBuilder sb = new StringBuilder();
        while (pos < fuente.length() && (Character.isLetterOrDigit(fuente.charAt(pos)) || fuente.charAt(pos) == '_')) {
            sb.append(fuente.charAt(pos));
            pos++; col++;
        }
        String lexema = sb.toString();
        String tipo = RESERVADAS.contains(lexema) ? "PALABRA_RESERVADA" : "IDENTIFICADOR";
        return new Token(lexema, tipo, linea, inicioCol);
    }

    private Token extraerNumero() {
        int inicioCol = col;
        StringBuilder sb = new StringBuilder();
        while (pos < fuente.length() && (Character.isDigit(fuente.charAt(pos)) || fuente.charAt(pos) == '.')) {
            sb.append(fuente.charAt(pos));
            pos++; col++;
        }
        return new Token(sb.toString(), "LITERAL_NUMERICO", linea, inicioCol);
    }

    private Token extraerString() {
        int inicioCol = col;
        StringBuilder sb = new StringBuilder();
        sb.append(fuente.charAt(pos)); // Agrega la " inicial
        pos++; col++;
        while (pos < fuente.length() && fuente.charAt(pos) != '"' && fuente.charAt(pos) != '\n') {
            sb.append(fuente.charAt(pos));
            pos++; col++;
        }
        if (pos < fuente.length() && fuente.charAt(pos) == '"') {
            sb.append('"'); pos++; col++;
        }
        return new Token(sb.toString(), "LITERAL_CADENA", linea, inicioCol);
    }

    private Token extraerSimbolo() {
        int inicioCol = col;
        char c = fuente.charAt(pos);
        String lexema = String.valueOf(c);
        pos++; col++;
        
        // Manejo básico de operadores dobles
        if ((c == '+' || c == '-' || c == '=') && pos < fuente.length() && fuente.charAt(pos) == c) {
            lexema += fuente.charAt(pos);
            pos++; col++;
        }
        return new Token(lexema, "SIMBOLO_OPERADOR", linea, inicioCol);
    }

    private char peek() {
        return (pos + 1 < fuente.length()) ? fuente.charAt(pos + 1) : '\0';
    }
}