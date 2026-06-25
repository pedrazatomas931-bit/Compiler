package prueba.ast;

/**
 * Representa una asignación (incluyendo asignaciones con operadores compuestos)
 */
public class Assignment extends Statement {
    private String variable;
    private Expression value;
    private AssignmentOp operator;
    
    public enum AssignmentOp {
        ASSIGN("="),
        ADD_ASSIGN("+="),
        SUB_ASSIGN("-="),
        MUL_ASSIGN("*="),
        DIV_ASSIGN("/=");
        
        private final String symbol;
        
        AssignmentOp(String symbol) {
            this.symbol = symbol;
        }
        
        public String getSymbol() {
            return symbol;
        }
    }

    public Assignment(String variable, Expression value, AssignmentOp operator) {
        super();
        this.variable = variable;
        this.value = value;
        this.operator = operator;
    }

    public Assignment(String variable, Expression value) {
        this(variable, value, AssignmentOp.ASSIGN);
    }

    public String getVariable() {
        return variable;
    }

    public void setVariable(String variable) {
        this.variable = variable;
    }

    public Expression getValue() {
        return value;
    }

    public void setValue(Expression value) {
        this.value = value;
    }

    public AssignmentOp getOperator() {
        return operator;
    }

    public void setOperator(AssignmentOp operator) {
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
        sb.append(spaces).append("Asignación: ").append(variable).append(" ").append(operator.getSymbol()).append("\n");
        if (value instanceof ASTNode) {
            sb.append(((ASTNode) value).getTreeString(indent + 2));
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return variable + " " + operator.getSymbol() + " " + value;
    }
}
