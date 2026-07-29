package com.km.framework.control.action.org;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.km.framework.control.action.Action;
import com.km.framework.model.dao.impl.SalesChannelDAOImpl;
import com.km.framework.model.entity.SalesChannel;

public class ChannelQueryAction implements Action, ActionListener {
	private SalesChannel salesChannel;
	private JPanel panelBody;
	private JPanel panelQuery;
	private JLabel labelId;
	private JTextField tfId;
	private JButton btnQuery, btnClear;
	private DefaultTableModel tableModel;
	private JTable tableBody;
	private Vector<String> tableTitle;
	private Vector<Vector<Object>> tableData;

	private Vector<Vector<Object>> getTableData(SalesChannel sc) {
		this.salesChannel = sc;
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

	private void refresh(SalesChannel sc) {
		tableBody.removeAll();
		tableBody.repaint();
		tableData = getTableData(sc);
		tableModel = new DefaultTableModel(tableData, tableTitle);
		tableBody.setModel(tableModel);
	}

	private void init() {
		panelBody.setLayout(new BorderLayout());
		panelQuery = new JPanel(new GridLayout(1, 3));

		JPanel panelId = new JPanel();
		labelId = new JLabel("渠道编号：");
		tfId = new JTextField(10);
		panelId.add(labelId);
		panelId.add(tfId);
		panelQuery.add(panelId);

		JPanel panelBtn = new JPanel();
		btnQuery = new JButton("查询");
		btnClear = new JButton("清空");
		btnQuery.addActionListener(this);
		btnClear.addActionListener(this);
		panelBtn.add(btnQuery);
		panelBtn.add(btnClear);
		panelQuery.add(panelBtn);

		panelBody.add(panelQuery, BorderLayout.NORTH);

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
	}

	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnQuery) {
			SalesChannel sc = new SalesChannel();
			sc.setIdChannel(tfId.getText());
			refresh(sc);
		} else if (e.getSource() == btnClear) {
			tfId.setText("");
			refresh(new SalesChannel());
		}
	}
}