package com.fba;

import java.awt.Color;
import java.awt.Graphics2D;

import com.fba.elements.Element;
import com.fba.events.UpdateEvent;
import com.fba.system.Application;
import com.fba.system.Context;

public class FBA extends Application {

	public static void main(String[] args) { launch(FBA.class); }

	@Override
	public void inicialize(Context ctx) {
		ExemploA ex_1 = new ExemploA();
		
		ExemploB ex_2 = new ExemploB();
		
		ex_1.color = Color.BLUE;
		
		ex_2.color = Color.YELLOW;
		
		viewport.registry("exemplo-1", ex_1);
		
		viewport.registry("exemplo-2", ex_2);
		
		
		update.registry("ex_1", new UpdateEvent(UpdateEvent.SYNC, ex_1::update));
		
		
		update.registry("ex_2", new UpdateEvent(UpdateEvent.ASYNC, ex_2::update));
		
	}
	
}

class ExemploA extends Element {

	public Color color; 
	
	public ExemploA() { super(150,150,50,50); }
	
	@Override
	public void draw(Graphics2D g) {
		g.setColor(color);
		
		g.fillRect(0,0, width, height);
		
	}
	
	public void update() {
		
		color = color == Color.RED ? Color.BLUE : Color.RED; 

	}
	
}

class ExemploB extends Element {

	public Color color; 
	
	public ExemploB() { super(250,250,50,50); }
	
	@Override
	public void draw(Graphics2D g) {
		g.setColor(color);
		
		g.fillRect(0,0, width, height);
		
	}
	
	public void update() throws InterruptedException {
		while ( true ) {
			color = color == Color.YELLOW ? Color.GREEN : Color.YELLOW;
			Thread.sleep(1000);
		} 
	}
	
}
