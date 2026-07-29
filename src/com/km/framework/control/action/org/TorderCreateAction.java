package com.km.framework.control.action.org;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.km.framework.control.action.Action;
import com.km.framework.model.dao.impl.TorderDAOImpl;
import com.km.framework.model.entity.TransportOrder;

public class TorderCreateAction implements Action, ActionListener {
	private JPanel panelBody = null;
	
	private JPanel panelMain = null;
	private JLabel labelOrderId = null;
	private JTextField tfOrderId = null;
	private JLabel labelOrderStartLocation = null;
	private JTextField tfOrderStartLocation = null;
	private JLabel labelOrderDestination = null;
	private JTextField tfOrderDestination = null;
	private JLabel labelOrderTransportTime = null;
	private JTextField tfOrderTransportTime = null;
	
	private JButton buttonInsert = null;
	private JButton buttonReset = null;

	private final Font LABEL_FONT = new Font("微软雅黑", Font.BOLD, 14);
	private final Font TEXT_FONT = new Font("微软雅黑", Font.BOLD, 14);
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelMain = new JPanel(new GridBagLayout());
		this.panelMain.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 30, 20, 30));
		this.panelBody.add(this.panelMain, BorderLayout.CENTER);
		
		GridBagConstraints constraints = new GridBagConstraints();
		constraints.anchor = GridBagConstraints.EAST;
		constraints.insets = new Insets(10, 10, 10, 10);
		
		this.labelOrderId = new JLabel("订 单 编 号 ：");
		this.labelOrderId.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 0;
		this.panelMain.add(this.labelOrderId, constraints);

		this.tfOrderId = new JTextField(45);
		this.tfOrderId.setFont(TEXT_FONT);
		this.tfOrderId.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 0;
		this.panelMain.add(this.tfOrderId, constraints);
		
		this.labelOrderStartLocation = new JLabel("起 始 地 ：");
		this.labelOrderStartLocation.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 1;
		this.panelMain.add(this.labelOrderStartLocation, constraints);

		this.tfOrderStartLocation = new JTextField(45);
		this.tfOrderStartLocation.setFont(TEXT_FONT);
		this.tfOrderStartLocation.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 1;
		this.panelMain.add(this.tfOrderStartLocation, constraints);
		
		this.labelOrderDestination = new JLabel("目 的 地 ：");
		this.labelOrderDestination.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 2;
		this.panelMain.add(this.labelOrderDestination, constraints);

		this.tfOrderDestination = new JTextField(45);
		this.tfOrderDestination.setFont(TEXT_FONT);
		this.tfOrderDestination.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 2;
		this.panelMain.add(this.tfOrderDestination, constraints);
		
		this.labelOrderTransportTime = new JLabel("运 输 开 始 时 间 ：");
		this.labelOrderTransportTime.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 3;
		this.panelMain.add(this.labelOrderTransportTime, constraints);

		this.tfOrderTransportTime = new JTextField(45);
		this.tfOrderTransportTime.setFont(TEXT_FONT);
		this.tfOrderTransportTime.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 3;
		this.panelMain.add(this.tfOrderTransportTime, constraints);		
		
		JPanel panelButton1 = new JPanel();
		panelButton1.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 0, 20, 0));

		this.buttonInsert = new JButton("新    增");
		this.buttonInsert.setFont(new Font("微软雅黑", Font.PLAIN, 14));
		this.buttonInsert.setPreferredSize(new Dimension(110, 40));
		this.buttonInsert.addActionListener(this);

		this.buttonReset = new JButton("重    置");
		this.buttonReset.setFont(new Font("微软雅黑", Font.PLAIN, 14));
		this.buttonReset.setPreferredSize(new Dimension(110, 40));
		this.buttonReset.addActionListener(this);

		panelButton1.add(this.buttonInsert);
		panelButton1.add(this.buttonReset);
		this.panelBody.add(panelButton1, BorderLayout.SOUTH);
	}
	
	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		this.init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == this.buttonInsert) {
			String orderId = this.tfOrderId.getText();
			String orderStartLocation = this.tfOrderStartLocation.getText();
			String orderDestination = this.tfOrderDestination.getText();
			String orderTransportTime = this.tfOrderTransportTime.getText();
			TransportOrder transportOrder = new TransportOrder(orderId, orderStartLocation, orderDestination, orderTransportTime);
			
			if(orderId == null || orderId.length() <= 0) {
				JOptionPane.showMessageDialog(this.panelBody, "订单编号不能为空！");
				return;
			}
			
			if(new TorderDAOImpl().addTorder(transportOrder)) {
				JOptionPane.showMessageDialog(this.panelBody, "运输订单新增成功！");
				resetFields();
			}
		} else if(e.getSource() == this.buttonReset) {
			resetFields();
		}
	}

	private void resetFields() {
		this.tfOrderId.setText("");
		this.tfOrderStartLocation.setText("");
		this.tfOrderDestination.setText("");
		this.tfOrderTransportTime.setText("");
	}
}