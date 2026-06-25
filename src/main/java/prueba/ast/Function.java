package prueba.ast;

import java.util.List;
import java.util.ArrayList;

/**
 * Representa una función en el programa
 */
public class Function implements ASTNode {
    private Type returnType;
    private String name;
    private List<Parameter> parameters;
    private Block body;
    private int line;
    private int column;

    public Function(Type returnType, String name, List<Parameter> parameters, Block body) {
        this.returnType = returnType;
        this.name = name;
        this.parameters = parameters != null ? parameters : new ArrayList<>();
        this.body = body;
        this.line = 0;
        this.column = 0;
    }

    public Type getReturnType() {
        return returnType;
    }

    public void setReturnType(Type returnType) {
        this.returnType = returnType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Parameter> getParameters() {
        return parameters;
    }

    public void addParameter(Parameter parameter) {
        parameters.add(parameter);
    }

    public Block getBody() {
        return body;
    }

    public void setBody(Block body) {
        this.body = body;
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
        sb.append(spaces).append("Función: ").append(returnType).append(" ").append(name).append("()\n");
        
        if (!parameters.isEmpty()) {
            sb.append(spaces).append("  Parámetros:\n");
            for (Parameter param : parameters) {
                sb.append(param.getTreeString(indent + 4));
            }
        }
        
        if (body != null) {
            sb.append(body.getTreeString(indent + 2));
        }
        
        return sb.toString();
    }

    @Override
    public String toString() {
        return returnType + " " + name + "(" + parameters.size() + " params)";
    }
}
