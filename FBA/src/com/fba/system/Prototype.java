package com.fba.system;

import java.awt.Canvas;
import java.awt.Frame;
import java.awt.image.BufferStrategy;

import com.fba.contracts.Focus;
import com.fba.contracts.Keyboard;
import com.fba.contracts.Mouse;
import com.fba.contracts.Window;

abstract class Prototype implements Window, Keyboard, Focus, Mouse {

	public abstract void inicialize(Context ctx);

	public final UpdateListener update;

	public final Viewport viewport;

	private final Thread thread;

	private final Canvas canvas;

	private final Frame frame;

	private BufferStrategy strategy;

	private boolean running;

	public Prototype() {
		this.thread = new Thread(this::run);
		this.update = new UpdateListener();
		this.viewport = new Viewport();		
		this.canvas = new Canvas();
		this.frame = new Frame();
	}

	private void run() {
		canvas.createBufferStrategy(2);

		try {

			do {

				update.execute();

				viewport.render( getStrategy(), canvas.getWidth(), canvas.getHeight() );

				Thread.sleep(16);

			} while ( isRunning() );

			frame.dispose();

		} catch (Exception e) { throw new Error("FBA - 'main loop' Error: ", e); }

		System.exit(0);
	}	

	BufferStrategy getStrategy() {
		return strategy == null ? strategy = canvas.getBufferStrategy() : strategy;
	}

	boolean isRunning() {
		return running;
	}

	void setRunning(boolean running) {
		this.running = running;
	}
	Frame getFrame() {
		return frame;
	}

	Viewport getViewport() {
		return viewport;
	}

	Canvas getCanvas() {
		return canvas;
	}

	Thread getThread() {
		return thread;
	}

}