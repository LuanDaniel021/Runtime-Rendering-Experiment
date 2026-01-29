package com.fba.launcher;

import java.awt.Frame;

public abstract class Application extends Prototype {

	public static Application launch(Class<? extends Application> css) {
		try {
			Prototype prot = css.getDeclaredConstructor().newInstance();
			
			Frame frame = prot.getFrame(); 
			
			frame.addWindowListener(prot);
			frame.addWindowFocusListener(prot);
			frame.addWindowStateListener(prot);
			
			frame.addKeyListener(prot);

			frame.addMouseListener(prot);
			frame.addMouseMotionListener(prot);
			frame.addMouseWheelListener(prot);
			
			frame.addFocusListener(prot);
			
			prot.inicialize();
			return (Application) prot;
		} catch (Exception e) { throw new Error("FBA - Inicialization Error: " + e); }
	}
}
