public class Token {
    public String lexema;
    public String tipo;
    public int linea;
    public int columna;

    public Token(String lexema, String tipo, int linea, int columna) {
        this.lexema = lexema;
        this.tipo = tipo;
        this.linea = linea;
        this.columna = columna;
    }

    @Override
    public String toString() {
        return String.format("Línea %d, Pos %d | %-18s | %s", linea, columna, tipo, lexema);
    }
}