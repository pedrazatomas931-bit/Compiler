package prueba.ast;

/**
 * Visitante por defecto que imprime el árbol sintáctico
 */
public class PrintVisitor implements ASTVisitor {

    @Override
    public Object visit(Program node) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== PROGRAMA ===\n");
        for (Function func : node.getFunctions()) {
            sb.append(func.accept(this));
        }
        return sb.toString();
    }

    @Override
    public Object visit(Function node) {
        StringBuilder sb = new StringBuilder();
        sb.append("Función: ").append(node.getReturnType()).append(" ").append(node.getName()).append("(");
        for (int i = 0; i < node.getParameters().size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(node.getParameters().get(i).getType()).append(" ").append(node.getParameters().get(i).getName());
        }
        sb.append(")\n");
        
        if (node.getBody() != null) {
            sb.append(node.getBody().accept(this));
        }
        return sb.toString();
    }

    @Override
    public Object visit(Block node) {
        StringBuilder sb = new StringBuilder();
        for (Statement stmt : node.getStatements()) {
            sb.append(stmt.accept(this));
        }
        return sb.toString();
    }

    @Override
    public Object visit(Parameter node) {
        return node.getType() + " " + node.getName();
    }

    @Override
    public Object visit(Declaration node) {
        StringBuilder sb = new StringBuilder();
        String constStr = node.isConstant() ? "const " : "";
        sb.append(constStr).append(node.getType()).append(" ").append(node.getName());
        if (node.getInitialValue() != null) {
            sb.append(" = ").append(node.getInitialValue().accept(this));
        }
        sb.append(";\n");
        return sb.toString();
    }

    @Override
    public Object visit(Assignment node) {
        StringBuilder sb = new StringBuilder();
        sb.append(node.getVariable()).append(" ").append(node.getOperator().getSymbol()).append(" ");
        sb.append(node.getValue().accept(this)).append(";\n");
        return sb.toString();
    }

    @Override
    public Object visit(IfStatement node) {
        StringBuilder sb = new StringBuilder();
        sb.append("if (").append(node.getCondition().accept(this)).append(")\n");
        sb.append(node.getThenBranch().accept(this));
        if (node.hasElse()) {
            sb.append("else\n");
            sb.append(node.getElseBranch().accept(this));
        }
        return sb.toString();
    }

    @Override
    public Object visit(WhileStatement node) {
        StringBuilder sb = new StringBuilder();
        sb.append("while (").append(node.getCondition().accept(this)).append(")\n");
        sb.append(node.getBody().accept(this));
        return sb.toString();
    }

    @Override
    public Object visit(ReturnStatement node) {
        StringBuilder sb = new StringBuilder();
        sb.append("return");
        if (node.hasValue()) {
            sb.append(" ").append(node.getValue().accept(this));
        }
        sb.append(";\n");
        return sb.toString();
    }

    @Override
    public Object visit(ExpressionStatement node) {
        return node.getExpression().accept(this) + ";\n";
    }

    @Override
    public Object visit(FunctionCall node) {
        StringBuilder sb = new StringBuilder();
        sb.append(node.getFunctionName()).append("(");
        for (int i = 0; i < node.getArguments().size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(node.getArguments().get(i).accept(this));
        }
        sb.append(");\n");
        return sb.toString();
    }

    @Override
    public Object visit(BinaryOp node) {
        return "(" + node.getLeft().accept(this) + " " + 
               node.getOperator().getSymbol() + " " + 
               node.getRight().accept(this) + ")";
    }

    @Override
    public Object visit(UnaryOp node) {
        if (node.isPrefix()) {
            return node.getOperator().getSymbol() + node.getOperand().accept(this);
        } else {
            return node.getOperand().accept(this) + node.getOperator().getSymbol();
        }
    }

    @Override
    public Object visit(Literal node) {
        if (node.getType() == Literal.LiteralType.CHAR) {
            return "'" + node.getValue() + "'";
        }
        return String.valueOf(node.getValue());
    }

    @Override
    public Object visit(Identifier node) {
        return node.getName();
    }

    @Override
    public Object visit(FunctionCallExpr node) {
        StringBuilder sb = new StringBuilder();
        sb.append(node.getFunctionName()).append("(");
        for (int i = 0; i < node.getArguments().size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(node.getArguments().get(i).accept(this));
        }
        sb.append(")");
        return sb.toString();
    }
}
