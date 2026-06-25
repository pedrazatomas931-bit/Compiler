package prueba.ast;

/**
 * Generador de visualización del AST en formato de árbol
 * Muestra la estructura jerárquica de forma visual
 */
public class ASTTreePrinter {
    
    /**
     * Imprime el árbol sintáctico en formato visual
     * @param ast la raíz del árbol
     * @return string con la representación visual del árbol
     */
    public static String print(ASTNode ast) {
        return ast.getTreeString(0);
    }
    
    /**
     * Imprime el árbol sintáctico en forma de código
     * @param ast la raíz del árbol
     * @return string con la representación del código
     */
    public static String printCode(ASTNode ast) {
        PrintVisitor visitor = new PrintVisitor();
        return (String) ast.accept(visitor);
    }
    
    /**
     * Imprime información detallada del árbol
     * @param ast la raíz del árbol
     * @return string con información detallada
     */
    public static String printDetailed(ASTNode ast) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ESTRUCTURA DEL AST ===\n");
        sb.append(print(ast));
        sb.append("\n=== CÓDIGO GENERADO ===\n");
        sb.append(printCode(ast));
        return sb.toString();
    }
}
