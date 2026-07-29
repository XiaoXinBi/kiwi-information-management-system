package com.km.framework.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToolBar;

import com.km.framework.control.listener.MenuListener;
import com.km.framework.model.dao.MyMenuDAO;
import com.km.framework.model.dao.impl.MyMenuDAOImpl;
import com.km.framework.model.entity.MisUser;
import com.km.framework.model.entity.MyMenu;

public class MainFrame extends JFrame implements ActionListener {
	private MisUser misUser = null;
	
	private JMenuBar menuBar = null;
	private JMenu menuHelp = null;
	private JMenuItem itemAbout = null;
	private JMenuItem itemContent = null;
	
	private JPanel panelBody = null;
	
	private JToolBar toolBar = null;
	private JLabel labelWel = null;
	private JLabel labelName = null;
	private JButton buttonExit = null;
	private JButton buttonRenew = null;
	
	private JPanel panelWel = null;
	
	private JLabel labelState = null;
	
	private void createMenu() {
		MyMenuDAO myMenuDAO = new MyMenuDAOImpl();
		
		String sql1 = "select * from menu where id_menu like '__'";
		List<MyMenu> list1 = myMenuDAO.findBySql(sql1);
		for (MyMenu myMenu1 : list1) {
			JMenu menutemp = new JMenu();
			menutemp.setActionCommand(myMenu1.getMenuId());
			menutemp.setText(myMenu1.getMenuName());
			menutemp.setToolTipText(myMenu1.getMenuMemo());
			
			String sql2 = "select * from menu where id_menu like '" + myMenu1.getMenuId() + "__'";
			List<MyMenu> list2 = myMenuDAO.findBySql(sql2);
			for (MyMenu myMenu2 : list2) {
				JMenuItem itemtemp = new JMenuItem();
				itemtemp.setActionCommand(myMenu2.getMenuId());
				itemtemp.setText(myMenu2.getMenuName());
				itemtemp.setToolTipText(myMenu2.getMenuMemo());
				
				itemtemp.addActionListener(new MenuListener(this, this.misUser));
				
				menutemp.add(itemtemp);
			}
			
			this.menuBar.add(menutemp);
		}
		this.addKuaiJieJian();
	}
	
	private void addKuaiJieJian() {
	    for (int i = 0; i < menuBar.getMenuCount(); i++) {
	        JMenu topMenu = menuBar.getMenu(i);
	        if (topMenu == null) continue;

	        String name = topMenu.getText().trim();

	        if ("种植管理".equals(name)) {
	            topMenu.setText("种植管理(Z)");
	            topMenu.setMnemonic('Z');
	        } else if ("物流运输".equals(name)) {
	            topMenu.setText("物流运输(W)");
	            topMenu.setMnemonic('W');
	        } else if ("加工销售".equals(name)) {
	            topMenu.setText("加工销售(J)");
	            topMenu.setMnemonic('J');
	        } else if ("财务".equals(name)) {
	            topMenu.setText("财务(C)");
	            topMenu.setMnemonic('C');
	        } 

	        for (int j = 0; j < topMenu.getItemCount(); j++) {
	            JMenuItem item = topMenu.getItem(j);
	            if (item == null) continue;

	            String itemName = item.getText().trim();

	            if ("果园信息".equals(itemName)) {
	                item.setText("果园信息(G)");
	                item.setMnemonic('G');
	            } else if ("种植计划".equals(itemName)) {
	                item.setText("种植计划(J)");
	                item.setMnemonic('J');
	            } else if ("农事操作记录".equals(itemName)) {
	                item.setText("农事操作记录(N)");
	                item.setMnemonic('N');
	            } else if ("猕猴桃基本信息".equals(itemName)) {
	                item.setText("猕猴桃基本信息(M)");
	                item.setMnemonic('M');
	            }

	            else if ("运输车辆".equals(itemName)) {
	                item.setText("运输车辆(C)");
	                item.setMnemonic('C');
	            } else if ("运输订单".equals(itemName)) {
	                item.setText("运输订单(D)");
	                item.setMnemonic('D');
	            }

	            else if ("加工批次".equals(itemName)) {
	                item.setText("加工批次(P)");
	                item.setMnemonic('P');
	            } else if ("产品库存".equals(itemName)) {
	                item.setText("产品库存(K)");
	                item.setMnemonic('K');
	            } else if ("销售渠道".equals(itemName)) {
	                item.setText("销售渠道(X)");
	                item.setMnemonic('X');
	            } else if ("订单信息".equals(itemName)) {
	                item.setText("订单信息(D)");
	                item.setMnemonic('D');
	            }

	            else if ("成本核算".equals(itemName)) {
	                item.setText("成本核算(C)");
	                item.setMnemonic('C');
	            } else if ("收益结算".equals(itemName)) {
	                item.setText("收益结算(Y)");
	                item.setMnemonic('Y');
	            }
	        }
	    }
	}
	
