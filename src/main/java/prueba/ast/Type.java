package prueba.ast;

/**
 * Representa los tipos de datos soportados
 */
public enum Type {
    U8("u8"),
    I8("i8"),
    U16("u16"),
    I16("i16"),
    BOOL("bool"),
    VOID("void"),
    CHAR("char");

    private final String name;

    Type(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static Type fromString(String typeName) {
        for (Type type : Type.values()) {
            if (type.name.equalsIgnoreCase(typeName)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Tipo desconocido: " + typeName);
    }

    @Override
    public String toString() {
        return name;
    }
}
