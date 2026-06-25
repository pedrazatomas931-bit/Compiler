package prueba.ast;

import java.util.List;
import java.util.ArrayList;

/**
 * Nodo raíz del AST que representa un programa
 * Contiene una lista de funciones
 */
public class Program implements ASTNode {
    private List<Function> functions;
    private int line;
    private int column;

    public Program(List<Function> functions) {
        this.functions = functions != null ? functions : new ArrayList<>();
        this.line = 0;
        this.column = 0;
    }

    public Program() {
        this(new ArrayList<>());
    }

    public List<Function> getFunctions() {
        return functions;
    }

    public void addFunction(Function function) {
        functions.add(function);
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
        sb.append(spaces).append("Programa\n");
        for (Function func : functions) {
            sb.append(func.getTreeString(indent + 2));
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "Programa(" + functions.size() + " funciones)";
    }
}
