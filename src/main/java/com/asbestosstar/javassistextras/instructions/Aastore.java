package com.asbestosstar.javassistextras.instructions;

import java.util.List;

import javassist.bytecode.AttributeInfo;
import javassist.bytecode.Bytecode;
import javassist.bytecode.CodeIterator;
import javassist.bytecode.ConstPool;

public class Aastore implements InstructionObject<Aastore> {
    
    public static final int OPCODE = 0x53; // 83 in decimal

    @Override
    public Bytecode get(ConstPool pool, List<AttributeInfo> attrs) {
        Bytecode bytecode = new Bytecode(pool);

        bytecode.addOpcode(OPCODE); // aastore

        // Set max stack and locals based on deltas
        bytecode.setMaxStack(getStackDelta());
        bytecode.setMaxLocals(getLocalsDelta());

        return bytecode;
    }

    @Override
    public int getStackDelta() {
        return -3; // Pops 3 values (arrayref, index, value)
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
        return "aastore";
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

class AastoreReader implements InstructionReader<Aastore> {

    @Override
    public Aastore read(CodeIterator iterator, ConstPool pool, List<AttributeInfo> attrs) {
        int pos = iterator.getMark();
        int opcode = iterator.byteAt(pos);
        
        if (opcode != Aastore.OPCODE) {
            throw new IllegalArgumentException("Invalid opcode for Aastore");
        }
        
        // No operand bytes to read
        return new Aastore();
    }
}