package prueba.ast;

import java.util.List;
import java.util.ArrayList;

/**
 * Representa una llamada a función dentro de una expresión
 */
public class FunctionCallExpr extends Expression {
    private String functionName;
    private List<Expression> arguments;

    public FunctionCallExpr(String functionName, List<Expression> arguments) {
        super();
        this.functionName = functionName;
        this.arguments = arguments != null ? arguments : new ArrayList<>();
    }

    public FunctionCallExpr(String functionName) {
        this(functionName, new ArrayList<>());
    }

    public String getFunctionName() {
        return functionName;
    }

    public void setFunctionName(String functionName) {
        this.functionName = functionName;
    }

    public List<Expression> getArguments() {
        return arguments;
    }

    public void addArgument(Expression argument) {
        arguments.add(argument);
    }

    @Override
    public Object accept(ASTVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getTreeString(int indent) {
        StringBuilder sb = new StringBuilder();
        String spaces = " ".repeat(indent);
        sb.append(spaces).append("Llamada a función: ").append(functionName).append("()\n");
        
        if (!arguments.isEmpty()) {
            sb.append(spaces).append("  Argumentos:\n");
            for (Expression arg : arguments) {
                if (arg instanceof ASTNode) {
                    sb.append(((ASTNode) arg).getTreeString(indent + 4));
                }
            }
        }
        
        return sb.toString();
    }

    @Override
    public String toString() {
        return functionName + "(" + arguments.size() + ")";
    }
}
