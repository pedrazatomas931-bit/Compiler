# Z80 Compiler GUI - Guía de Uso

## Descripción
Interfaz gráfica para analizar código Z80 con análisis léxico y sintáctico.

## Requisitos
- Java 8 o superior
- Los archivos JAR necesarios en `lib/`:
  - `java-cup-11b.jar`
  - `java-cup-11b-runtime.jar`
  - `jflex-full-1.9.1.jar`

## Compilación y Ejecución

### Opción 1: Usar el script PowerShell (Recomendado)
```powershell
cd c:\Users\cc\Documents\Compiler1z\compiler
.\run-gui.ps1
```

### Opción 2: Compilación manual

**Paso 1: Generar Parser (CUP)**
```powershell
cd src\parser
java -jar ..\..\lib\java-cup-11b.jar -parser ParserZ80 -symbols sym parserZ80.cup
```

**Paso 2: Generar Lexer (JFlex)**
```powershell
cd ..\lexer
java -jar ..\..\lib\jflex-full-1.9.1.jar lexerZ80_CUP.flex
cd ..\..
```

**Paso 3: Compilar todo**
```powershell
javac -cp "lib\java-cup-11b-runtime.jar" -d build `
  sym.java `
  src\parser\ParserZ80.java `
  src\lexer\LexerZ80.java `
  src\main\java\prueba\CompilerGUI.java `
  src\main\java\prueba\Main.java
```

**Paso 4: Ejecutar GUI**
```powershell
java -cp "build;lib\java-cup-11b-runtime.jar" CompilerGUI
```

## Uso de la Interfaz

### 1. Ingreso de Código
- Escribe tu código Z80 en el área **"Código Fuente"** (superior izquierda)
- Puedes copiar y pegar código directamente

### 2. Análisis Léxico
- Presiona el botón **"Análisis Léxico"**
- Se mostrarán todos los tokens identificados en el panel inferior derecho
- Información mostrada:
  - Número de token
  - Tipo de token (nombre del terminal)
  - Valor del token (si aplica)
  - Línea y columna del token

### 3. Análisis Sintáctico
- Presiona el botón **"Análisis Sintáctico"**
- Se verificará si el código es válido según la gramática Z80
- Resultado:
  - ✓ Si el análisis es exitoso
  - ✗ Si hay errores de sintaxis (mostrará el error)

### 4. Botón Limpiar
- Vacía todos los campos para empezar de nuevo

## Ejemplo de Código Z80

```
u8 variable;
variable = 5;

if (variable > 3) {
    return 1;
}
```

## Estructura del Proyecto

```
compiler/
├── lib/                           # Librerías JAR
│   ├── java-cup-11b.jar
│   ├── java-cup-11b-runtime.jar
│   └── jflex-full-1.9.1.jar
├── src/
│   ├── lexer/
│   │   ├── lexerZ80_CUP.flex     # Especificación del lexer
│   │   ├── LexerZ80.java         # Generado por JFlex
│   │   └── LexerZ80.java~        # Backup
│   ├── parser/
│   │   ├── parserZ80.cup         # Especificación del parser
│   │   └── ParserZ80.java        # Generado por CUP
│   ├── main/java/prueba/
│   │   ├── CompilerGUI.java      # Interfaz gráfica
│   │   └── Main.java             # Programa principal
│   └── test/java/
│       └── prueba.txt            # Archivo de prueba
├── build/                         # Archivos compilados (generado)
├── sym.java                       # Símbolos del parser (generado)
├── run-gui.ps1                    # Script para ejecutar
└── README.md                      # Este archivo
```

## Solución de Problemas

### "Error: Could not find or load main class CompilerGUI"
- Asegúrate de estar en el directorio correcto del proyecto
- Verifica que el directorio `build/` existe y tiene los archivos compilados

### "Error en análisis léxico" o "Error en análisis sintáctico"
- Revisa la sintaxis del código Z80 ingresado
- Consulta el panel inferior derecho para detalles del error

### Interfaz gráfica no aparece
- Verifica que Java está correctamente instalado
- Intenta ejecutar manualmente en PowerShell para ver mensajes de error

## Comandos Rápidos

Limpiar archivos generados:
```powershell
Remove-Item build -Recurse -Force
Remove-Item sym.java, src\parser\ParserZ80.java, src\lexer\LexerZ80.java -Force
```

## Autor
Compilador Z80 - Proyecto Educativo
