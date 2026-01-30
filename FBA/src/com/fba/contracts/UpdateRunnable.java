package com.fba.contracts;

@FunctionalInterface
public interface UpdateRunnable {
	void execute() throws InterruptedException;
}
