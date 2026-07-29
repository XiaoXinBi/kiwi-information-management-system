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
import com.km.framework.model.dao.impl.SalesChannelDAOImpl;
import com.km.framework.model.entity.SalesChannel;

public class ChannelDeleteAction implements Action, ActionListener {
	private SalesChannel salesChannel;
	private JPanel panelBody;
	private DefaultTableModel tableModel;
	private JTable tableBody;
	private Vector<String> tableTitle;
	private JButton btnDelete, btnRefresh;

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
		btnDelete = new JButton("删除");
		btnRefresh = new JButton("刷新");
		btnDelete.addActionListener(this);
		btnRefresh.addActionListener(this);
		panelBtn.add(btnDelete);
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
		if (e.getSource() == btnDelete) {
			if (tableBody.getSelectedRowCount() != 1) {
				JOptionPane.showMessageDialog(panelBody, "请选择一条记录删除！");
				return;
			}
			String id = tableBody.getValueAt(tableBody.getSelectedRow(), 0).toString();
			ChannelDeleteDialog dialog = new ChannelDeleteDialog(id, this);
			dialog.setBounds(1000, 500, 550, 600);
			dialog.setVisible(true);
		} else if (e.getSource() == btnRefresh) {
			refresh();
		}
	}

	public class ChannelDeleteDialog extends JDialog implements ActionListener {
		private ChannelDeleteAction action;
		private SalesChannel sc;
		private JButton btnYes, btnNo;

		public ChannelDeleteDialog(String id, ChannelDeleteAction action) {
			this.action = action;
			this.sc = new SalesChannelDAOImpl().findSalesChannel(id);
			init();
		}

		private void init() {
			JPanel main = new JPanel(new BorderLayout());
			JLabel tip = new JLabel("确定要删除该销售渠道吗？");
			tip.setFont(new Font("宋体", Font.BOLD, 18));
			main.add(tip, BorderLayout.NORTH);

			JPanel panel = new JPanel(new GridBagLayout());
			GridBagConstraints gbc = new GridBagConstraints();
			gbc.anchor = GridBagConstraints.EAST;

			gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("渠道编号："), gbc);
			JTextField tfId = new JTextField(sc.getIdChannel(), 20); tfId.setEditable(false);
			gbc.gridx = 1; panel.add(tfId, gbc);

			gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("价格策略："), gbc);
			JTextField tfPrice = new JTextField(sc.getChannelPriceStrategy(), 20); tfPrice.setEditable(false);
			gbc.gridx = 1; panel.add(tfPrice, gbc);

			gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("信息编号："), gbc);
			JTextField tfInfo = new JTextField(sc.getInfoId(), 20); tfInfo.setEditable(false);
			gbc.gridx = 1; panel.add(tfInfo, gbc);

			gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("销售数据："), gbc);
			JTextField tfSales = new JTextField(sc.getChannelSalesData(), 20); tfSales.setEditable(false);
			gbc.gridx = 1; panel.add(tfSales, gbc);

			gbc.gridx = 0; gbc.gridy = 4; panel.add(new JLabel("业绩排名："), gbc);
			JTextField tfRank = new JTextField(sc.getChannelPerformanceRank(), 20); tfRank.setEditable(false);
			gbc.gridx = 1; panel.add(tfRank, gbc);

			gbc.gridx = 0; gbc.gridy = 5; panel.add(new JLabel("渠道状态："), gbc);
			JTextField tfStatus = new JTextField(sc.getChannelStatus(), 20); tfStatus.setEditable(false);
			gbc.gridx = 1; panel.add(tfStatus, gbc);

			btnYes = new JButton("确认删除");
			btnNo = new JButton("取消");
			btnYes.addActionListener(this);
			btnNo.addActionListener(this);
			gbc.gridy = 6;
			JPanel btnPanel = new JPanel();
			btnPanel.add(btnYes);
			btnPanel.add(btnNo);
			panel.add(btnPanel, gbc);

			main.add(panel, BorderLayout.CENTER);
			setContentPane(main);
			setTitle("删除确认");
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btnYes) {
				if (new SalesChannelDAOImpl().removeSalesChannel(sc.getIdChannel())) {
					JOptionPane.showMessageDialog(this, "删除成功！");
					action.refresh();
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