package com.asbestosstar.javassistextras.instructions;

import java.util.List;

import javassist.bytecode.AttributeInfo;
import javassist.bytecode.CodeIterator;
import javassist.bytecode.ConstPool;

/**
 * An interface of the reader for Instructions
 * @param <T> The Instruction Object Class
 */
@SuppressWarnings("rawtypes")
public interface InstructionReader<T extends InstructionObject> {

	/**
	 * Gets the instace of the Instruction from the iterator
	 * @param iterator
	 * @return
	 */
	public T read(CodeIterator iterator,ConstPool pool,List<AttributeInfo> attrs);
	
}
