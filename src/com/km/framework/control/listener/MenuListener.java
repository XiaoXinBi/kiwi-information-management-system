package com.km.framework.control.listener;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

import com.km.framework.model.dao.MisFunctionDAO;
import com.km.framework.model.dao.impl.MisFunctionDAOImpl;
import com.km.framework.model.entity.MisFunction;
import com.km.framework.model.entity.MisUser;
import com.km.framework.view.MainFrame;

import sun.net.www.content.image.jpeg;

public class MenuListener implements ActionListener {
	private MainFrame mainFrame = null;
	private MisUser misUser = null;
	
	private JPanel getFunctionPanel(String menuId) {
		JPanel panelTemp = new JPanel(new GridLayout(6, 1));
		
		MisFunctionDAO misFunctionDAO = new MisFunctionDAOImpl();
		List<MisFunction> list = misFunctionDAO.findByMenuIdAndRoleId(menuId, this.misUser.getRoleId());
		for (MisFunction misFunction : list) {
			JButton tempButton = new JButton();
			tempButton.setActionCommand(misFunction.getFunctionId());
			tempButton.setText(misFunction.getFunctionName());
			tempButton.setToolTipText(misFunction.getFunctionMemo());
			
			tempButton.addActionListener(new MisFunctionListener(this.mainFrame));
			
			panelTemp.add(tempButton);
		}
		
		return panelTemp;
	}
	
	public MenuListener() {
		// TODO Auto-generated constructor stub
	}
	public MenuListener(MainFrame mainFrame, MisUser misUser) {
		this.mainFrame = mainFrame;
		this.misUser = misUser;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		JPanel panelBody = (JPanel)this.mainFrame.getContentPane();
		JPanel panelWel = (JPanel)panelBody.getComponent(1);
		panelWel.setLayout(new BorderLayout());
		
		panelWel.removeAll();
		panelWel.repaint();
		
		JPanel panelLeft = new JPanel(new BorderLayout());
		JPanel panelFunction = this.getFunctionPanel(e.getActionCommand());
		panelLeft.add(panelFunction, BorderLayout.NORTH);
		panelWel.add(panelLeft, BorderLayout.WEST);
		
		JPanel panelWork = new JPanel();
		panelWork.setBorder(BorderFactory.createMatteBorder(1, 2, 1, 1, new Color(124, 140, 155)));
		panelWel.add(panelWork, BorderLayout.CENTER);
		
		this.mainFrame.setVisible(true);
	}

}
