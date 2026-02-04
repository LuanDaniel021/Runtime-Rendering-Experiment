package com.fba.system;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public abstract class Application extends Prototype {
	
	public static Application launch(Class<? extends Application> clss) {
		try {
			Prototype prot = clss.getDeclaredConstructor().newInstance();
			
			Context ctx = new Context();
			
			prot.inicialize(ctx);
			
			int w = Math.max(1, ctx.width);
			int h = Math.max(1, ctx.height);
			
			Canvas canvas = prot.getCanvas();
			
			canvas.setPreferredSize(
				new Dimension( w, h )
			);
			
			canvas.addKeyListener(prot);
			
			canvas.addMouseListener(prot);
			canvas.addMouseMotionListener(prot);
			canvas.addMouseWheelListener(prot);
			
			canvas.addFocusListener(prot);
			
			Frame frame = prot.getFrame();

			frame.setTitle(ctx.title);
			
			frame.add(canvas);
			
			frame.pack();
			
			frame.addWindowListener(
				new WindowAdapter() {
					@Override public void windowClosing(WindowEvent e) { stop((Application) prot); }
				}
			);
			frame.addWindowListener(prot);
			frame.addWindowFocusListener(prot);
			frame.addWindowStateListener(prot);

			frame.setResizable(ctx.resizable);
			
			frame.setVisible(true);
			
			canvas.requestFocus();
			
			prot.setRunning(true);
			
			prot.getThread().start();
			
			return (Application) prot;
		} catch (Exception e) { throw new Error("FBA - 'Initialization' Error: " + e); }
	}
	
	public static void stop(Application app) { app.setRunning(false); }
}