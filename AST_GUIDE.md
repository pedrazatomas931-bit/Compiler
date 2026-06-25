# Guía del Abstract Syntax Tree (AST)

## Estructura del AST

El AST ha sido creado en el paquete `prueba.ast` con una estructura completa que representa el compilador Z80.

### Clases Base

- **ASTNode**: Interfaz base para todos los nodos
- **ASTVisitor**: Interfaz para el patrón Visitor (para recorrer el AST)
- **Type**: Enum con los tipos de datos soportados

### Nodos Principales

#### Program
```java
Program program = new Program();
program.addFunction(new Function(...));
```

#### Function
```java
Function func = new Function(Type.U8, "main", parameters, body);
```

#### Block
```java
Block block = new Block();
block.addStatement(new Declaration(...));
```

### Sentencias (Statement)

Todas herdan de `Statement`:

1. **Declaration** - Declaración de variables
   ```java
   Declaration decl = new Declaration(Type.U8, "valor", initialExpr);
   ```

2. **Assignment** - Asignación de valores
   ```java
   Assignment assign = new Assignment("valor", expr, Assignment.AssignmentOp.ASSIGN);
   ```

3. **IfStatement** - Sentencia if-else
   ```java
   IfStatement ifStmt = new IfStatement(condition, thenBranch, elseBranch);
   ```

4. **WhileStatement** - Bucle while
   ```java
   WhileStatement whileStmt = new WhileStatement(condition, body);
   ```

5. **ReturnStatement** - Retorno de función
   ```java
   ReturnStatement returnStmt = new ReturnStatement(value);
   ```

6. **ExpressionStatement** - Sentencia que es una expresión
   ```java
   ExpressionStatement exprStmt = new ExpressionStatement(expr);
   ```

7. **FunctionCall** - Llamada a función como sentencia
   ```java
   FunctionCall call = new FunctionCall("printf", arguments);
   ```

### Expresiones (Expression)

Todas herdan de `Expression`:

1. **BinaryOp** - Operaciones binarias (+, -, *, /, ==, !=, <, >, <=, >=, &&, ||, %)
   ```java
   BinaryOp binop = new BinaryOp(left, right, BinaryOp.BinaryOperator.PLUS);
   ```

2. **UnaryOp** - Operaciones unarias (!, -)
   ```java
   UnaryOp unop = new UnaryOp(operand, UnaryOp.UnaryOperator.NOT);
   ```

3. **Identifier** - Identificador (variable)
   ```java
   Identifier id = new Identifier("x");
   ```

4. **Literal** - Constante (número, carácter, booleano)
   ```java
   Literal lit = new Literal(42, Literal.LiteralType.INTEGER);
   ```

5. **FunctionCallExpr** - Llamada a función en expresión
   ```java
   FunctionCallExpr funcCall = new FunctionCallExpr("sqrt", arguments);
   ```

## Uso del Patrón Visitor

### PrintVisitor (Visitante por defecto)
```java
PrintVisitor visitor = new PrintVisitor();
String code = (String) ast.accept(visitor);
System.out.println(code);
```

### Crear tu propio Visitante

```java
public class MiVisitor implements ASTVisitor {
    @Override
    public Object visit(Program node) {
        // Tu lógica aquí
        return result;
    }
    
    @Override
    public Object visit(Function node) {
        // Tu lógica aquí
        return result;
    }
    
    // Implementar todos los métodos...
}
```

## Impresión del AST

### Visualización de árbol
```java
String tree = ASTTreePrinter.print(program);
System.out.println(tree);
```

### Código generado
```java
String code = ASTTreePrinter.printCode(program);
System.out.println(code);
```

### Información detallada
```java
String detailed = ASTTreePrinter.printDetailed(program);
System.out.println(detailed);
```

## Integración con el Parser

Para integrar el AST con el parser (parserZ80.cup), añade acciones a las reglas gramaticales:

```cup
programa
    ::= lista_funciones {: RESULT = new Program(lista_funciones); :}
    ;

funcion
    ::= tipo IDENTIFICADOR
        PARENTESIS_ABRE
        parametros
        PARENTESIS_CIERRA
        bloque
    {: RESULT = new Function(tipo, IDENTIFICADOR, parametros, bloque); :}
    ;
```

## Ejemplo Completo

```java
// Crear programa
Program program = new Program();

// Crear parámetros
List<Parameter> params = new ArrayList<>();
params.add(new Parameter(Type.U8, "x"));

// Crear bloque
Block block = new Block();
block.addStatement(new ReturnStatement(new Identifier("x")));

// Crear función
Function func = new Function(Type.U8, "main", params, block);
program.addFunction(func);

// Imprimir AST
System.out.println(ASTTreePrinter.printDetailed(program));
```

## Archivos Creados

- `ASTNode.java` - Interfaz base
- `ASTVisitor.java` - Interfaz Visitor
- `Type.java` - Tipos de datos
- `Program.java` - Programa
- `Function.java` - Función
- `Parameter.java` - Parámetro
- `Block.java` - Bloque
- `Statement.java` - Clase abstracta para sentencias
  - `Declaration.java` - Declaración
  - `Assignment.java` - Asignación
  - `IfStatement.java` - If-else
  - `WhileStatement.java` - While
  - `ReturnStatement.java` - Return
  - `ExpressionStatement.java` - Sentencia expresión
  - `FunctionCall.java` - Llamada a función
- `Expression.java` - Clase abstracta para expresiones
  - `BinaryOp.java` - Operación binaria
  - `UnaryOp.java` - Operación unaria
  - `Identifier.java` - Identificador
  - `Literal.java` - Literal
  - `FunctionCallExpr.java` - Llamada a función
- `PrintVisitor.java` - Visitante por defecto
- `ASTTreePrinter.java` - Utilidades de impresión
