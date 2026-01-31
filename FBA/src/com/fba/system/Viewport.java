package com.fba.system;

import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

import com.fba.elements.Element;

public class Viewport {
	
	private final Map<String, Element> elements;
	
	private Set<String> visibles;
	
	int width, height;
	
	public Viewport() {
		this.elements = new HashMap<String, Element>();
		this.visibles = new HashSet<String>();
	}
	
	void render(BufferStrategy bs, Set<String> visibles) {
		Set<String> remete = new HashSet<String>();

		Graphics2D g = (Graphics2D) bs.getDrawGraphics();

		g.clearRect(0, 0, width, height);

		visibles.forEach(( key ) -> {
			
			Element el = elements.get(key);
			
			if (el.visible) {

				el.paint(g);

			} else { remete.add(key); }
		});

		visibles.removeIf(remete::contains);

		this.visibles = visibles;
		
		g.dispose();

		bs.show();
	}
	
	public boolean registry(String key, Element element) {
		if (elements.containsKey(key)) return false;
		
		elements.put(key, element);
		
		show(key);
		
		return true; 
	}
	
	public boolean delete(String key) {
		if (!elements.containsKey(key)) return false;
		
		Element el = elements.get(key);
		
		elements.remove(key);
		
		elements.remove(key);
		
		visibles.remove(key);
		
		el.visible = false;
		
		return true;
	}
	
	public Element show(String key) {
		if (visibles.contains(key)) return null; 

		Element el = elements.get(key); 

		elements.put(key, el);
		
		visibles.add(key);
		
		el.visible = true;

		return el;
	}

	public Element hidden(String key) {
		if (!visibles.contains(key)) return null; 

		Element el = elements.get(key); 

		el.visible = false;

		visibles.remove(key);

		return el;
	}
	
	public void forEachVisible( Consumer<Element> loop ) {
		visibles.forEach(( key ) -> {
			
			loop.accept( elements.get(key) );
			
		});
	}

	public Element getElement(String key) { return elements.get(key); }

	Map<String, Element> getElements() {
		return elements;
	}

	Set<String> getVisibles() {
		return visibles;
	}

}