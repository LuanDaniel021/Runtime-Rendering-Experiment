package com.fba.elements;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public abstract class BufferElement extends Element {

	private BufferedImage image;
	
	private boolean dirty;

	@Override
	public void paint(Graphics2D g) {
		if (isDirty()) { setDirty(false);
			Graphics2D gc = image.createGraphics();
			
			this.draw(gc);
			
			gc.dispose();
		}
		g.drawImage(image, x, y, null);
	}
	
	public boolean isDirty() {
		return dirty;
	}
	
	public void setDirty(boolean dirty) {
		this.dirty = dirty;
	}
	
	public void invalidate() { this.dirty = true; }
	
}