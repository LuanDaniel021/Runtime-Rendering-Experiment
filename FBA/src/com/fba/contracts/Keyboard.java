package com.fba.contracts;

import java.awt.Component;
import java.awt.KeyEventDispatcher;
import java.awt.KeyEventPostProcessor;
import java.awt.Window;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.peer.KeyboardFocusManagerPeer;

public interface Keyboard extends KeyboardFocusManagerPeer, KeyEventDispatcher, KeyEventPostProcessor, KeyListener {

	////////////////////////////
	// KeyboardFocusManagerPeer --------------------------------------------------
	//////////////////////////// TODO INICIO

	@Override
	public default void setCurrentFocusedWindow(Window win) {
		// TODO Auto-generated method stub
	}

	@Override
	public default Window getCurrentFocusedWindow() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public default void setCurrentFocusOwner(Component comp) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public default Component getCurrentFocusOwner() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public default void clearGlobalFocusOwner(Window activeWindow) {
		// TODO Auto-generated method stub
	}

	// ----------------------------------------------

	//////////////////////
	// KeyEventDispatcher --------------------------------------------------
	//////////////////////

	@Override
	public default boolean dispatchKeyEvent(KeyEvent e) {
		// TODO Auto-generated method stub
		return false;
	}

	// ----------------------------------------------

	/////////////////////////
	// KeyEventPostProcessor --------------------------------------------------
	/////////////////////////

	@Override
	public default boolean postProcessKeyEvent(KeyEvent e) {
		// TODO Auto-generated method stub
		return false;
	}

	///////////////
	// KeyListener --------------------------------------------------
	///////////////

	@Override
	public default void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public default void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public default void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
	}// TODO
}
