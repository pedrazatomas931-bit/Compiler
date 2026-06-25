package prueba.ast;

/**
 * Representa una operación binaria (ej: a + b, x * y)
 */
public class BinaryOp extends Expression {
    private Expression left;
    private Expression right;
    private BinaryOperator operator;

    public enum BinaryOperator {
        // Lógicos
        OR("||"),
        AND("&&"),
        
        // Comparación
        EQ("=="),
        NE("!="),
        LT("<"),
        GT(">"),
        LE("<="),
        GE(">="),
        
        // Aritméticos
        PLUS("+"),
        MINUS("-"),
        MUL("*"),
        DIV("/"),
        MOD("%");

        private final String symbol;

        BinaryOperator(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }
    }

    public BinaryOp(Expression left, Expression right, BinaryOperator operator) {
        super();
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    public Expression getLeft() {
        return left;
    }

    public void setLeft(Expression left) {
        this.left = left;
    }

    public Expression getRight() {
        return right;
    }

    public void setRight(Expression right) {
        this.right = right;
    }

    public BinaryOperator getOperator() {
        return operator;
    }

    public void setOperator(BinaryOperator operator) {
        this.operator = operator;
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        sb.append(spaces).append("Operación Binaria: ").append(operator.getSymbol()).append("\n");
        
        sb.append(spaces).append("  Izquierda:\n");
        if (left instanceof ASTNode) {
            sb.append(((ASTNode) left).getTreeString(indent + 4));
        }
        
        sb.append(spaces).append("  Derecha:\n");
        if (right instanceof ASTNode) {
            sb.append(((ASTNode) right).getTreeString(indent + 4));
        }
        
        return sb.toString();
    }

    @Override
    public String toString() {
        return "(" + left + " " + operator.getSymbol() + " " + right + ")";
    }
}
