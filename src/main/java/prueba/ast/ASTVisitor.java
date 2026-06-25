package prueba.ast;

/**
 * Interfaz Visitor para recorrer el AST
 * Implementar para diferentes fases del compilador (análisis semántico, generación de código, etc.)
 */
public interface ASTVisitor {
    // Nodos principales
    Object visit(Program node);
    Object visit(Function node);
    Object visit(Block node);
    Object visit(Parameter node);

    // Sentencias
    Object visit(Declaration node);
    Object visit(Assignment node);
    Object visit(IfStatement node);
    Object visit(WhileStatement node);
    Object visit(ReturnStatement node);
    Object visit(ExpressionStatement node);
    Object visit(FunctionCall node);

    // Expresiones
    Object visit(BinaryOp node);
    Object visit(UnaryOp node);
    Object visit(Literal node);
    Object visit(Identifier node);
    Object visit(FunctionCallExpr node);
}
