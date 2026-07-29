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
import com.km.framework.model.dao.impl.SalesChannelDAOImpl;
import com.km.framework.model.entity.SalesChannel;

public class ChannelModifyAction implements Action, ActionListener {
	private SalesChannel salesChannel;
	private JPanel panelBody;
	private DefaultTableModel tableModel;
	private JTable tableBody;
	private Vector<String> tableTitle;
	private JButton btnModify, btnRefresh;

	private Vector<Vector<Object>> getTableData(SalesChannel sc) {
		Vector<Vector<Object>> temp = new Vector<>();
		List<SalesChannel> list = new SalesChannelDAOImpl().findSalesChannel(sc);
		for (SalesChannel c : list) {
			Vector<Object> row = new Vector<>();
			row.add(c.getIdChannel());
			row.add(c.getChannelPriceStrategy());
			row.add(c.getInfoId());
			row.add(c.getChannelSalesData());
			row.add(c.getChannelPerformanceRank());
			row.add(c.getChannelStatus());
			temp.add(row);
		}
		return temp;
	}

	private void refresh() {
		tableBody.removeAll();
		tableBody.repaint();
		tableModel = new DefaultTableModel(getTableData(new SalesChannel()), tableTitle);
		tableBody.setModel(tableModel);
	}

	private void init() {
		panelBody.setLayout(new BorderLayout());
		tableTitle = new Vector<>();
		tableTitle.add("渠道编号");
		tableTitle.add("价格策略");
		tableTitle.add("信息编号");
		tableTitle.add("销售数据");
		tableTitle.add("业绩排名");
		tableTitle.add("渠道状态");

		tableModel = new DefaultTableModel(getTableData(new SalesChannel()), tableTitle);
		tableBody = new JTable(tableModel);
		JScrollPane sp = new JScrollPane(tableBody);
		panelBody.add(sp, BorderLayout.CENTER);

		JPanel panelBtn = new JPanel();
		btnModify = new JButton("修改");
		btnRefresh = new JButton("刷新");
		btnModify.addActionListener(this);
		btnRefresh.addActionListener(this);
		panelBtn.add(btnModify);
		panelBtn.add(btnRefresh);
		panelBody.add(panelBtn, BorderLayout.SOUTH);
	}

	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnModify) {
			if (tableBody.getSelectedRowCount() != 1) {
				JOptionPane.showMessageDialog(panelBody, "请选择一条记录！");
				return;
			}
			String id = tableBody.getValueAt(tableBody.getSelectedRow(), 0).toString();
			ChannelModifyDialog dialog = new ChannelModifyDialog(id, this);
			dialog.setBounds(1000, 500, 550, 600);
			dialog.setVisible(true);
		} else if (e.getSource() == btnRefresh) {
			refresh();
		}
	}

	public class ChannelModifyDialog extends JDialog implements ActionListener {
		private ChannelModifyAction action;
		private SalesChannel sc;
		private JTextField tfId, tfPrice, tfInfo, tfSales, tfRank, tfStatus;
		private JButton btnSave, btnBack;

		public ChannelModifyDialog(String id, ChannelModifyAction action) {
			this.action = action;
			this.sc = new SalesChannelDAOImpl().findSalesChannel(id);
			init();
		}

		private void init() {
			JPanel panel = (JPanel) getContentPane();
			panel.setLayout(new GridBagLayout());
			GridBagConstraints gbc = new GridBagConstraints();
			gbc.anchor = GridBagConstraints.EAST;

			gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("渠道编号："), gbc);
			tfId = new JTextField(sc.getIdChannel(), 20); tfId.setEditable(false);
			gbc.gridx = 1; panel.add(tfId, gbc);

			gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("价格策略："), gbc);
			tfPrice = new JTextField(sc.getChannelPriceStrategy(), 20);
			gbc.gridx = 1; panel.add(tfPrice, gbc);

			gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("信息编号："), gbc);
			tfInfo = new JTextField(sc.getInfoId(), 20);
			gbc.gridx = 1; panel.add(tfInfo, gbc);

			gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("销售数据："), gbc);
			tfSales = new JTextField(sc.getChannelSalesData(), 20);
			gbc.gridx = 1; panel.add(tfSales, gbc);

			gbc.gridx = 0; gbc.gridy = 4; panel.add(new JLabel("业绩排名："), gbc);
			tfRank = new JTextField(sc.getChannelPerformanceRank(), 20);
			gbc.gridx = 1; panel.add(tfRank, gbc);

			gbc.gridx = 0; gbc.gridy = 5; panel.add(new JLabel("渠道状态："), gbc);
			tfStatus = new JTextField(sc.getChannelStatus(), 20);
			gbc.gridx = 1; panel.add(tfStatus, gbc);

			btnSave = new JButton("保存");
			btnBack = new JButton("还原");
			btnSave.addActionListener(this);
			btnBack.addActionListener(this);
			gbc.gridy = 6;
			JPanel btnPanel = new JPanel();
			btnPanel.add(btnSave);
			btnPanel.add(btnBack);
			panel.add(btnPanel, gbc);

			setTitle("修改销售渠道");
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btnSave) {
				SalesChannel newSc = new SalesChannel(
						tfId.getText(),
						tfPrice.getText(),
						tfInfo.getText(),
						tfSales.getText(),
						tfRank.getText(),
						tfStatus.getText()
				);
				if (new SalesChannelDAOImpl().modifySalesChannel(newSc)) {
					JOptionPane.showMessageDialog(this, "修改成功！");
					action.refresh();
					dispose();
				} else {
					JOptionPane.showMessageDialog(this, "修改失败！");
				}
			} else if (e.getSource() == btnBack) {
				tfPrice.setText(sc.getChannelPriceStrategy());
				tfInfo.setText(sc.getInfoId());
				tfSales.setText(sc.getChannelSalesData());
				tfRank.setText(sc.getChannelPerformanceRank());
				tfStatus.setText(sc.getChannelStatus());
			}
		}
	}
}