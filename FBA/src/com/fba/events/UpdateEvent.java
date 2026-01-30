package com.fba.events;

public class UpdateEvent {
	
	public static final int NORMAL = 1;
	
	public static final int ASYNC = 2;
	
	private final int id;
	
	private final Runnable event;

	private boolean updating;
	
	public UpdateEvent(int id, Runnable event) {
		this.updating = true;
		this.event = event;		
		this.id = id;
	}
	
	public void dipache() {
		updating = false;
		new Thread( () -> {
			try { exe(); }

			catch (Exception e) { throw new Error("FBA 'dispache EventUpdate' Error:" + e); }

			finally { updating = true; }
		} ).start();
	}
	
	public void exe() {

		try { event.run(); }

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