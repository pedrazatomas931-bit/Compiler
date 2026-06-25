package prueba.ast;

/**
 * Representa una declaración de variable
 */
public class Declaration extends Statement {
    private Type type;
    private String name;
    private Expression initialValue;
    private boolean isConstant;

    public Declaration(Type type, String name, Expression initialValue, boolean isConstant) {
        super();
        this.type = type;
        this.name = name;
        this.initialValue = initialValue;
        this.isConstant = isConstant;
    }

    public Declaration(Type type, String name) {
        this(type, name, null, false);
    }

    public Declaration(Type type, String name, Expression initialValue) {
        this(type, name, initialValue, false);
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Expression getInitialValue() {
        return initialValue;
    }

    public void setInitialValue(Expression initialValue) {
        this.initialValue = initialValue;
    }

    public boolean isConstant() {
        return isConstant;
    }

    public void setConstant(boolean constant) {
        isConstant = constant;
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        String constStr = isConstant ? "const " : "";
        sb.append(spaces).append("Declaración: ").append(constStr).append(type).append(" ").append(name);
        
        if (initialValue != null) {
            sb.append(" = ").append(initialValue);
        }
        sb.append("\n");
        
        if (initialValue != null && initialValue instanceof ASTNode) {
            sb.append(((ASTNode) initialValue).getTreeString(indent + 2));
        }
        
        return sb.toString();
    }

    @Override
    public String toString() {
        String constStr = isConstant ? "const " : "";
        if (initialValue != null) {
            return constStr + type + " " + name + " = " + initialValue;
        }
        return constStr + type + " " + name;
    }
}
