package prueba.ast;

/**
 * Clase abstracta base para todas las expresiones
 */
public abstract class Expression implements ASTNode {
    protected int line;
    protected int column;

    public Expression() {
        this.line = 0;
        this.column = 0;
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
    public abstract Object accept(ASTVisitor visitor);

    @Override
    public abstract String getTreeString(int indent);
}
