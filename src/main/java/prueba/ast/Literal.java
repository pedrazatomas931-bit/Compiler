package prueba.ast;

/**
 * Representa un literal (constante)
 */
public class Literal extends Expression {
    private Object value;
    private LiteralType type;

    public enum LiteralType {
        INTEGER,
        HEX,
        BINARY,
        CHAR,
        BOOLEAN
    }

    public Literal(Object value, LiteralType type) {
        super();
        this.value = value;
        this.type = type;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public LiteralType getType() {
        return type;
    }

    public void setType(LiteralType type) {
        this.type = type;
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        sb.append(spaces).append("Literal (").append(type).append("): ").append(value).append("\n");
        return sb.toString();
    }

    @Override
    public String toString() {
        if (type == LiteralType.CHAR) {
            return "'" + value + "'";
        }
        return String.valueOf(value);
    }
}
