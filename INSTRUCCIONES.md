# 🖥️ COMPILADOR Z80 - Interfaz Gráfica

## ⚡ Inicio Rápido

Desde PowerShell en el directorio del proyecto:

```powershell
.\run-gui.ps1
```

¡Eso es todo! La interfaz gráfica se abrirá automáticamente.

---

## 📋 Funcionalidades

### ✅ Análisis Léxico
Identifica y lista todos los **tokens** del código ingresado:
- Tipo de token
- Valor del token
- Posición (línea y columna)

### ✅ Análisis Sintáctico  
Valida que el código siga la **gramática Z80** correctamente:
- Resultado exitoso o error detallado
- Información sobre problemas de sintaxis

---

## 🎯 Cómo Usar

1. **Escribe código Z80** en el área superior izquierda
2. **Presiona "Análisis Léxico"** para ver los tokens
3. **Presiona "Análisis Sintáctico"** para validar la gramática
4. **Presiona "Limpiar"** para empezar de nuevo

### Ejemplo de Código Z80:
```z80asm
u8 valor;
valor = 10;

if (valor > 5) {
    return 1;
} else {
    return 0;
}
```

---

## 📁 Scripts Disponibles

| Script | Función |
|--------|---------|
| `run-gui.ps1` | Compila y ejecuta (usar siempre primero) |
| `run.ps1` | Solo ejecuta (para usos posteriores) |

---

## 🔧 Compilación Manual (Opcional)

Si prefieres compilar paso a paso:

### 1️⃣ Generar Parser
```powershell
cd src\parser
java -jar ..\..\lib\java-cup-11b.jar -parser ParserZ80 -symbols sym parserZ80.cup
cd ..\..
```

### 2️⃣ Generar Lexer  
```powershell
cd src\lexer
java -jar ..\..\lib\jflex-full-1.9.1.jar lexerZ80_CUP.flex
cd ..\..
```

### 3️⃣ Compilar
```powershell
javac -cp "lib\java-cup-11b-runtime.jar" -d build `
  sym.java src\parser\ParserZ80.java src\lexer\LexerZ80.java `
  src\main\java\prueba\CompilerGUI.java src\main\java\prueba\Main.java
```

### 4️⃣ Ejecutar
```powershell
java -cp "build;lib\java-cup-11b-runtime.jar" CompilerGUI
```

---

## ⚙️ Requisitos

- ✅ Java 8 o superior
- ✅ PowerShell 5.0+
- ✅ Archivos JAR en `lib/`:
  - `java-cup-11b.jar`
  - `java-cup-11b-runtime.jar`
  - `jflex-full-1.9.1.jar`

---

## 🐛 Solución de Problemas

**"Error: Could not find or load main class CompilerGUI"**
→ Ejecuta `run-gui.ps1` primero para compilar

**"Error en análisis léxico"**
→ Revisa la sintaxis de tu código Z80

**La ventana no aparece**
→ Verifica que Java está en tu PATH: `java -version`

---

## 📚 Más Información

Ver `README.md` para documentación completa.
