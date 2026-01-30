package com.fba.elements;

import java.awt.Graphics2D;

import com.fba.contracts.Pintable;

public abstract class Element extends Component implements Pintable {

	public abstract void draw(Graphics2D g);
	
	public boolean visible = true;
	
	public void paint(Graphics2D g) {
		Graphics2D gc = (Graphics2D) g.create();
		
		gc.translate(x, y);
		
		this.draw(gc);
		
		gc.dispose();
	}

}