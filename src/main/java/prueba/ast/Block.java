package prueba.ast;

import java.util.List;
import java.util.ArrayList;

/**
 * Representa un bloque de código (lista de sentencias entre llaves)
 */
public class Block implements ASTNode {
    private List<Statement> statements;
    private int line;
    private int column;

    public Block(List<Statement> statements) {
        this.statements = statements != null ? statements : new ArrayList<>();
        this.line = 0;
        this.column = 0;
    }

    public Block() {
        this(new ArrayList<>());
    }

    public List<Statement> getStatements() {
        return statements;
    }

    public void addStatement(Statement statement) {
        statements.add(statement);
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
        sb.append(spaces).append("Bloque\n");
        for (Statement stmt : statements) {
            sb.append(stmt.getTreeString(indent + 2));
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "Bloque(" + statements.size() + " sentencias)";
    }
}
