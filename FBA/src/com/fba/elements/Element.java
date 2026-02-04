package com.fba.elements;

import java.awt.Graphics2D;

import com.fba.contracts.Pintable;

public abstract class Element extends Component implements Pintable {

	public abstract void draw(Graphics2D g);

	public boolean visible = true;

	public Element(int x, int y, int w, int h) { super(x,y,w,h); }
	
	public Element() { super(0,0,0,0); }
	
	public void paint(Graphics2D g) {
		
		g.translate(x, y);
		
		this.draw(g);
		
	}

}