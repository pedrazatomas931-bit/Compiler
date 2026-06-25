package prueba.ast;

/**
 * Representa una sentencia if-else
 */
public class IfStatement extends Statement {
    private Expression condition;
    private Statement thenBranch;
    private Statement elseBranch;

    public IfStatement(Expression condition, Statement thenBranch) {
        this(condition, thenBranch, null);
    }

    public IfStatement(Expression condition, Statement thenBranch, Statement elseBranch) {
        super();
        this.condition = condition;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }

    public Expression getCondition() {
        return condition;
    }

    public void setCondition(Expression condition) {
        this.condition = condition;
    }

    public Statement getThenBranch() {
        return thenBranch;
    }

    public void setThenBranch(Statement thenBranch) {
        this.thenBranch = thenBranch;
    }

    public Statement getElseBranch() {
        return elseBranch;
    }

    public void setElseBranch(Statement elseBranch) {
        this.elseBranch = elseBranch;
    }

    public boolean hasElse() {
        return elseBranch != null;
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        sb.append(spaces).append("Sentencia IF\n");
        
        sb.append(spaces).append("  Condición:\n");
        if (condition instanceof ASTNode) {
            sb.append(((ASTNode) condition).getTreeString(indent + 4));
        }
        
        sb.append(spaces).append("  Rama Then:\n");
        if (thenBranch instanceof ASTNode) {
            sb.append(((ASTNode) thenBranch).getTreeString(indent + 4));
        }
        
        if (elseBranch != null) {
            sb.append(spaces).append("  Rama Else:\n");
            if (elseBranch instanceof ASTNode) {
                sb.append(((ASTNode) elseBranch).getTreeString(indent + 4));
            }
        }
        
        return sb.toString();
    }

    @Override
    public String toString() {
        if (elseBranch != null) {
            return "if (...) { ... } else { ... }";
        }
        return "if (...) { ... }";
    }
}