	private void init() {
		this.menuBar = new JMenuBar();
		this.menuHelp = new JMenu("帮助(B)");
		menuHelp.setMnemonic('B');
		this.itemAbout = new JMenuItem("关于(A)");
		itemAbout.setMnemonic('A');
		this.itemAbout.addActionListener(this);
		this.itemContent = new JMenuItem("内容(N)");
		itemContent.setMnemonic('N');
		this.itemContent.addActionListener(this);
		this.menuHelp.add(this.itemAbout);
		this.menuHelp.add(this.itemContent);
		this.createMenu();
		this.menuBar.add(this.menuHelp);
		this.setJMenuBar(this.menuBar);
		
		this.panelBody = (JPanel)this.getContentPane();
		this.panelBody.setLayout(new BorderLayout());
		
		this.toolBar = new JToolBar();
		this.toolBar.setLayout(new FlowLayout(FlowLayout.CENTER));
		this.toolBar.setFloatable(false);
		this.labelWel = new JLabel("欢迎登录：");
		this.labelName = new JLabel(this.misUser.getUserName());
		this.buttonExit = new JButton("退出");
		this.buttonExit.addActionListener(this);
		this.buttonRenew = new JButton("重新登录");
		this.buttonRenew.addActionListener(this);
		this.toolBar.add(this.labelWel);
		this.toolBar.add(this.labelName);
		this.toolBar.add(this.buttonExit);
		this.toolBar.add(this.buttonRenew);
		this.panelBody.add(this.toolBar, BorderLayout.NORTH);
		
		this.panelWel = new WelcomePanel();
		this.panelWel.setBorder(BorderFactory.createMatteBorder(2, 0, 1, 0, new Color(124, 140, 155)));
		this.panelBody.add(this.panelWel, BorderLayout.CENTER);
		
		this.labelState = new JLabel("猕猴桃全产业链管理系统V1.0", JLabel.CENTER);
		this.panelBody.add(this.labelState, BorderLayout.SOUTH);
		
		this.setTitle("猕猴桃全产业链管理系统主界面");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	public MainFrame() {
		this.init();
	}
	public MainFrame(MisUser misUser) {
		this.misUser = misUser;
		this.init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == this.itemAbout) {
			JOptionPane.showMessageDialog(this, "本帮助模块是猕猴桃全产业链MIS管理系统的配套服务入口，依托系统全流程数字化管理特性，为种植、仓储、销售等各类角色提供便捷的操作指引与问题解决方案，助力打通产业链信息壁垒。");
			return;
		} else if(e.getSource() == this.itemContent) {
			JOptionPane.showMessageDialog(this, "帮助模块涵盖系统概述、基础操作、各功能模块使用步骤、常见故障排查及注意事项，内容简洁实用、重点突出，适配各类用户快速查阅，高效解决系统使用中的各类问题，保障系统顺畅运行。");
			return;
		} else if(e.getSource() == this.buttonExit) {
			this.dispose();
		} else if(e.getSource() == this.buttonRenew) {
			this.dispose();
			LoginFrame loginFrame = new LoginFrame();
			loginFrame.setBounds(900, 600, 600, 400);
			loginFrame.setVisible(true);
		}
		
	}
}
