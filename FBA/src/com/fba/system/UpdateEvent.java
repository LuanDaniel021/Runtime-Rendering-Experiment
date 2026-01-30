package com.fba.system;

import com.fba.contracts.Update;

public abstract class UpdateEvent implements Update {
	
	private final int id;
	
	private final Update event;

	private boolean updating;
	
	public UpdateEvent(int id, Update event) {
		this.event = event;
		this.id = id;
	}
	
	public void dipache() {
		if (updating) return;
		
		updating = false;
		
		try {

			event.execute();

		} finally { updating = true; }
	}
	
	public int getId() {
		return id;
	}

	public boolean isUpdating() {
		return updating;
	}
}
