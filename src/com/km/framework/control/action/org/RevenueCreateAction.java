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
import com.km.framework.model.dao.impl.RevenueSettlementDAOImpl;
import com.km.framework.model.entity.RevenueSettlement;

public class RevenueCreateAction implements Action, ActionListener {
	private JPanel panelBody;
	private JPanel panelMain;
	private JTextField tfId, tfOrderId, tfAmount, tfStatus;
	private JLabel labelId, labelOrderId, labelAmount, labelStatus;
	private JButton btnAdd, btnReset;

	private final Font LABEL_FONT = new Font("Î¢ÈíÑÅºÚ", Font.BOLD, 14);
	private final Font TEXT_FONT = new Font("Î¢ÈíÑÅºÚ", Font.BOLD, 14);

	private void init() {
		panelBody.setLayout(new BorderLayout());
		panelMain = new JPanel(new GridBagLayout());
		panelMain.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 30, 20, 30));
		panelBody.add(panelMain, BorderLayout.CENTER);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.anchor = GridBagConstraints.EAST;
		gbc.insets = new Insets(10, 10, 10, 10);

		labelId = new JLabel("½áËã±àºÅ£º");
		labelId.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 0; panelMain.add(labelId, gbc);
		tfId = new JTextField(45);
		tfId.setFont(TEXT_FONT);
		tfId.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfId, gbc);

		labelOrderId = new JLabel("¶©µ¥±àºÅ£º");
		labelOrderId.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 1; panelMain.add(labelOrderId, gbc);
		tfOrderId = new JTextField(45);
		tfOrderId.setFont(TEXT_FONT);
		tfOrderId.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfOrderId, gbc);

		labelAmount = new JLabel("½áËã½ð¶î£º");
		labelAmount.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 2; panelMain.add(labelAmount, gbc);
		tfAmount = new JTextField(45);
		tfAmount.setFont(TEXT_FONT);
		tfAmount.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfAmount, gbc);

		labelStatus = new JLabel("¼ÇÂ¼×´Ì¬£º");
		labelStatus.setFont(LABEL_FONT);
		gbc.gridx = 0; gbc.gridy = 3; panelMain.add(labelStatus, gbc);
		tfStatus = new JTextField(45);
		tfStatus.setFont(TEXT_FONT);
		tfStatus.setPreferredSize(new Dimension(0, 38));
		gbc.gridx = 1; panelMain.add(tfStatus, gbc);

		JPanel btnPanel = new JPanel();
		btnPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 0, 20, 0));

		btnAdd = new JButton("ÐÂ    Ôö");
		btnAdd.setFont(new Font("Î¢ÈíÑÅºÚ", Font.PLAIN, 14));
		btnAdd.setPreferredSize(new Dimension(110, 40));
		btnAdd.addActionListener(this);

		btnReset = new JButton("ÖØ    ÖÃ");
		btnReset.setFont(new Font("Î¢ÈíÑÅºÚ", Font.PLAIN, 14));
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
			String id = tfId.getText().trim();
			String orderId = tfOrderId.getText().trim();
			String amount = tfAmount.getText().trim();
			String status = tfStatus.getText().trim();

			if (id.isEmpty() || orderId.isEmpty() || amount.isEmpty() || status.isEmpty()) {
				JOptionPane.showMessageDialog(panelBody, "ËùÓÐ×Ö¶Î²»ÄÜÎª¿Õ£¡");
				return;
			}

			RevenueSettlement revenue = new RevenueSettlement(id, orderId, amount, status);
			if (new RevenueSettlementDAOImpl().addRevenueSettlement(revenue)) {
				JOptionPane.showMessageDialog(panelBody, "ÐÂÔö³É¹¦£¡");
				resetFields();
			} else {
				JOptionPane.showMessageDialog(panelBody, "ÐÂÔöÊ§°Ü£¡");
			}
		} else if (e.getSource() == btnReset) {
			resetFields();
		}
	}

	private void resetFields() {
		tfId.setText("");
		tfOrderId.setText("");
		tfAmount.setText("");
		tfStatus.setText("");
	}
}