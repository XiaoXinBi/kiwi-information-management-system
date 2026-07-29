package com.km.framework.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.km.framework.model.dao.MisUserDAO;
import com.km.framework.model.dao.impl.MisUserDAOImpl;
import com.km.framework.model.entity.MisUser;



public class LoginFrame extends JFrame implements ActionListener {
	private MisUser misUser = null;
	
	private JPanel panelBody = null;
	private JPanel panelInput = null;
	private JLabel labelTitle = null;
	private JLabel labelName = null;
	private JTextField fieldName = null;
	private JLabel labelPassword = null;
	private JPasswordField fieldPassword = null;
	private JButton buttonLogin = null;
	private JButton buttonCancle = null;
	
	private boolean checkUser(String id, String password) {
		MisUserDAO misUserDAO = new MisUserDAOImpl();
		MisUser misUser = misUserDAO.findMisUser(id, password);
		if(misUser != null) {
			this.misUser = misUser;
			return true;
		}
		return false;
	}
	
	private void init() {
		Container content = this.getContentPane();
		content.setLayout(new BorderLayout());
		this.panelBody = new WelcomePanel(new BorderLayout());
		this.panelBody.setBorder(BorderFactory.createMatteBorder(2, 0, 1, 0, new Color(124, 140, 155)));
		this.panelBody.setBorder(BorderFactory.createEmptyBorder(80, 0, 0, 0));
		content.add(this.panelBody, BorderLayout.CENTER);

		this.panelInput = new JPanel(new GridBagLayout());
		this.panelInput.setPreferredSize(new Dimension(300, 150));
		this.panelInput.setBackground(new Color(255, 255, 255, 200));

		JPanel centerPanel = new JPanel(); 
		centerPanel.setOpaque(false);
		centerPanel.add(this.panelInput);
		this.panelBody.add(centerPanel, BorderLayout.CENTER);

		GridBagConstraints constraints = new GridBagConstraints();
		
		this.labelTitle = new JLabel("用  户  登  录");
		this.labelTitle.setFont(new Font("行楷", Font.BOLD, 22));
		this.labelTitle.setForeground(Color.DARK_GRAY);
		constraints.gridx = 1;
		constraints.gridy = 0;
		this.panelInput.add(this.labelTitle, constraints);
		
		constraints.anchor = GridBagConstraints.EAST;
		
		this.labelName = new JLabel("用  户  名：");
		constraints.gridx = 0;
		constraints.gridy = 1;
		this.panelInput.add(this.labelName, constraints);
		this.fieldName = new JTextField(16);
		constraints.gridx = 1;
		constraints.gridy = 1;
		this.panelInput.add(this.fieldName, constraints);
		
		this.labelPassword = new JLabel("密         码：");
		constraints.gridx = 0;
		constraints.gridy = 2;
		this.panelInput.add(this.labelPassword, constraints);
		this.fieldPassword = new JPasswordField(16);
		constraints.gridx = 1;
		constraints.gridy = 2;
		this.panelInput.add(this.fieldPassword, constraints);
		
		JPanel panelButton = new JPanel();
		panelButton.setOpaque(false);
		this.buttonLogin = new JButton("登录");
		this.buttonLogin.addActionListener(this);
		this.buttonCancle = new JButton("重置");
		this.buttonCancle.addActionListener(this);
		panelButton.add(this.buttonLogin);
		panelButton.add(this.buttonCancle);
		constraints.gridx = 1;
		constraints.gridy = 3;
		this.panelInput.add(panelButton, constraints);
		
		this.setTitle("猕猴桃全产业链管理系统登录界面");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	public LoginFrame() {
		this.init();
	}
	
	public static void main(String[] args) {
		LoginFrame loginFrame = new LoginFrame();
		loginFrame.setBounds(900, 600, 600, 400);
		loginFrame.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == this.buttonLogin) {
			String id = this.fieldName.getText();
			String password = new String(this.fieldPassword.getPassword());
			if(id == null || id.length() <= 0 || password == null || password.length() <= 0) {
				JOptionPane.showMessageDialog(this, "用户名或密码不能为空！");
				return;
			}
			
			if(this.checkUser(id, password)) {
				MainFrame mainFrame = new MainFrame(this.misUser);
				JOptionPane.showMessageDialog(this, "登陆成功！");
				this.dispose();
				mainFrame.setBounds(600, 300, 1500, 1125);
				mainFrame.setVisible(true);
			} else {
				JOptionPane.showMessageDialog(this, "登陆失败！");
				return;
			}
		} else if(e.getSource() == this.buttonCancle) {
			this.fieldName.setText("");
			this.fieldPassword.setText("");
		}
	}
}