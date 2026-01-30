package com.fba.system;

import java.awt.Canvas;
import java.awt.Frame;
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.fba.contracts.Focus;
import com.fba.contracts.Keyboard;
import com.fba.contracts.Mouse;
import com.fba.contracts.Window;
import com.fba.elements.Element;

abstract class Prototype implements Window, Keyboard, Focus, Mouse {

	public abstract void inicialize();

	public final Viewport viewport;
	
	private final Runnable runnable;
	
	private final Thread thread;
	
	private final Canvas canvas;
	
	private final Frame frame;
	
	public Prototype() {
		this.runnable = () -> { run(); };
		this.thread = new Thread( runnable );
		this.viewport = new Viewport();
		this.canvas = new Canvas();
		this.frame = new Frame();
	}
	
	private void run() {
		BufferStrategy strategy = canvas.getBufferStrategy();
		
		Set<String> visibles = viewport.getVisibles();
		
		try {
			while ( thread != null ) {
				
				List<String> remete = new ArrayList<String>();
				
				Graphics2D g = (Graphics2D) strategy.getDrawGraphics();
				
				g.clearRect(0, 0, viewport.width, viewport.height);
				
				visibles.forEach(( key ) -> {
					Element el = viewport.getElement(key);
					if (el.visible) {
						
						el.paint(g);
						
					} else { remete.add(key); }
				});

				g.dispose();
				
				strategy.show();
				
				visibles.removeAll(remete);
				
				Thread.sleep(16);
			}
			
			frame.dispose();
			
		} catch (Exception e) { throw new Error("FBD MainLoop Error: ", e); }
	}
	
	Frame getFrame() {
		return frame;
	}
	
	Runnable getRunnable() {
		return runnable;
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