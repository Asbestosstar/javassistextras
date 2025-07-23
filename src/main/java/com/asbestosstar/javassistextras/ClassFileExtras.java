package com.asbestosstar.javassistextras;

import java.util.LinkedList;

import javassist.bytecode.ClassFile;
import javassist.bytecode.FieldInfo;
import javassist.bytecode.MethodInfo;

public class ClassFileExtras {

	public ClassFile file;
	
	public ClassFileExtras(ClassFile file) {
		// TODO Auto-generated constructor stub
		this.file=file;
	}
	
	public ClassFile get() {
		return file;
	}

	public LinkedList<MethodInfoExtras> getMethods(){
		LinkedList<MethodInfoExtras> ret = new LinkedList<MethodInfoExtras>();
		for(MethodInfo method:file.getMethods()) {
			ret.add(new MethodInfoExtras(method));
		}
		return ret;
	}
	
	public LinkedList<FieldInfoExtras> getFields(){
		LinkedList<FieldInfoExtras> ret = new LinkedList<FieldInfoExtras>();
		for(FieldInfo field:file.getFields()) {
			ret.add(new FieldInfoExtras(field));
		}
		return ret;
	}
	
	
}
