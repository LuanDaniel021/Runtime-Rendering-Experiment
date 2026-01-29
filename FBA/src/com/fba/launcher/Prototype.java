package com.fba.launcher;

import java.awt.Frame;

import com.fba.contracts.Focus;
import com.fba.contracts.Keyboard;
import com.fba.contracts.Mouse;
import com.fba.contracts.Window;

abstract class Prototype implements Runnable, Window, Keyboard, Focus, Mouse {

	public abstract void inicialize();
	
	private final Thread thread;
	
	private final Frame frame;
	
	public Prototype() {
		this.thread = new Thread(  );
		this.frame = new Frame();
	}
	
	@Override
	public void run() {}
	
	public Thread getThread() {
		return thread;
	}
	
	public Frame getFrame() {
		return frame;
	}
}