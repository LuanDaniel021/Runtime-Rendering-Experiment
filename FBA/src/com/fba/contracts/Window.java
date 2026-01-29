package com.fba.contracts;

import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowListener;
import java.awt.event.WindowStateListener;

import javax.swing.WindowConstants;

public interface Window extends WindowConstants, WindowListener, WindowFocusListener, WindowStateListener {

	//////////////////
	// WindowListener --------------------------------------------------
	//////////////////
	
	
	@Override
	public default void windowOpened(WindowEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public default void windowClosing(WindowEvent e) {
		// TODO Auto-generated method stub
		System.exit(0);
	}

	@Override
	public default void windowClosed(WindowEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public default void windowIconified(WindowEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public default void windowDeiconified(WindowEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public default void windowActivated(WindowEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public default void windowDeactivated(WindowEvent e) {
		// TODO Auto-generated method stub
	}
	
	
	//----------------------------------------------

	
	///////////////////////
	// WindowFocusListener --------------------------------------------------
	///////////////////////
	
	
	@Override
	public default void windowGainedFocus(WindowEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public default void windowLostFocus(WindowEvent e) {
		// TODO Auto-generated method stub
	}
	
	
	//----------------------------------------------

	
	///////////////////////
	// WindowStateListener --------------------------------------------------
	///////////////////////
	
	
	@Override
	public default void windowStateChanged(WindowEvent e) {
		// TODO Auto-generated method stub
	}

	
	//----------------------------------------------	
}