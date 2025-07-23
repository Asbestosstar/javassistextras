package com.asbestosstar.javassistextras.instructions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javassist.bytecode.AttributeInfo;
import javassist.bytecode.CodeIterator;
import javassist.bytecode.ConstPool;

public class InstructionRegistry {

	/**
	 * Internal class to hold both instruction class and reader function.
	 */
	private static class InstructionEntry {
		@SuppressWarnings("rawtypes")
		private final Class<? extends InstructionObject> instructionClass;
		@SuppressWarnings("rawtypes")
		private final InstructionReader reader;

		public InstructionEntry(@SuppressWarnings("rawtypes") Class<? extends InstructionObject> instructionClass,
				@SuppressWarnings("rawtypes") InstructionReader reader) {
			this.instructionClass = instructionClass;
			this.reader = reader;
		}

		@SuppressWarnings("rawtypes")
		public Class<? extends InstructionObject> getInstructionClass() {
			return instructionClass;
		}

		@SuppressWarnings("rawtypes")
		public InstructionReader getReader() {
			return reader;
		}
	}

	/**
	 * Registry of JVM instructions mapped by their opcode. Each entry contains both
	 * the instruction class and a reader function.
	 */
	private static final Map<Integer, InstructionEntry> REGISTRY = new HashMap<>();

	static {
		REGISTRY.put(Bipush.OPCODE, new InstructionEntry(Bipush.class, new BipushReader()));
	}

	/**
	 * Registers an instruction class with the given opcode and reader function.
	 *
	 * @param opcode the opcode of the instruction
	 * @param clazz  the class implementing InstructionObject
	 * @param reader the function to read the instruction from a CodeIterator
	 */
	public static void put(int opcode, @SuppressWarnings("rawtypes") Class<? extends InstructionObject> clazz,
			@SuppressWarnings("rawtypes") InstructionReader reader) {
		REGISTRY.put(opcode, new InstructionEntry(clazz, reader));
	}

	/**
	 * Retrieves the instruction class for the given opcode.
	 *
	 * @param opcode the opcode of the instruction
	 * @return the class implementing InstructionObject, or null if not found
	 */
	@SuppressWarnings("rawtypes")
	public static Class<? extends InstructionObject> get(int opcode) {
		InstructionEntry entry = REGISTRY.get(opcode);
		return entry != null ? entry.getInstructionClass() : null;
	}

	/**
	 * Parses an instruction from the given CodeIterator at the specified position.
	 *
	 * @param opcode the opcode of the instruction
	 * @param ci     the CodeIterator to read from
	 * @param pos    the position in the CodeIterator
	 * @return the parsed InstructionObject
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static InstructionObject read(int opcode, CodeIterator ci,ConstPool pool,List<AttributeInfo> attrs) {
		InstructionEntry entry = REGISTRY.get(opcode);
		if (entry == null) {
			throw new IllegalArgumentException("Unknown opcode: " + opcode);
		}
		return entry.getReader().read(ci,pool,attrs);
	}
}