package com.fba.system;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UpdateManager {
	
	private final Map<Integer, UpdateEvent> registry;
	
	private final List<Integer> events;

	public UpdateManager() {
		this.registry = new HashMap<Integer, UpdateEvent>();;
		this.events = new ArrayList<Integer>();
	}

	public boolean registry(Integer key, UpdateEvent event) {
		if (registry.containsKey(key)) return false; 
		
		registry.put(key, event);
		
		events.add(key);
		
		return true;
	}

	public boolean delete(Integer key) { 
		if (!registry.containsKey(key)) return false; 
		
		registry.remove(key);
		
		events.remove(key);
		
		return true;
	}

	public UpdateEvent get(Integer key) { return registry.get(key); }

	void execute() {
			
		events.forEach(( key ) -> {
			
			UpdateEvent e = registry.get(key);
			
			if (e.isUpdating()) {

				e.dipache();

			}

		});

	}

}