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
import com.km.framework.model.dao.impl.TorderDAOImpl;
import com.km.framework.model.entity.TransportOrder;

public class TorderQueryAction implements ActionListener, Action {
	private TransportOrder transportOrder = null;
	
	private JPanel panelBody = null;
	
	private JPanel panelQuery = null;
	private JLabel labelOrderId = null;
	private JTextField tfOrderId = null;
	private JLabel labelOrderStartLocation = null;
	private JTextField tfOrderStartLocation = null;
	private JLabel labelOrderDestination = null;
	private JTextField tfOrderDestination = null;
	private JLabel labelOrderStatus = null;
	private JTextField tfOrderStatus = null;
	private JButton buttonQuery = null;
	private JButton buttonClear = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private Vector<Vector<Object>> getTableData(TransportOrder transportOrder) {
		this.transportOrder = transportOrder;
		Vector<Vector<Object>> temp = new Vector<>();
		List<TransportOrder> list = new TorderDAOImpl().findTorder(this.transportOrder);
		for (TransportOrder transportOrder2 : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(transportOrder2.getOrderId());
			temp2.add(transportOrder2.getOrderStartLocation());
			temp2.add(transportOrder2.getOrderDestination());
			temp2.add(transportOrder2.getOrderTransportTime());
			temp2.add(transportOrder2.getOrderTransportProgress());
			temp2.add(transportOrder2.getOrderTransportCost());
			temp2.add(transportOrder2.getOrderStatus());
			temp.add(temp2);
		}
		return temp;
	}
	
	private void refresh(TransportOrder transportOrder) {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(transportOrder);
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelQuery = new JPanel(new GridLayout(1, 6));
		
		JPanel panelOrderId = new JPanel();
		this.labelOrderId = new JLabel("订 单 编 号 ：");
		this.tfOrderId = new JTextField(8);
		panelOrderId.add(this.labelOrderId);
		panelOrderId.add(this.tfOrderId);
		this.panelQuery.add(panelOrderId);
		
		JPanel panelOrderStartLocation = new JPanel();
		this.labelOrderStartLocation = new JLabel("起 始 地 ：");
		this.tfOrderStartLocation = new JTextField(8);
		panelOrderStartLocation.add(this.labelOrderStartLocation);
		panelOrderStartLocation.add(this.tfOrderStartLocation);
		this.panelQuery.add(panelOrderStartLocation);
		
		JPanel panelOrderDestination = new JPanel();
		this.labelOrderDestination = new JLabel("目 的 地 ：");
		this.tfOrderDestination = new JTextField(8);
		panelOrderDestination.add(this.labelOrderDestination);
		panelOrderDestination.add(this.tfOrderDestination);
		this.panelQuery.add(panelOrderDestination);
		
		JPanel panelOrderStatus  = new JPanel();
		this.labelOrderStatus = new JLabel("订 单 状 态 ：");
		this.tfOrderStatus  = new JTextField(8);
		panelOrderStatus.add(this.labelOrderStatus);
		panelOrderStatus.add(this.tfOrderStatus);
		this.panelQuery.add(panelOrderStatus);
		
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
		this.tableTitle.add("起始地");
		this.tableTitle.add("目的地");
		this.tableTitle.add("运输开始时间");
		this.tableTitle.add("运输进度");
		this.tableTitle.add("运输成本");
		this.tableTitle.add("订单状态");
		this.tableData = this.getTableData(new TransportOrder());
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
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
			String orderId = this.tfOrderId.getText();
			String orderStartLocation = this.tfOrderStartLocation.getText();
			String orderDestination = this.tfOrderDestination.getText();
			String orderStatus = this.tfOrderStatus.getText();
			TransportOrder transportOrder = new TransportOrder(orderStartLocation, orderDestination, orderStatus);
			transportOrder.setOrderId(orderId);
			this.refresh(transportOrder);
		} else if(e.getSource() == this.buttonClear) {
			this.tfOrderId.setText("");
			this.tfOrderStartLocation.setText("");
			this.tfOrderDestination.setText("");
			this.tfOrderStatus.setText("");
		}
	}
	
}
