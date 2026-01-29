package com.fba.contracts;

import java.awt.Point;
import java.awt.Window;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.peer.MouseInfoPeer;

public interface Mouse extends MouseInfoPeer, MouseListener, MouseMotionListener,  MouseWheelListener {

	@Override
	public default int fillPointWithCoords(Point point) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public default boolean isWindowUnderMouse(Window w) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public default void mouseWheelMoved(MouseWheelEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public default void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public default void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public default void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public default void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public default void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public default void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public default void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

}
