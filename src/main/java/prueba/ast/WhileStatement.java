package prueba.ast;

/**
 * Representa una sentencia while
 */
public class WhileStatement extends Statement {
    private Expression condition;
    private Statement body;

    public WhileStatement(Expression condition, Statement body) {
        super();
        this.condition = condition;
        this.body = body;
    }

    public Expression getCondition() {
        return condition;
    }

    public void setCondition(Expression condition) {
        this.condition = condition;
    }

    public Statement getBody() {
        return body;
    }

    public void setBody(Statement body) {
        this.body = body;
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        sb.append(spaces).append("Sentencia WHILE\n");
        
        sb.append(spaces).append("  Condición:\n");
        if (condition instanceof ASTNode) {
            sb.append(((ASTNode) condition).getTreeString(indent + 4));
        }
        
        sb.append(spaces).append("  Cuerpo:\n");
        if (body instanceof ASTNode) {
            sb.append(((ASTNode) body).getTreeString(indent + 4));
        }
        
        return sb.toString();
    }

    @Override
    public String toString() {
        return "while (...) { ... }";
    }
}
