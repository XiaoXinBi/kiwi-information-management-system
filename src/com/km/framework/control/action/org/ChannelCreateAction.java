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
import com.km.framework.model.dao.impl.SalesChannelDAOImpl;
import com.km.framework.model.entity.SalesChannel;

public class ChannelCreateAction implements Action, ActionListener {
	private JPanel panelBody = null;

	private JPanel panelMain = null;
	private JLabel labelIdChannel = null;
	private JTextField tfIdChannel = null;
	private JLabel labelPriceStrategy = null;
	private JTextField tfPriceStrategy = null;
	private JLabel labelInfoId = null;
	private JTextField tfInfoId = null;
	private JLabel labelSalesData = null;
	private JTextField tfSalesData = null;
	private JLabel labelRank = null;
	private JTextField tfRank = null;
	private JLabel labelStatus = null;
	private JTextField tfStatus = null;

	private JButton buttonInsert = null;
	private JButton buttonReset = null;

	private final Font LABEL_FONT = new Font("微软雅黑", Font.BOLD, 14);
	private final Font TEXT_FONT = new Font("微软雅黑", Font.BOLD, 14);

	private void init() {
		this.panelBody.setLayout(new BorderLayout());

		this.panelMain = new JPanel(new GridBagLayout());
		this.panelMain.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 30, 20, 30));
		this.panelBody.add(this.panelMain, BorderLayout.CENTER);

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.anchor = GridBagConstraints.EAST;
		gbc.insets = new Insets(10, 10, 10, 10);

		this.labelIdChannel = new JLabel("渠道编号：");
		this.labelIdChannel.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 0;
		this.panelMain.add(labelIdChannel, gbc);

		this.tfIdChannel = new JTextField(45);
		this.tfIdChannel.setFont(TEXT_FONT);
		this.tfIdChannel.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1;
		this.panelMain.add(tfIdChannel, gbc);

		this.labelPriceStrategy = new JLabel("价格策略：");
		this.labelPriceStrategy.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 1;
		this.panelMain.add(labelPriceStrategy, gbc);

		this.tfPriceStrategy = new JTextField(45);
		this.tfPriceStrategy.setFont(TEXT_FONT);
		this.tfPriceStrategy.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1;
		this.panelMain.add(tfPriceStrategy, gbc);

		this.labelInfoId = new JLabel("信息编号：");
		this.labelInfoId.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 2;
		this.panelMain.add(labelInfoId, gbc);

		this.tfInfoId = new JTextField(45);
		this.tfInfoId.setFont(TEXT_FONT);
		this.tfInfoId.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1;
		this.panelMain.add(tfInfoId, gbc);

		this.labelSalesData = new JLabel("销售数据：");
		this.labelSalesData.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 3;
		this.panelMain.add(labelSalesData, gbc);

		this.tfSalesData = new JTextField(45);
		this.tfSalesData.setFont(TEXT_FONT);
		this.tfSalesData.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1;
		this.panelMain.add(tfSalesData, gbc);

		this.labelRank = new JLabel("业绩排名：");
		this.labelRank.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 4;
		this.panelMain.add(labelRank, gbc);

		this.tfRank = new JTextField(45);
		this.tfRank.setFont(TEXT_FONT);
		this.tfRank.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1;
		this.panelMain.add(tfRank, gbc);

		this.labelStatus = new JLabel("渠道状态：");
		this.labelStatus.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 5;
		this.panelMain.add(labelStatus, gbc);

		this.tfStatus = new JTextField(45);
		this.tfStatus.setFont(TEXT_FONT);
		this.tfStatus.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1;
		this.panelMain.add(tfStatus, gbc);

		JPanel panelBtn = new JPanel();
		panelBtn.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 0, 20, 0));

		this.buttonInsert = new JButton("新    增");
		this.buttonInsert.setFont(new Font("微软雅黑", Font.PLAIN, 14));
		this.buttonInsert.setPreferredSize(new Dimension(110, 40));
		this.buttonInsert.addActionListener(this);

		this.buttonReset = new JButton("重    置");
		this.buttonReset.setFont(new Font("微软雅黑", Font.PLAIN, 14));
		this.buttonReset.setPreferredSize(new Dimension(110, 40));
		this.buttonReset.addActionListener(this);

		panelBtn.add(buttonInsert);
		panelBtn.add(buttonReset);
		this.panelBody.add(panelBtn, BorderLayout.SOUTH);
	}

	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == buttonInsert) {
			String id = tfIdChannel.getText();
			String price = tfPriceStrategy.getText();
			String info = tfInfoId.getText();
			String sales = tfSalesData.getText();
			String rank = tfRank.getText();
			String status = tfStatus.getText();

			if (id.isEmpty() || price.isEmpty() || info.isEmpty() || sales.isEmpty() || rank.isEmpty() || status.isEmpty()) {
				JOptionPane.showMessageDialog(panelBody, "所有字段不能为空！");
				return;
			}

			SalesChannel sc = new SalesChannel(id, price, info, sales, rank, status);
			if (new SalesChannelDAOImpl().addSalesChannel(sc)) {
				JOptionPane.showMessageDialog(panelBody, "渠道新增成功！");
				resetFields();
			} else {
				JOptionPane.showMessageDialog(panelBody, "新增失败！");
			}

		} else if (e.getSource() == buttonReset) {
			resetFields();
		}
	}

	private void resetFields() {
		tfIdChannel.setText("");
		tfPriceStrategy.setText("");
		tfInfoId.setText("");
		tfSalesData.setText("");
		tfRank.setText("");
		tfStatus.setText("");
	}
}