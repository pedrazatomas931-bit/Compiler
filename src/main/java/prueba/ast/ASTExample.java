package prueba.ast;

import java.util.*;

/**
 * Ejemplo de uso del AST
 * Demuestra cómo construir manualmente un programa Z80
 */
public class ASTExample {
    
    public static void main(String[] args) {
        // Crear un programa Z80 de ejemplo
        Program program = buildExampleProgram();
        
        // Imprimir el árbol sintáctico
        System.out.println("=== ÁRBOL SINTÁCTICO ===\n");
        System.out.println(ASTTreePrinter.print(program));
        
        // Imprimir el código generado
        System.out.println("\n=== CÓDIGO GENERADO ===\n");
        System.out.println(ASTTreePrinter.printCode(program));
        
        // Imprimir información detallada
        System.out.println("\n=== INFORMACIÓN DETALLADA ===\n");
        System.out.println(ASTTreePrinter.printDetailed(program));
    }
    
    /**
     * Construye un programa de ejemplo:
     * 
     * u8 main() {
     *     u8 x;
     *     x = 10;
     *     
     *     if (x > 5) {
     *         return 1;
     *     } else {
     *         return 0;
     *     }
     * }
     */
    static Program buildExampleProgram() {
        Program program = new Program();
        
        // Crear función main
        Block mainBlock = new Block();
        
        // u8 x;
        Declaration declX = new Declaration(Type.U8, "x");
        mainBlock.addStatement(declX);
        
        // x = 10;
        Literal ten = new Literal(10, Literal.LiteralType.INTEGER);
        Assignment assignX = new Assignment("x", ten);
        mainBlock.addStatement(assignX);
        
        // if (x > 5) ... else ...
        Identifier xId = new Identifier("x");
        Literal five = new Literal(5, Literal.LiteralType.INTEGER);
        BinaryOp condition = new BinaryOp(xId, five, BinaryOp.BinaryOperator.GT);
        
        // then: return 1;
        Literal one = new Literal(1, Literal.LiteralType.INTEGER);
        ReturnStatement thenReturn = new ReturnStatement(one);
        
        // else: return 0;
        Literal zero = new Literal(0, Literal.LiteralType.INTEGER);
        ReturnStatement elseReturn = new ReturnStatement(zero);
        
        IfStatement ifStmt = new IfStatement(condition, thenReturn, elseReturn);
        mainBlock.addStatement(ifStmt);
        
        // Crear función
        Function mainFunc = new Function(Type.U8, "main", new ArrayList<>(), mainBlock);
        program.addFunction(mainFunc);
        
        return program;
    }
    
    /**
     * Construye un programa más complejo con múltiples funciones
     */
    static Program buildComplexProgram() {
        Program program = new Program();
        
        // Primera función: sumar
        Block sumarBlock = new Block();
        sumarBlock.addStatement(new ReturnStatement(
            new BinaryOp(
                new Identifier("a"),
                new Identifier("b"),
                BinaryOp.BinaryOperator.PLUS
            )
        ));
        
        List<Parameter> sumarParams = new ArrayList<>();
        sumarParams.add(new Parameter(Type.U8, "a"));
        sumarParams.add(new Parameter(Type.U8, "b"));
        
        Function sumarFunc = new Function(Type.U8, "sumar", sumarParams, sumarBlock);
        program.addFunction(sumarFunc);
        
        // Segunda función: while loop
        Block whileBlock = new Block();
        Block whileBody = new Block();
        whileBody.addStatement(new Assignment("x", new BinaryOp(
            new Identifier("x"),
            new Literal(1, Literal.LiteralType.INTEGER),
            BinaryOp.BinaryOperator.MINUS
        )));
        
        WhileStatement whileStmt = new WhileStatement(
            new BinaryOp(
                new Identifier("x"),
                new Literal(0, Literal.LiteralType.INTEGER),
                BinaryOp.BinaryOperator.GT
            ),
            whileBody
        );
        whileBlock.addStatement(whileStmt);
        
        Function whileFunc = new Function(Type.VOID, "loopTest", new ArrayList<>(), whileBlock);
        program.addFunction(whileFunc);
        
        return program;
    }
}
