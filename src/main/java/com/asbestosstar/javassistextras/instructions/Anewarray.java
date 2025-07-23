package com.asbestosstar.javassistextras.instructions;

import java.util.List;
import javassist.bytecode.AttributeInfo;
import javassist.bytecode.Bytecode;
import javassist.bytecode.CodeIterator;
import javassist.bytecode.ConstPool;

public class Anewarray implements InstructionObject<Anewarray> {
    
    private final String className;  // e.g., "java/lang/Object"
    public static final int OPCODE = 0xBD; // 189 in decimal

    public Anewarray(String className) {
        this.className = className;
    }

    @Override
    public Bytecode get(ConstPool pool, List<AttributeInfo> attrs) {
        Bytecode bytecode = new Bytecode(pool);

        // Add class to constant pool (returns index of CONSTANT_Class)
        bytecode.addAnewarray(className);
        return bytecode;
    }

    @Override
    public int getStackDelta() {
        return -1; // Pops 1 (count), pushes 1 (arrayref)
    }

    @Override
    public int getLocalsDelta() {
        return 0; // No local variable changes
    }

    @Override
    public int getOpcode() {
        return OPCODE;
    }

    @Override
    public String getOpcodeString() {
        return "anewarray";
    }

    @Override
    public int getLength() {
        return 3; // 1 byte opcode + 2 byte index
    }

    @Override
    public String toString() {
        return getOpcodeString() + " " + className;
    }
}

class AnewarrayReader implements InstructionReader<Anewarray> {

    @Override
    public Anewarray read(CodeIterator iterator, ConstPool pool, List<AttributeInfo> attrs) {
        int pos = iterator.getMark();
        int opcode = iterator.byteAt(pos);
        
        if (opcode != Anewarray.OPCODE) {
            throw new IllegalArgumentException("Invalid opcode for Anewarray");
        }
        
        // Read 2-byte index
        int indexByte1 = iterator.byteAt(pos + 1) & 0xFF;
        int indexByte2 = iterator.byteAt(pos + 2) & 0xFF;
        int index = (indexByte1 << 8) | indexByte2;
        
        // Resolve class name from constant pool
        String resolvedClassName = pool.getClassInfo(index);
        
        return new Anewarray(resolvedClassName);
    }
}