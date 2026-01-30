package com.fba.system;

import java.awt.Canvas;
import java.awt.Frame;
import java.util.HashSet;

import com.fba.contracts.Focus;
import com.fba.contracts.Keyboard;
import com.fba.contracts.Mouse;
import com.fba.contracts.Window;

abstract class Prototype implements Window, Keyboard, Focus, Mouse {

	public abstract void inicialize(Context ctx);

	public final UpdateListener update;
	
	public final Viewport viewport;

	private final Runnable loop;

	private final Thread thread;

	private final Canvas canvas;

	private final Frame frame;

	public Prototype() {
		this.loop = () -> { run(); };
		this.thread = new Thread( loop );
		this.update = new UpdateListener();
		this.viewport = new Viewport();		
		this.canvas = new Canvas();
		this.frame = new Frame();
	}

	private void run() {
		try {
			while ( thread != null ) {

				update.execute();

				viewport.render(
					canvas.getBufferStrategy(),
					new HashSet<String>(viewport.getVisibles())
				);

				Thread.sleep(16);

			}

			frame.dispose();

		} catch (Exception e) { throw new Error("FBD MainLoop Error: ", e); }
	}	

	Frame getFrame() {
		return frame;
	}

	Runnable getLoop() {
		return loop;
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