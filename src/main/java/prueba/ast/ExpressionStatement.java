package prueba.ast;

/**
 * Representa una sentencia que es una expresión por sí sola
 */
public class ExpressionStatement extends Statement {
    private Expression expression;

    public ExpressionStatement(Expression expression) {
        super();
        this.expression = expression;
    }

    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        sb.append(spaces).append("Sentencia Expresión:\n");
        if (expression instanceof ASTNode) {
            sb.append(((ASTNode) expression).getTreeString(indent + 2));
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return expression.toString();
    }
}
