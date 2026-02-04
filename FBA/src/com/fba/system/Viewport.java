package com.fba.system;

import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

import com.fba.elements.Element;

public class Viewport {
	
	private final Map<String, Element> registry;
	
	private final List<Element> elements;
	
	private Set<Element> visibles;
	
	public Viewport() {
		this.registry = new HashMap<String, Element>();
		this.elements = new ArrayList<Element>();
		this.visibles = new HashSet<Element>();
	}
	
	void render(BufferStrategy bs, int width, int height) {
		Graphics2D g = (Graphics2D) bs.getDrawGraphics();

		g.clearRect(0, 0, width, height);

		for (Element el : new ArrayList<>( elements )) {
			if (!visibles.contains(el)) continue;

			if (el.visible) {

				Graphics2D gc = (Graphics2D) g.create();
				
				el.paint(gc);
				
				gc.dispose();

			} else { visibles.remove( el ); }
		}

		g.dispose();

		bs.show();
	}
	
	public Element registry(String key, Element el) {
		if (registry.containsKey(key)) return null;
		
		registry.put(key, el);
		
		elements.add(el);
		
		return show(key);
	}
	
	public Element delete(String key) {
		if (!registry.containsKey(key)) return null;
		
		Element el = registry.remove(key);
		
		elements.remove(el);

		return hidden(el);
	}
	
	public Element show(String key) { return show(registry.get(key)); }
	
	public Element show(Element el) {
		if (visibles.contains(el)) return null; 

		visibles.add(el);
		
		el.visible = true;

		return el;
	}

	public Element hidden(String key) {return hidden(registry.get(key)); }
	
	public Element hidden(Element el) {
		if (!visibles.contains(el)) return null; 

		visibles.remove(el);

		el.visible = false;

		return el;
	}
	
	public void forEachVisible( Consumer<Element> ev ) {
		elements.forEach(ev::accept);
	}

	public Element getElement(String key) { return registry.get(key); }

	Map<String, Element> getElements() {
		return registry;
	}

	Set<Element> getVisibles() {
		return visibles;
	}

}