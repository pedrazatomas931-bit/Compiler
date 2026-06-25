package prueba.ast;

/**
 * Representa un parámetro de función
 */
public class Parameter implements ASTNode {
    private Type type;
    private String name;
    private int line;
    private int column;

    public Parameter(Type type, String name) {
        this.type = type;
        this.name = name;
        this.line = 0;
        this.column = 0;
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

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line = line;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        sb.append(spaces).append("Parámetro: ").append(type).append(" ").append(name).append("\n");
        return sb.toString();
    }

    @Override
    public String toString() {
        return type + " " + name;
    }
}
