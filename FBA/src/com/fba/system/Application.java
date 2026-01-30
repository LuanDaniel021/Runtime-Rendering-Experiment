package com.fba.system;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Frame;

public abstract class Application extends Prototype {
	
	public static Application launch(Class<? extends Application> clss) {
		try {
			Prototype prot = clss.getDeclaredConstructor().newInstance();
			
			prot.inicialize();
			
			if (( prot.viewport.width | prot.viewport.height) < 0) throw new Error("negative size!"); 
			
			int w = Math.max(1, prot.viewport.height);
			int h = Math.max(1, prot.viewport.height);
			
			Frame frame = prot.getFrame();

			frame.setTitle("Application");
			
			Canvas canvas = prot.getCanvas();
			
			canvas.setPreferredSize(
				new Dimension( w, h )
			);
			
			frame.add(canvas);
			
			frame.pack();
			
			canvas.createBufferStrategy(2);
			
			canvas.addKeyListener(prot);
			
			canvas.addMouseListener(prot);
			canvas.addMouseMotionListener(prot);
			canvas.addMouseWheelListener(prot);
			
			canvas.addFocusListener(prot);
			
			frame.addWindowListener(prot);
			frame.addWindowFocusListener(prot);
			frame.addWindowStateListener(prot);

			frame.setVisible(true);
			
			canvas.requestFocus();
			
			prot.getThread().start();
			
			return (Application) prot;
		} catch (Exception e) { throw new Error("FBA - Inicialization Error: " + e); }
	}
}