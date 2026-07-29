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
import com.km.framework.model.dao.impl.CustomerOrderDAOImpl;
import com.km.framework.model.entity.CustomerOrder;

public class OrderModifyAction implements Action, ActionListener {
	private JPanel panelBody;
	private JTable tableBody;
	private DefaultTableModel model;
	private Vector<String> titles;
	private JButton btnModify, btnRefresh;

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
			OrderModifyDialog dialog = new OrderModifyDialog(id, this);
			dialog.setBounds(1000, 500, 600, 650);
			dialog.setVisible(true);
		} else if (e.getSource() == btnRefresh) {
			refresh();
		}
	}

	public class OrderModifyDialog extends JDialog implements ActionListener {
		private JTextField tfId, tfKiwi, tfDemand, tfTime, tfQty, tfStatus, tfInfo;
		private CustomerOrder order;
		private JButton btnSave, btnBack;

		public OrderModifyDialog(String id, OrderModifyAction action) {
			order = new CustomerOrderDAOImpl().findCustomerOrderByOrderId(id);
			init();
		}

		private void init() {
			JPanel panel = new JPanel(new GridBagLayout());
			GridBagConstraints gbc = new GridBagConstraints();
			gbc.anchor = GridBagConstraints.EAST;

			gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("订单编号："), gbc);
			tfId = new JTextField(order.getIdOrder(), 22); tfId.setEditable(false);
			gbc.gridx = 1; panel.add(tfId, gbc);

			gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("猕猴桃编号："), gbc);
			tfKiwi = new JTextField(order.getKiwifruitId(), 22);
			gbc.gridx = 1; panel.add(tfKiwi, gbc);

			gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("订单需求："), gbc);
			tfDemand = new JTextField(order.getOrderDemand(), 22);
			gbc.gridx = 1; panel.add(tfDemand, gbc);

			gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("交付时间："), gbc);
			tfTime = new JTextField(order.getOrderDeliveryTime(), 22);
			gbc.gridx = 1; panel.add(tfTime, gbc);

			gbc.gridx = 0; gbc.gridy = 4; panel.add(new JLabel("订单数量："), gbc);
			tfQty = new JTextField(order.getOrderQuantity(), 22);
			gbc.gridx = 1; panel.add(tfQty, gbc);

			gbc.gridx = 0; gbc.gridy = 5; panel.add(new JLabel("订单状态："), gbc);
			tfStatus = new JTextField(order.getOrderStatus(), 22);
			gbc.gridx = 1; panel.add(tfStatus, gbc);

			gbc.gridx = 0; gbc.gridy = 6; panel.add(new JLabel("信息编号："), gbc);
			tfInfo = new JTextField(order.getInfoId(), 22);
			gbc.gridx = 1; panel.add(tfInfo, gbc);

			btnSave = new JButton("保存");
			btnBack = new JButton("还原");
			btnSave.addActionListener(this);
			btnBack.addActionListener(this);
			gbc.gridy = 7;
			JPanel bp = new JPanel();
			bp.add(btnSave);
			bp.add(btnBack);
			panel.add(bp, gbc);

			setContentPane(panel);
			setTitle("修改订单");
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btnSave) {
				CustomerOrder o = new CustomerOrder(
						tfId.getText(),
						tfKiwi.getText(),
						tfDemand.getText(),
						tfTime.getText(),
						tfQty.getText(),
						tfStatus.getText(),
						tfInfo.getText()
				);
				if (new CustomerOrderDAOImpl().modifyCustomerOrder(o)) {
					JOptionPane.showMessageDialog(this, "修改成功！");
					OrderModifyAction.this.refresh();
					dispose();
				} else {
					JOptionPane.showMessageDialog(this, "修改失败！");
				}
			} else if (e.getSource() == btnBack) {
				tfKiwi.setText(order.getKiwifruitId());
				tfDemand.setText(order.getOrderDemand());
				tfTime.setText(order.getOrderDeliveryTime());
				tfQty.setText(order.getOrderQuantity());
				tfStatus.setText(order.getOrderStatus());
				tfInfo.setText(order.getInfoId());
			}
		}
	}
}