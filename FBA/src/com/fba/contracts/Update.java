package com.fba.contracts;

@FunctionalInterface
public interface Update {
	
	public static final int NORMAL = 1;
	
	public static final int ASYNC = 2;
	
	void execute();
}
