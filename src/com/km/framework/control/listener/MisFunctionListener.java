package com.km.framework.control.listener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JPanel;

import com.km.framework.control.action.Action;
import com.km.framework.model.dao.impl.MisFunctionDAOImpl;
import com.km.framework.view.MainFrame;

public class MisFunctionListener implements ActionListener {
	private MainFrame mainFrame = null;
	
	public MisFunctionListener() {
		// TODO Auto-generated constructor stub
	}
	public MisFunctionListener(MainFrame mainFrame) {
		this.mainFrame = mainFrame;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		JPanel panelBody = (JPanel)this.mainFrame.getContentPane();
		JPanel panelWel = (JPanel)panelBody.getComponent(1);
		JPanel panelWork = (JPanel)panelWel.getComponent(1);
		
		panelWork.removeAll();
		panelWork.repaint();

		Action action = null;
		String functionId = e.getActionCommand();
		String className = new MisFunctionDAOImpl().findByMisFunctionId(functionId).getFunctionClass();
		
		try {
			Class functionclass = Class.forName(className);
			action = (Action)functionclass.newInstance();
			
			action.execute(panelWork);
		} catch (ClassNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (InstantiationException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IllegalAccessException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		this.mainFrame.setVisible(true);
	}

}