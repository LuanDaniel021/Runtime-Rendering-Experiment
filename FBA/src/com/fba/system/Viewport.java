package com.fba.system;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.fba.elements.Element;

public class Viewport {
	
	private final Map<String, Element> elements;
	
	private final Set<String> visibles;
	
	public int width, height;
	
	public Viewport() {
		this.elements = new HashMap<String, Element>();
		this.visibles = new HashSet<String>();
	}
	
	public boolean registry(String key, Element element) {
		boolean contanis = this.elements.containsValue(element);
		if (!contanis) {
			this.elements.put(key, element);
			this.show(key);
		}
		return !contanis; 
	}
	
	public void delete(String key) {
		this.elements.remove(key);
	}
	
	public void show(String key) {
		this.elements.get(key).visible = true;
		visibles.add(key);
	}
	
	public void hidden(String key) {
		this.elements.get(key).visible = false;
		visibles.remove(key);
	}
	
	public Element getElement(String key) { return elements.get(key); }
	
	Map<String, Element> getElements() {
		return elements;
	}
	
	Set<String> getVisibles() {
		return visibles;
	}
	
}