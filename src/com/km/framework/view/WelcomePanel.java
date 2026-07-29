package com.km.framework.view;

import java.awt.Graphics;
import java.awt.LayoutManager;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class WelcomePanel extends JPanel {
	private ImageIcon imageIcon = null;
	
	public WelcomePanel() {
		super();
		this.imageIcon = new ImageIcon("./src/images/bj.png");
	}
	public WelcomePanel(LayoutManager layoutManager) {
		super(layoutManager);
		this.imageIcon = new ImageIcon("./src/images/bj.png");
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.drawImage(this.imageIcon.getImage(), 0, 0, this.getWidth(), this.getHeight(), this);
	}
}
