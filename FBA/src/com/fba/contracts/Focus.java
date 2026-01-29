package com.fba.contracts;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public interface Focus extends FocusListener {

	@Override
	public default void focusGained(FocusEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public default void focusLost(FocusEvent e) {
		// TODO Auto-generated method stub
	}

}
