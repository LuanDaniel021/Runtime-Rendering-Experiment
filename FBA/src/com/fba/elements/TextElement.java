package com.fba.elements;

import java.awt.Color;
import java.awt.Graphics2D;

public class TextElement extends Element {

	private String text;

	@Override
	public void draw(Graphics2D g) {
		g.setColor(Color.BLACK);
		g.drawString(text, x, y + 20);
	}
}
