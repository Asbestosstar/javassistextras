package com.asbestosstar.javassistextras.instructions;

import java.util.List;

import javassist.bytecode.AttributeInfo;
import javassist.bytecode.Bytecode;
import javassist.bytecode.CodeIterator;
import javassist.bytecode.ConstPool;

public class Aaload implements InstructionObject<Aaload> {
    
    public static final int OPCODE = 0x32; // 50 in decimal

    @Override
    public Bytecode get(ConstPool pool, List<AttributeInfo> attrs) {
        Bytecode bytecode = new Bytecode(pool);

        bytecode.addOpcode(OPCODE); // aaload

        // Set max stack and locals based on deltas
        bytecode.setMaxStack(getStackDelta());
        bytecode.setMaxLocals(getLocalsDelta());

        return bytecode;
    }

    @Override
    public int getStackDelta() {
        return -1; // Pops 2 values (arrayref + index), pushes 1 value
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
        return "aaload";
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

class AaloadReader implements InstructionReader<Aaload> {

    @Override
    public Aaload read(CodeIterator iterator, ConstPool pool, List<AttributeInfo> attrs) {
        int pos = iterator.getMark();
        int opcode = iterator.byteAt(pos);
        
        if (opcode != Aaload.OPCODE) {
            throw new IllegalArgumentException("Invalid opcode for Aaload");
        }
        
        // No operand bytes to read
        return new Aaload();
    }
}