package prueba.ast;

/**
 * Representa una operación unaria (ej: !b, -x)
 */
public class UnaryOp extends Expression {
    private Expression operand;
    private UnaryOperator operator;
    private boolean isPrefix;

    public enum UnaryOperator {
        NOT("!"),
        MINUS("-"),
        PLUS("+");

        private final String symbol;

        UnaryOperator(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }
    }

    public UnaryOp(Expression operand, UnaryOperator operator, boolean isPrefix) {
        super();
        this.operand = operand;
        this.operator = operator;
        this.isPrefix = isPrefix;
    }

    public UnaryOp(Expression operand, UnaryOperator operator) {
        this(operand, operator, true); // Por defecto, prefijo
    }

    public Expression getOperand() {
        return operand;
    }

    public void setOperand(Expression operand) {
        this.operand = operand;
    }

    public UnaryOperator getOperator() {
        return operator;
    }

    public void setOperator(UnaryOperator operator) {
        this.operator = operator;
    }

    public boolean isPrefix() {
        return isPrefix;
    }

    public void setPrefix(boolean prefix) {
        isPrefix = prefix;
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        String position = isPrefix ? "prefijo" : "sufijo";
        sb.append(spaces).append("Operación Unaria: ").append(operator.getSymbol()).append(" (").append(position).append(")\n");
        
        sb.append(spaces).append("  Operando:\n");
        if (operand instanceof ASTNode) {
            sb.append(((ASTNode) operand).getTreeString(indent + 4));
        }
        
        return sb.toString();
    }

    @Override
    public String toString() {
        if (isPrefix) {
            return operator.getSymbol() + operand;
        } else {
            return operand + operator.getSymbol();
        }
    }
}
