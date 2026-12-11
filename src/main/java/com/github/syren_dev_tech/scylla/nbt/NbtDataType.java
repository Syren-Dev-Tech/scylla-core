package com.github.syren_dev_tech.scylla.nbt;

import java.util.Objects;

/**
 * Enumeration of supported NBT data types with utility methods for parsing and validation.
 */
public enum NbtDataType {
    STRING,
    INTEGER,
    BOOLEAN,
    FLOAT,
    DOUBLE,
    LONG,
    SHORT,
    BYTE,
    LIST,
    COMPOUND;

    /**
     * Parses an NBT data type name and returns the corresponding enum constant.
     *
     * @param typeName The name of the NBT type (case-insensitive)
     * @return The corresponding NbtDataType
     * @throws IllegalArgumentException if the type name is not recognized
     * @throws NullPointerException if typeName is null
     */
    public static NbtDataType fromName(String typeName) {
        String normalized = Objects.requireNonNull(typeName, "NBT type name cannot be null").trim().toUpperCase();

        return switch (normalized) {
            case "STRING" -> STRING;
            case "INTEGER", "INT" -> INTEGER;
            case "BOOLEAN", "BOOL" -> BOOLEAN;
            case "FLOAT" -> FLOAT;
            case "DOUBLE" -> DOUBLE;
            case "LONG" -> LONG;
            case "SHORT" -> SHORT;
            case "BYTE" -> BYTE;
            case "LIST", "ARRAY" -> LIST;
            case "COMPOUND", "OBJECT" -> COMPOUND;
            default -> throw new IllegalArgumentException("Unsupported NBT data type: " + typeName);
        };
    }
}
