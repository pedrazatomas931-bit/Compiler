# Integración AST - Compilador Z80

## ✅ Cambios Realizados

### 1. Parser (parserZ80.cup)
- ✓ Importadas las clases del AST
- ✓ Añadidas acciones a todas las reglas gramaticales para generar nodos del AST
- ✓ Todos los símbolos terminales y no-terminales tienen tipos específicos
- ✓ El parser ahora retorna un objeto `Program` (raíz del AST)

### 2. Lexer (lexerZ80_CUP.flex)
- ✓ Los tokens devuelven valores correctos:
  - Números (integer, hex, binario)
  - Identificadores (string)
  - Tipos (string)
  - Caracteres (string)

### 3. Clases de Aplicación
- ✓ **Main.java** - Actualizado para mostrar el AST generado
- ✓ **CompilerGUI.java** - Actualizado para mostrar el árbol sintáctico en la interfaz gráfica

## 🔄 Flujo de Compilación

```
Código Fuente Z80
       ↓
    Lexer (lexerZ80_CUP.flex)
       ↓
   Tokens
       ↓
    Parser (parserZ80.cup)
       ↓
   Abstract Syntax Tree (AST)
       ↓
   Impresión del árbol
```

## 📦 Estructura del AST Generado

El parser ahora genera la siguiente estructura:

```
Program
├── Function
│   ├── Type (u8, i8, u16, i16, bool, void, char)
│   ├── String (nombre)
│   ├── List<Parameter>
│   │   └── Parameter (tipo, nombre)
│   └── Block
│       └── List<Statement>
│           ├── Declaration (tipo, nombre, valor_inicial, es_constante)
│           ├── Assignment (variable, valor, operador)
│           ├── IfStatement (condición, rama_then, rama_else)
│           ├── WhileStatement (condición, cuerpo)
│           ├── ReturnStatement (valor)
│           ├── ExpressionStatement (expresión)
│           └── FunctionCall (nombre, argumentos)
│
├── Expression
│   ├── BinaryOp (izquierda, derecha, operador)
│   ├── UnaryOp (operando, operador)
│   ├── Identifier (nombre)
│   ├── Literal (valor, tipo)
│   └── FunctionCallExpr (nombre, argumentos)
```

## 🛠️ Compilación Paso a Paso

### 1. Generar el Parser desde CUP

```powershell
cd src\parser
java -jar ..\..\lib\java-cup-11b.jar -parser ParserZ80 -symbols sym parserZ80.cup
cd ..\..
```

**Nota:** Esto generará `ParserZ80.java` y `sym.java` basados en las reglas y acciones del AST.

### 2. Generar el Lexer desde FLEX

```powershell
cd src\lexer
java -jar ..\..\lib\jflex-full-1.9.1.jar lexerZ80_CUP.flex
cd ..\..
```

**Nota:** Esto generará `LexerZ80.java` con el análisis léxico actualizado.

### 3. Compilar Todos los Archivos

```powershell
javac -cp "lib\java-cup-11b-runtime.jar" -d build `
  src\parser\sym.java `
  src\parser\ParserZ80.java `
  src\lexer\LexerZ80.java `
  src\main\java\prueba\*.java `
  src\main\java\prueba\ast\*.java
```

### 4. Ejecutar (Línea de Comandos)

```powershell
java -cp "build;lib\java-cup-11b-runtime.jar" prueba.Main
```

### 5. Ejecutar GUI

```powershell
java -cp "build;lib\java-cup-11b-runtime.jar" prueba.CompilerGUI
```

### Uso Rápido

```powershell
.\run-gui.ps1
```

## 📊 Salida del AST

El programa ahora muestra:

1. **Árbol Sintáctico** - Estructura jerárquica del programa
2. **Código Regenerado** - Reconstrucción del código original desde el AST

### Ejemplo:

```
Código de entrada:
u8 main() {
    u8 x;
    x = 10;
    if (x > 5) {
        return 1;
    }
}

Salida - Árbol Sintáctico:
Programa
  Función: u8 main()
    Bloque
      Declaración: u8 x
      Asignación: x =
        Literal (INTEGER): 10
      Sentencia IF
        Condición:
          Operación Binaria: >
            Identificador: x
            Literal (INTEGER): 5
        Rama Then:
          Return:
            Literal (INTEGER): 1

Salida - Código Regenerado:
u8 main();
u8 x;
x = 10;
if (x > 5)
return 1;
```

## 🔧 Uso Programático del AST

Para usar el AST en tu código:

```java
import prueba.ast.*;

// El parser retorna un Program
Program ast = (Program) parser.parse().value;

// Acceder a las funciones
for (Function func : ast.getFunctions()) {
    System.out.println("Función: " + func.getName());
    System.out.println("Retorna: " + func.getReturnType());
    
    // Acceder a las sentencias
    for (Statement stmt : func.getBody().getStatements()) {
        // Procesar cada sentencia
    }
}

// Imprimir el árbol
System.out.println(ASTTreePrinter.print(ast));

// Regenerar código
System.out.println(ASTTreePrinter.printCode(ast));
```

## 🎯 Visitantes Personalizados

Puedes crear visitantes para realizar análisis personalizados:

```java
public class MiAnalisis implements ASTVisitor {
    @Override
    public Object visit(Function node) {
        // Tu lógica aquí
        System.out.println("Función: " + node.getName());
        return null;
    }
    
    @Override
    public Object visit(Declaration node) {
        // Tu lógica aquí
        System.out.println("Declaración: " + node.getName());
        return null;
    }
    
    // Implementar todos los demás métodos...
}

// Usar el visitante
MiAnalisis analisis = new MiAnalisis();
ast.accept(analisis);
```

## 📝 Archivos Modificados

### Parser
- `src/parser/parserZ80.cup` - Añadidas acciones del AST

### Lexer
- `src/lexer/lexerZ80_CUP.flex` - Devuelve valores de tokens

### Aplicación
- `src/main/java/prueba/Main.java` - Muestra el AST
- `src/main/java/prueba/CompilerGUI.java` - Muestra el AST en la GUI

## 🚀 Próximos Pasos

1. **Análisis Semántico** - Crear visitantes para análisis de tipos y alcance
2. **Optimización** - Transformar el AST para optimizaciones
3. **Generación de Código** - Generar código máquina desde el AST
4. **Validación** - Detectar errores semánticos

## ❓ Troubleshooting

### Error: "no puede encontrar el símbolo: class Program"
- Asegúrate de que el parser fue regenerado con `java-cup`
- Verifica que los archivos AST estén en `src/main/java/prueba/ast/`

### Error: "Símbolos no definidos en el parser"
- Regenera el parser: `java -jar lib/java-cup-11b.jar ...`
- Regenera el lexer: `java -jar lib/jflex-full-1.9.1.jar ...`

### El AST no se genera correctamente
- Verifica que el lexer devuelva valores correctos
- Comprueba que las acciones del parser sean correctas
- Revisa los mensajes de error del compilador

## 📚 Referencias

- Documentación del AST: [AST_GUIDE.md](AST_GUIDE.md)
- CUP (Java Compiler Compiler): http://www2.cs.tum.edu/projects/cup/
- JFLEX: https://jflex.de/
