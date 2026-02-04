package com.fba.system;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.fba.events.UpdateEvent;

public class UpdateListener {
	
	private final Map<String, UpdateEvent> registry;
	
	private final List<String> keys;

	public UpdateListener() {
		this.registry = new HashMap<String, UpdateEvent>();;
		this.keys = new ArrayList<String>();
	}

	public boolean registry(String key, UpdateEvent event) {
		if (registry.containsKey(key)) return false; 
		
		registry.put(key, event);
		
		keys.add(key);
		
		return true;
	}

	public boolean delete(String key) { 
		if (!registry.containsKey(key)) return false; 
		
		registry.remove(key);
		
		keys.remove(key);
		
		return true;
	}

	public UpdateEvent get(String key) { return registry.get(key); }

	void execute() {
			
		Set<String> once = new HashSet<String>();
		
		new HashSet<String>(keys).forEach(( key ) -> {

			UpdateEvent e = registry.get(key);

			if (e.isUpdating()) {
				switch (e.getId()) {
					case UpdateEvent.SYNC: { e.exe(); break; }
	
					case UpdateEvent.ASYNC   : { e.dipache(); break; }
	
					case UpdateEvent.ONCE    : { e.dipache(); once.add(key);  break; }
	
					default: break;
				}	
			}
			

		});
		
		keys.removeIf(once::contains);
	}
	
	public void execute(String key) {		
		if (!registry.containsKey(key)) return; 
		
		UpdateEvent e = registry.get(key);
		
		if (e.isUpdating()) {

			switch (e.getId()) {
				case UpdateEvent.SYNC: { e.exe(); break; }
	
				case UpdateEvent.ASYNC   : { e.dipache(); break; }
	
				case UpdateEvent.ONCE    : { e.dipache(); delete(key);  break; }
	
				default: break;
			}
		}
	}
}