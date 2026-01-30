package com.fba.system;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fba.events.UpdateEvent;

public class UpdateListener {
	
	private final Map<String, UpdateEvent> registry;
	
	private final List<String> events;

	public UpdateListener() {
		this.registry = new HashMap<String, UpdateEvent>();;
		this.events = new ArrayList<String>();
	}

	public boolean registry(String key, UpdateEvent event) {
		if (registry.containsKey(key)) return false; 
		
		registry.put(key, event);
		
		events.add(key);
		
		return true;
	}

	public boolean delete(String key) { 
		if (!registry.containsKey(key)) return false; 
		
		registry.remove(key);
		
		events.remove(key);
		
		return true;
	}

	public UpdateEvent get(String key) { return registry.get(key); }

	void execute() {
			
		events.forEach(( key ) -> {
			
			UpdateEvent e = registry.get( key );
			
			if (e.isUpdating()) {

				if (e.getId() == UpdateEvent.ASYNC) e.dipache(); 
				
				else { e.dipache(); }

			}

		});

	}

}