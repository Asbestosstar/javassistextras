package com.asbestosstar.javassistextras.instructions;

import java.util.List;

import javassist.bytecode.AttributeInfo;
import javassist.bytecode.Bytecode;
import javassist.bytecode.CodeIterator;
import javassist.bytecode.ConstPool;

public class Bipush implements InstructionObject<Bipush> {
    
	
	private final int value;
	public static int OPCODE=16;

    public Bipush(int value) {
        this.value = value;
    }

    @Override
    public Bytecode get(ConstPool pool,List<AttributeInfo> attrs) {
        Bytecode bytecode = new Bytecode(pool);

        bytecode.addOpcode(OPCODE); // bipush
        bytecode.add(value);

        // Set max stack and locals based on deltas
        bytecode.setMaxStack(getStackDelta());
        bytecode.setMaxLocals(getLocalsDelta());

        return bytecode;
    }

    @Override
    public int getStackDelta() {
        return 1; // Pushes one item onto the operand stack
    }

    @Override
    public int getLocalsDelta() {
        return 0; // No local variable changes
    }

    @Override
    public int getOpcode() {
        return OPCODE; // Opcode for bipush
    }

    @Override
    public String getOpcodeString() {
        return "bipush";
    }

    @Override
    public int getLength() {
        return 2; // 1 byte for opcode, 1 byte for operand
    }

    @Override
    public String toString() {
        return getOpcodeString() + " " + (value & 0xFF); // Ensure byte is treated as unsigned
    }

}

class BipushReader implements InstructionReader<Bipush>{

	@Override
	public Bipush read(CodeIterator iterator,ConstPool pool,List<AttributeInfo> attrs) {
		// TODO Auto-generated method stub
		int pos=iterator.getMark();
		int opcode = iterator.byteAt(pos);
        if (opcode != Bipush.OPCODE) {
            throw new IllegalArgumentException("Invalid opcode for Bipush");
        }
        byte value = (byte) iterator.byteAt(pos + 1);
        return new Bipush(value);
	}
	
}