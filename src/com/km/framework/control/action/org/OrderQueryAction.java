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
import com.km.framework.model.dao.impl.CustomerOrderDAOImpl;
import com.km.framework.model.entity.CustomerOrder;

public class OrderQueryAction implements ActionListener, Action {
	private CustomerOrder customerOrder = null;
	
	private JPanel panelBody = null;
	
	private JPanel panelQuery = null;
	private JLabel labelOrderId = null;
	private JTextField tfOrderId = null;
	private JLabel labelInfoId = null;
	private JTextField tfInfoId = null;
	private JButton buttonQuery = null;
	private JButton buttonClear = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private Vector<Vector<Object>> getTableData(CustomerOrder customerOrder) {
		this.customerOrder = customerOrder;
		Vector<Vector<Object>> temp = new Vector<>();
		List<CustomerOrder> list = new CustomerOrderDAOImpl().findCustomerOrder(this.customerOrder);
		for (CustomerOrder order : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(order.getIdOrder());
			temp2.add(order.getKiwifruitId());
			temp2.add(order.getOrderDemand());
			temp2.add(order.getOrderDeliveryTime());
			temp2.add(order.getOrderQuantity());
			temp2.add(order.getOrderStatus());
			temp2.add(order.getInfoId());
			temp.add(temp2);
		}
		return temp;
	}
	
	private void refresh(CustomerOrder customerOrder) {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(customerOrder);
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelQuery = new JPanel(new GridLayout(1, 4));
		
		JPanel panelOrderId = new JPanel();
		this.labelOrderId = new JLabel("订单编号：");
		this.tfOrderId = new JTextField(8);
		panelOrderId.add(this.labelOrderId);
		panelOrderId.add(this.tfOrderId);
		this.panelQuery.add(panelOrderId);
		
		JPanel panelInfoId = new JPanel();
		this.labelInfoId = new JLabel("信息编号：");
		this.tfInfoId = new JTextField(8);
		panelInfoId.add(this.labelInfoId);
		panelInfoId.add(this.tfInfoId);
		this.panelQuery.add(panelInfoId);
		
		JPanel panelButton = new JPanel();
		this.buttonQuery = new JButton("查询");
		this.buttonQuery.addActionListener(this);
		this.buttonClear = new JButton("清空");
		this.buttonClear.addActionListener(this);
		panelButton.add(this.buttonQuery);
		panelButton.add(this.buttonClear);
		this.panelQuery.add(panelButton);
		
		this.panelBody.add(this.panelQuery, BorderLayout.NORTH);
		
		this.tableTitle.add("订单编号");
		this.tableTitle.add("猕猴桃编号");
		this.tableTitle.add("订单需求");
		this.tableTitle.add("交付时间");
		this.tableTitle.add("订单数量");
		this.tableTitle.add("订单状态");
		this.tableTitle.add("信息编号");
		this.tableModel = new DefaultTableModel(this.getTableData(new CustomerOrder()), this.tableTitle);
		this.tableBody = new JTable(this.tableModel);
		JScrollPane scrollPane = new JScrollPane(this.tableBody);
		this.panelBody.add(scrollPane, BorderLayout.CENTER);
	}
	
	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		this.init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == this.buttonQuery) {
			String idOrder = this.tfOrderId.getText();
			String infoId = this.tfInfoId.getText();
			CustomerOrder order = new CustomerOrder();
			order.setIdOrder(idOrder);
			order.setInfoId(infoId);
			this.refresh(order);
		} else if(e.getSource() == this.buttonClear) {
			this.tfOrderId.setText("");
			this.tfInfoId.setText("");
		}
	}
}