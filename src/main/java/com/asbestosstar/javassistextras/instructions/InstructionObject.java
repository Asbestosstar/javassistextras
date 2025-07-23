package com.asbestosstar.javassistextras.instructions;

import java.util.List;

import javassist.bytecode.AttributeInfo;
import javassist.bytecode.Bytecode;
import javassist.bytecode.ConstPool;

/**
 * Interface representing an extra bytecode instruction.
 */
public interface InstructionObject<T> {


	
	
	/**
	 * Returns a new Bytecode instance containing this instruction. This method is
	 * immutable and does not modify any external state.
	 *
	 * @return a new Bytecode containing this instruction
	 */
	public Bytecode get(ConstPool pool,List<AttributeInfo> attrs);

	/**
	 * Returns the change in operand stack size caused by this instruction. Positive
	 * for push, negative for pop, zero otherwise.
	 *
	 * @return the stack delta
	 */
	public int getStackDelta();

	/**
	 * Returns the change in local variable count caused by this instruction.
	 * Typically zero unless the instruction allocates new local variables.
	 *
	 * @return the local variable delta
	 */
	public int getLocalsDelta();

	/**
	 * Returns the opcode of this instruction.
	 *
	 * @return the opcode
	 */
	public int getOpcode();

	/**
	 * Returns the String form of the opcode
	 * @return opcode
	 */
	public String getOpcodeString();
	
	/**
	 * Returns the length of this instruction in bytes.
	 *
	 * @return the length
	 */
	public int getLength();
	
	/**
	 * The String form. Should be the same in javap -v -c
	 * @return
	 */
	public String toString();

}
