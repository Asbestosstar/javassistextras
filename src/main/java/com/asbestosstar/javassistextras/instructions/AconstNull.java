package com.asbestosstar.javassistextras.instructions;

import java.util.List;

import javassist.bytecode.AttributeInfo;
import javassist.bytecode.Bytecode;
import javassist.bytecode.CodeIterator;
import javassist.bytecode.ConstPool;

public class AconstNull implements InstructionObject<AconstNull> {
    
    public static final int OPCODE = 0x01; // 1 in decimal

    @Override
    public Bytecode get(ConstPool pool, List<AttributeInfo> attrs) {
        Bytecode bytecode = new Bytecode(pool);

        bytecode.addOpcode(OPCODE); // aconst_null

        // Set max stack and locals based on deltas
        bytecode.setMaxStack(getStackDelta());
        bytecode.setMaxLocals(getLocalsDelta());

        return bytecode;
    }

    @Override
    public int getStackDelta() {
        return 1; // Pushes one null reference onto the operand stack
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
        return "aconst_null";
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

class AconstNullReader implements InstructionReader<AconstNull> {

    @Override
    public AconstNull read(CodeIterator iterator, ConstPool pool, List<AttributeInfo> attrs) {
        int pos = iterator.getMark();
        int opcode = iterator.byteAt(pos);
        
        if (opcode != AconstNull.OPCODE) {
            throw new IllegalArgumentException("Invalid opcode for AconstNull");
        }
        
        // No operand bytes to read
        return new AconstNull();
    }
}