package prueba.ast;

/**
 * Interfaz base para todos los nodos del Abstract Syntax Tree (AST)
 */
public interface ASTNode {
    /**
     * Acepta un visitante para implementar el patrón Visitor
     * @param visitor el visitante
     * @return el resultado de la visita
     */
    Object accept(ASTVisitor visitor);

    /**
     * Retorna una representación en string del nodo
     * @param indent nivel de indentación para impresión
     * @return representación formateada del nodo
     */
    String getTreeString(int indent);

    /**
     * Retorna una representación simple del nodo
     */
    @Override
    String toString();
}
