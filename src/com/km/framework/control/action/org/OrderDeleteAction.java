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
import com.km.framework.model.dao.impl.CustomerOrderDAOImpl;
import com.km.framework.model.entity.CustomerOrder;

public class OrderDeleteAction implements Action, ActionListener {
	private JPanel panelBody;
	private JTable tableBody;
	private DefaultTableModel model;
	private Vector<String> titles;
	private JButton btnDelete, btnRefresh;

	private Vector<Vector<Object>> getData() {
		Vector<Vector<Object>> data = new Vector<>();
		List<CustomerOrder> list = new CustomerOrderDAOImpl().findCustomerOrder(new CustomerOrder());
		for (CustomerOrder o : list) {
			Vector<Object> row = new Vector<>();
			row.add(o.getIdOrder());
			row.add(o.getKiwifruitId());
			row.add(o.getOrderDemand());
			row.add(o.getOrderDeliveryTime());
			row.add(o.getOrderQuantity());
			row.add(o.getOrderStatus());
			row.add(o.getInfoId());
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
		titles.add("订单编号");
		titles.add("猕猴桃编号");
		titles.add("订单需求");
		titles.add("交付时间");
		titles.add("订单数量");
		titles.add("订单状态");
		titles.add("信息编号");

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
			OrderDeleteDialog dialog = new OrderDeleteDialog(id, this);
			dialog.setBounds(1000, 500, 600, 650);
			dialog.setVisible(true);
		} else if (e.getSource() == btnRefresh) {
			refresh();
		}
	}

	public class OrderDeleteDialog extends JDialog implements ActionListener {
		private String orderId;
		private JButton btnYes, btnNo;

		public OrderDeleteDialog(String id, OrderDeleteAction action) {
			this.orderId = id;
			init();
		}

		private void init() {
			JPanel main = new JPanel(new BorderLayout());
			JLabel tip = new JLabel("确定要删除该订单吗？");
			tip.setFont(new Font("宋体", Font.BOLD, 18));
			main.add(tip, BorderLayout.NORTH);

			CustomerOrder o = new CustomerOrderDAOImpl().findCustomerOrderByOrderId(orderId);
			JPanel panel = new JPanel(new GridBagLayout());
			GridBagConstraints gbc = new GridBagConstraints();
			gbc.anchor = GridBagConstraints.EAST;

			gbc.gridy = 0; panel.add(new JLabel("订单编号："), gbc);
			JTextField t0 = new JTextField(o.getIdOrder(), 22); t0.setEditable(false);
			gbc.gridx = 1; panel.add(t0, gbc);

			gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("猕猴桃编号："), gbc);
			JTextField t1 = new JTextField(o.getKiwifruitId(), 22); t1.setEditable(false);
			gbc.gridx = 1; panel.add(t1, gbc);

			gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("订单数量："), gbc);
			JTextField t2 = new JTextField(o.getOrderQuantity(), 22); t2.setEditable(false);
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
				if (new CustomerOrderDAOImpl().removeCustomerOrder(orderId)) {
					JOptionPane.showMessageDialog(this, "删除成功！");
					OrderDeleteAction.this.refresh();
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