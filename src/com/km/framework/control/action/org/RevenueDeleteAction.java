package com.km.framework.control.action.org;

import java.awt.BorderLayout;
import java.awt.Font;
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

public class RevenueDeleteAction implements Action, ActionListener {
	private JPanel panelBody;
	private JTable tableBody;
	private DefaultTableModel model;
	private Vector<String> titles;
	private JButton btnDelete, btnRefresh;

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
		btnDelete = new JButton("删除");
		btnRefresh = new JButton("刷新");
		btnDelete.addActionListener(this);
		btnRefresh.addActionListener(this);
		btnPanel.add(btnDelete);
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
		if (e.getSource() == btnDelete) {
			int row = tableBody.getSelectedRow();
			if (row == -1) {
				JOptionPane.showMessageDialog(panelBody, "请选择要删除的记录！");
				return;
			}
			String id = tableBody.getValueAt(row, 0).toString();
			RevenueDeleteDialog dialog = new RevenueDeleteDialog(id, this);
			dialog.setBounds(1000, 500, 550, 450);
			dialog.setVisible(true);
		} else if (e.getSource() == btnRefresh) {
			refresh();
		}
	}

	public class RevenueDeleteDialog extends JDialog implements ActionListener {
		private String revenueId;
		private JButton btnYes, btnNo;

		public RevenueDeleteDialog(String id, RevenueDeleteAction action) {
			this.revenueId = id;
			init();
		}

		private void init() {
			JPanel main = new JPanel(new BorderLayout());
			JLabel tip = new JLabel("确定要删除该营收结算记录吗？");
			tip.setFont(new Font("宋体", Font.BOLD, 18));
			main.add(tip, BorderLayout.NORTH);

			RevenueSettlement r = new RevenueSettlementDAOImpl().findRevenueSettlementById(revenueId);
			JPanel panel = new JPanel(new GridBagLayout());
			GridBagConstraints gbc = new GridBagConstraints();
			gbc.anchor = GridBagConstraints.EAST;

			gbc.gridy = 0; panel.add(new JLabel("结算编号："), gbc);
			JTextField t0 = new JTextField(r.getIdRevenueSettlement(), 22); t0.setEditable(false);
			gbc.gridx = 1; panel.add(t0, gbc);

			gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("订单编号："), gbc);
			JTextField t1 = new JTextField(r.getOrderId(), 22); t1.setEditable(false);
			gbc.gridx = 1; panel.add(t1, gbc);

			gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("结算金额："), gbc);
			JTextField t2 = new JTextField(r.getRevenueAmount(), 22); t2.setEditable(false);
			gbc.gridx = 1; panel.add(t2, gbc);

			btnYes = new JButton("确认删除");
			btnNo = new JButton("取消");
			btnYes.addActionListener(this);
			btnNo.addActionListener(this);
			gbc.gridy = 3;
			JPanel bp = new JPanel();
			bp.add(btnYes);
			bp.add(btnNo);
			panel.add(bp, gbc);

			main.add(panel, BorderLayout.CENTER);
			setContentPane(main);
			setTitle("删除确认");
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btnYes) {
				if (new RevenueSettlementDAOImpl().removeRevenueSettlement(revenueId)) {
					JOptionPane.showMessageDialog(this, "删除成功！");
					RevenueDeleteAction.this.refresh();
					dispose();
				} else {
					JOptionPane.showMessageDialog(this, "删除失败！");
				}
			} else if (e.getSource() == btnNo) {
				dispose();
			}
		}
	}
}