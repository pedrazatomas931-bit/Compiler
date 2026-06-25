package prueba.ast;

/**
 * Representa un identificador (nombre de variable o función)
 */
public class Identifier extends Expression {
    private String name;

    public Identifier(String name) {
        super();
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        sb.append(spaces).append("Identificador: ").append(name).append("\n");
        return sb.toString();
    }

    @Override
    public String toString() {
        return name;
    }
}
