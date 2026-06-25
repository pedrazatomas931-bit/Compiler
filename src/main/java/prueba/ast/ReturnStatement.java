package prueba.ast;

/**
 * Representa una sentencia return
 */
public class ReturnStatement extends Statement {
    private Expression value;

    public ReturnStatement() {
        this(null);
    }

    public ReturnStatement(Expression value) {
        super();
        this.value = value;
    }

    public Expression getValue() {
        return value;
    }

    public void setValue(Expression value) {
        this.value = value;
    }

    public boolean hasValue() {
        return value != null;
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        
        if (value != null) {
            sb.append(spaces).append("Return:\n");
            if (value instanceof ASTNode) {
                sb.append(((ASTNode) value).getTreeString(indent + 2));
            }
        } else {
            sb.append(spaces).append("Return (sin valor)\n");
        }
        
        return sb.toString();
    }

    @Override
    public String toString() {
        if (value != null) {
            return "return " + value;
        }
        return "return";
    }
}
