package com.asbestosstar.javassistextras.instructions;

import java.util.List;

import javassist.bytecode.AttributeInfo;
import javassist.bytecode.Bytecode;
import javassist.bytecode.CodeIterator;
import javassist.bytecode.ConstPool;

public class Aload implements InstructionObject<Aload> {
    
    private final int index;
    public static final int OPCODE = 0x19; // 25 in decimal

    public Aload(int index) {
        this.index = index;
    }

    @Override
    public Bytecode get(ConstPool pool, List<AttributeInfo> attrs) {
        Bytecode bytecode = new Bytecode(pool);

        bytecode.addAload(index);

        return bytecode;
    }

    @Override
    public int getStackDelta() {
        return 1; // Pushes one object reference onto the operand stack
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
        return "aload";
    }

    @Override
    public int getLength() {
        return 2; // 1 byte for opcode, 1 byte for index
    }

    @Override
    public String toString() {
        return getOpcodeString() + " " + (index & 0xFF); // Ensure index is treated as unsigned
    }
}

class AloadReader implements InstructionReader<Aload> {

    @Override
    public Aload read(CodeIterator iterator, ConstPool pool, List<AttributeInfo> attrs) {
        int pos = iterator.getMark();
        int opcode = iterator.byteAt(pos);
        
        if (opcode != Aload.OPCODE) {
            throw new IllegalArgumentException("Invalid opcode for Aload");
        }
        
        byte index = (byte) iterator.byteAt(pos + 1);
        return new Aload(index);
    }
}