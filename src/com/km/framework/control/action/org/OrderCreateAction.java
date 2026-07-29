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
import com.km.framework.model.dao.impl.CustomerOrderDAOImpl;
import com.km.framework.model.entity.CustomerOrder;

public class OrderCreateAction implements Action, ActionListener {
	private JPanel panelBody;
	private JPanel panelMain;
	private JTextField tfOrderId, tfKiwifruitId, tfDemand, tfDeliveryTime, tfQuantity, tfStatus, tfInfoId;
	private JLabel labelOrderId, labelKiwifruitId, labelDemand, labelDeliveryTime, labelQuantity, labelStatus, labelInfoId;
	private JButton btnAdd, btnReset;

	private final Font LABEL_FONT = new Font("微软雅黑", Font.BOLD, 14);
	private final Font TEXT_FONT = new Font("微软雅黑", Font.BOLD, 14);

	private void init() {
		panelBody.setLayout(new BorderLayout());
		panelMain = new JPanel(new GridBagLayout());
		panelMain.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 30, 20, 30));
		panelBody.add(panelMain, BorderLayout.CENTER);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.anchor = GridBagConstraints.EAST;
		gbc.insets = new Insets(10, 10, 10, 10);

		labelOrderId = new JLabel("订单编号：");
		labelOrderId.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 0; panelMain.add(labelOrderId, gbc);
		tfOrderId = new JTextField(45);
		tfOrderId.setFont(TEXT_FONT);
		tfOrderId.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfOrderId, gbc);

		labelKiwifruitId = new JLabel("猕猴桃编号：");
		labelKiwifruitId.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 1; panelMain.add(labelKiwifruitId, gbc);
		tfKiwifruitId = new JTextField(45);
		tfKiwifruitId.setFont(TEXT_FONT);
		tfKiwifruitId.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfKiwifruitId, gbc);

		labelDemand = new JLabel("订单需求：");
		labelDemand.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 2; panelMain.add(labelDemand, gbc);
		tfDemand = new JTextField(45);
		tfDemand.setFont(TEXT_FONT);
		tfDemand.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfDemand, gbc);

		labelDeliveryTime = new JLabel("交付时间：");
		labelDeliveryTime.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 3; panelMain.add(labelDeliveryTime, gbc);
		tfDeliveryTime = new JTextField(45);
		tfDeliveryTime.setFont(TEXT_FONT);
		tfDeliveryTime.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfDeliveryTime, gbc);

		labelQuantity = new JLabel("订单数量：");
		labelQuantity.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 4; panelMain.add(labelQuantity, gbc);
		tfQuantity = new JTextField(45);
		tfQuantity.setFont(TEXT_FONT);
		tfQuantity.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfQuantity, gbc);

		labelStatus = new JLabel("订单状态：");
		labelStatus.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 5; panelMain.add(labelStatus, gbc);
		tfStatus = new JTextField(45);
		tfStatus.setFont(TEXT_FONT);
		tfStatus.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfStatus, gbc);

		labelInfoId = new JLabel("信息编号：");
		labelInfoId.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 6; panelMain.add(labelInfoId, gbc);
		tfInfoId = new JTextField(45);
		tfInfoId.setFont(TEXT_FONT);
		tfInfoId.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfInfoId, gbc);

		JPanel btnPanel = new JPanel();
		btnPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 0, 20, 0));

		btnAdd = new JButton("新    增");
		btnAdd.setFont(new Font("微软雅黑", Font.PLAIN, 14));
		btnAdd.setPreferredSize(new Dimension(110, 40));
		btnAdd.addActionListener(this);

		btnReset = new JButton("重    置");
		btnReset.setFont(new Font("微软雅黑", Font.PLAIN, 14));
		btnReset.setPreferredSize(new Dimension(110, 40));
		btnReset.addActionListener(this);

		btnPanel.add(btnAdd);
		btnPanel.add(btnReset);
		panelBody.add(btnPanel, BorderLayout.SOUTH);
	}

	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnAdd) {
			String id = tfOrderId.getText().trim();
			String kiwi = tfKiwifruitId.getText().trim();
			String demand = tfDemand.getText().trim();
			String time = tfDeliveryTime.getText().trim();
			String qty = tfQuantity.getText().trim();
			String status = tfStatus.getText().trim();
			String info = tfInfoId.getText().trim();

			if (id.isEmpty() || kiwi.isEmpty() || demand.isEmpty() || time.isEmpty()
					|| qty.isEmpty() || status.isEmpty() || info.isEmpty()) {
				JOptionPane.showMessageDialog(panelBody, "所有字段不能为空！");
				return;
			}

			CustomerOrder order = new CustomerOrder(id, kiwi, demand, time, qty, status, info);
			if (new CustomerOrderDAOImpl().addCustomerOrder(order)) {
				JOptionPane.showMessageDialog(panelBody, "订单新增成功！");
				resetFields();
			} else {
				JOptionPane.showMessageDialog(panelBody, "新增失败！");
			}
		} else if (e.getSource() == btnReset) {
			resetFields();
		}
	}

	private void resetFields() {
		tfOrderId.setText("");
		tfKiwifruitId.setText("");
		tfDemand.setText("");
		tfDeliveryTime.setText("");
		tfQuantity.setText("");
		tfStatus.setText("");
		tfInfoId.setText("");
	}
}