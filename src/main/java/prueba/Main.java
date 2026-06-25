import java.io.FileReader;
import prueba.ast.*;

public class Main {
    public static void main(String[] args) {
        try {
            LexerZ80 lexer = new LexerZ80(new FileReader("src/test/java/prueba.txt"));
            ParserZ80 parser = new ParserZ80(lexer);

            Program ast = (Program) parser.parse().value;

            System.out.println("✓ Análisis sintáctico correcto.\n");
            
            // Mostrar el árbol sintáctico
            System.out.println("=== ÁRBOL SINTÁCTICO ===\n");
            System.out.println(ASTTreePrinter.print(ast));
            
            // Mostrar el código regenerado
            System.out.println("\n=== CÓDIGO GENERADO ===\n");
            System.out.println(ASTTreePrinter.printCode(ast));
            
        } catch (Exception e) {
            System.out.println("✗ Error durante el análisis.");
            e.printStackTrace();
        }
    }
}