package com.fba.events;

import com.fba.contracts.UpdateRunnable;

public class UpdateEvent {
	
	public static final int INTERNAL = 1;
	
	public static final int ASYNC = 2;
	
	public static final int ONCE = 3;
	
	private final int id;
	
	private final UpdateRunnable event;

	private boolean updating;
	
	public UpdateEvent(int id, UpdateRunnable event) {
		this.updating = true;
		this.event = event;
		this.id = id;
	}

	public void dipache() { new Thread(this::exe).start(); }
	
	public void exe() {
		updating = false;
		
		try { event.execute(); }

		catch (Exception e) { throw new Error("FBA 'execute EventUpdate' Error:" + e); }

		finally { updating = true; }
	
	}
	
	public int getId() {
		return id;
	}

	public boolean isUpdating() {
		return updating;
	}

}