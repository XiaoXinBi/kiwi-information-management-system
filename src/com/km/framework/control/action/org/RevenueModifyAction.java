package com.km.framework.control.action.org;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.km.framework.control.action.Action;
import com.km.framework.model.dao.impl.RevenueSettlementDAOImpl;
import com.km.framework.model.entity.RevenueSettlement;

public class RevenueModifyAction implements Action, ActionListener {
	private JPanel panelBody;
	private JTable tableBody;
	private DefaultTableModel model;
	private Vector<String> titles;
	private JButton btnModify, btnRefresh;

	private Vector<Vector<Object>> getData() {
		Vector<Vector<Object>> data = new Vector<>();
		List<RevenueSettlement> list = new RevenueSettlementDAOImpl().findRevenueSettlement(new RevenueSettlement());
		for (RevenueSettlement r : list) {
			Vector<Object> row = new Vector<>();
			row.add(r.getIdRevenueSettlement());
			row.add(r.getOrderId());
			row.add(r.getRevenueAmount());
			row.add(r.getRevenueRecordStatus());
			data.add(row);
		}
		return data;
	}

	private void refresh() {
		model.setDataVector(getData(), titles);
	}

	private void init() {
		panelBody.setLayout(new BorderLayout());
		titles = new Vector<>();
		titles.add("结算编号");
		titles.add("订单编号");
		titles.add("结算金额");
		titles.add("记录状态");

		model = new DefaultTableModel(getData(), titles);
		tableBody = new JTable(model);
		panelBody.add(new JScrollPane(tableBody), BorderLayout.CENTER);

		JPanel btnPanel = new JPanel();
		btnModify = new JButton("修改");
		btnRefresh = new JButton("刷新");
		btnModify.addActionListener(this);
		btnRefresh.addActionListener(this);
		btnPanel.add(btnModify);
		btnPanel.add(btnRefresh);
		panelBody.add(btnPanel, BorderLayout.SOUTH);
	}

	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnModify) {
			int row = tableBody.getSelectedRow();
			if (row == -1) {
				JOptionPane.showMessageDialog(panelBody, "请选择一条记录！");
				return;
			}
			String id = tableBody.getValueAt(row, 0).toString();
			RevenueModifyDialog dialog = new RevenueModifyDialog(id, this);
			dialog.setBounds(1000, 500, 550, 500);
			dialog.setVisible(true);
		} else if (e.getSource() == btnRefresh) {
			refresh();
		}
	}

	public class RevenueModifyDialog extends JDialog implements ActionListener {
		private JTextField tfId, tfOrderId, tfAmount, tfStatus;
		private RevenueSettlement revenue;
		private JButton btnSave, btnBack;

		public RevenueModifyDialog(String id, RevenueModifyAction action) {
			revenue = new RevenueSettlementDAOImpl().findRevenueSettlementById(id);
			init();
		}

		private void init() {
			JPanel panel = new JPanel(new GridBagLayout());
			GridBagConstraints gbc = new GridBagConstraints();
			gbc.anchor = GridBagConstraints.EAST;

			gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("结算编号："), gbc);
			tfId = new JTextField(revenue.getIdRevenueSettlement(), 22); tfId.setEditable(false);
			gbc.gridx = 1; panel.add(tfId, gbc);

			gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("订单编号："), gbc);
			tfOrderId = new JTextField(revenue.getOrderId(), 22);
			gbc.gridx = 1; panel.add(tfOrderId, gbc);

			gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("结算金额："), gbc);
			tfAmount = new JTextField(revenue.getRevenueAmount(), 22);
			gbc.gridx = 1; panel.add(tfAmount, gbc);

			gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("记录状态："), gbc);
			tfStatus = new JTextField(revenue.getRevenueRecordStatus(), 22);
			gbc.gridx = 1; panel.add(tfStatus, gbc);

			btnSave = new JButton("保存");
			btnBack = new JButton("还原");
			btnSave.addActionListener(this);
			btnBack.addActionListener(this);
			gbc.gridy = 4;
			JPanel bp = new JPanel();
			bp.add(btnSave);
			bp.add(btnBack);
			panel.add(bp, gbc);

			setContentPane(panel);
			setTitle("修改营收结算");
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btnSave) {
				RevenueSettlement r = new RevenueSettlement(
						tfId.getText(),
						tfOrderId.getText(),
						tfAmount.getText(),
						tfStatus.getText()
				);
				if (new RevenueSettlementDAOImpl().modifyRevenueSettlement(r)) {
					JOptionPane.showMessageDialog(this, "修改成功！");
					RevenueModifyAction.this.refresh();
					dispose();
				} else {
					JOptionPane.showMessageDialog(this, "修改失败！");
				}
			} else if (e.getSource() == btnBack) {
				tfOrderId.setText(revenue.getOrderId());
				tfAmount.setText(revenue.getRevenueAmount());
				tfStatus.setText(revenue.getRevenueRecordStatus());
			}
		}
	}
}