package com.asbestosstar.javassistextras.instructions;

import java.util.List;

import javassist.bytecode.AttributeInfo;
import javassist.bytecode.Bytecode;
import javassist.bytecode.CodeIterator;
import javassist.bytecode.ConstPool;

public class Aload3 implements InstructionObject<Aload3> {
    
    public static final int OPCODE = 0x2D; // 45 in decimal

    @Override
    public Bytecode get(ConstPool pool, List<AttributeInfo> attrs) {
        Bytecode bytecode = new Bytecode(pool);

        bytecode.addOpcode(OPCODE); // aload_3

        // Set max stack and locals based on deltas
        bytecode.setMaxStack(getStackDelta());
        bytecode.setMaxLocals(getLocalsDelta());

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
        return "aload_3";
    }

    @Override
    public int getLength() {
        return 1; // Single-byte opcode
    }

    @Override
    public String toString() {
        return getOpcodeString();
    }
}

class Aload3Reader implements InstructionReader<Aload3> {

    @Override
    public Aload3 read(CodeIterator iterator, ConstPool pool, List<AttributeInfo> attrs) {
        int pos = iterator.getMark();
        int opcode = iterator.byteAt(pos);
        
        if (opcode != Aload3.OPCODE) {
            throw new IllegalArgumentException("Invalid opcode for Aload3");
        }
        
        return new Aload3();
    }
}