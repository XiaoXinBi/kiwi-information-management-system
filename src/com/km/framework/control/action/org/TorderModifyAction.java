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
import com.km.framework.model.dao.impl.TorderDAOImpl;
import com.km.framework.model.entity.TransportOrder;

public class TorderModifyAction implements Action, ActionListener {
	private TransportOrder transportOrder = null;
	
	private JPanel panelBody = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private JButton buttonModify = null;
	private JButton buttonRefresh = null;
	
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
	
	private void refresh() {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(new TransportOrder());
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.tableTitle.add("订单编号");
		this.tableTitle.add("起始地");
		this.tableTitle.add("目的地");
		this.tableTitle.add("运输开始时间");
		this.tableTitle.add("运输进度");
		this.tableTitle.add("运输成本");
		this.tableTitle.add("订单状态");
		this.tableModel = new DefaultTableModel(this.getTableData(new TransportOrder()), this.tableTitle);
		this.tableBody = new JTable(this.tableModel);
		JScrollPane scrollPane = new JScrollPane(this.tableBody);
		this.panelBody.add(scrollPane, BorderLayout.CENTER);
		
		JPanel panelButton = new JPanel();
		this.buttonModify = new JButton("修改");
		this.buttonModify.addActionListener(this);
		this.buttonRefresh = new JButton("刷新");
		this.buttonRefresh.addActionListener(this);
		panelButton.add(this.buttonModify);
		panelButton.add(this.buttonRefresh);
		this.panelBody.add(panelButton, BorderLayout.SOUTH);
	}
	
	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		this.init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == this.buttonModify) {
			if(this.tableBody.getSelectedRowCount() != 1) {
				JOptionPane.showMessageDialog(this.panelBody, "只能修改一条");
				return;
			}
			String torderId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
			TorderModifyDialog modifyDialog = new TorderModifyDialog(torderId, this);
			modifyDialog.setBounds(1000, 500, 750, 900);
			modifyDialog.setVisible(true);
		} else if(e.getSource() == this.buttonRefresh) {
			this.refresh();
		}
	}

	public class TorderModifyDialog extends JDialog implements ActionListener {
		private TorderModifyAction modifyAction = null;
		private TransportOrder transportOrder = null;
		
		private JPanel panelBody = null;
		
		private JLabel labelOrderId = null;
		private JTextField tfOrderId = null;
		private JLabel labelOrderStartLocation = null;
		private JTextField tfOrderStartLocation = null;
		private JLabel labelOrderDestination = null;
		private JTextField tfOrderDestination = null;
		private JLabel labelOrderTransportTime = null;
		private JTextField tfOrderTransportTime = null;
		private JLabel labelOrderTransportProgress = null;
		private JTextField tfOrderTransportProgress = null;
		private JLabel labelOrderTransportCost = null;
		private JTextField tfOrderTransportCost = null;
		private JLabel labelOrderStatus = null;
		private JTextField tfOrderStatus = null;
		
		private JButton buttonSave = null;
		private JButton buttonBack = null;
		
		private void init() {
			this.panelBody = (JPanel)this.getContentPane();
			this.panelBody.setLayout(new GridBagLayout());
			
			GridBagConstraints constraints = new GridBagConstraints();
			constraints.anchor = GridBagConstraints.EAST;
			
			this.labelOrderId = new JLabel("订 单 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 0;
			this.panelBody.add(this.labelOrderId, constraints);
			this.tfOrderId = new JTextField(this.transportOrder.getOrderId(), 24);
			this.tfOrderId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 0;
			this.panelBody.add(this.tfOrderId, constraints);
			
			this.labelOrderStartLocation = new JLabel("起 始 地 ：");
			constraints.gridx = 0;
			constraints.gridy = 1;
			this.panelBody.add(this.labelOrderStartLocation, constraints);
			this.tfOrderStartLocation = new JTextField(this.transportOrder.getOrderStartLocation(), 24);
			constraints.gridx = 1;
			constraints.gridy = 1;
			this.panelBody.add(this.tfOrderStartLocation, constraints);
			
			this.labelOrderDestination = new JLabel("目 的 地 ：");
			constraints.gridx = 0;
			constraints.gridy = 2;
			this.panelBody.add(this.labelOrderDestination, constraints);
			this.tfOrderDestination = new JTextField(this.transportOrder.getOrderDestination(), 24);
			constraints.gridx = 1;
			constraints.gridy = 2;
			this.panelBody.add(this.tfOrderDestination, constraints);
			
			this.labelOrderTransportTime = new JLabel("运 输 开 始 时 间 ：");
			constraints.gridx = 0;
			constraints.gridy = 3;
			this.panelBody.add(this.labelOrderTransportTime, constraints);
			this.tfOrderTransportTime = new JTextField(this.transportOrder.getOrderTransportTime(), 24);
			constraints.gridx = 1;
			constraints.gridy = 3;
			this.panelBody.add(this.tfOrderTransportTime, constraints);
			
			this.labelOrderTransportProgress = new JLabel("运 输 进 度 ：");
			constraints.gridx = 0;
			constraints.gridy = 4;
			this.panelBody.add(this.labelOrderTransportProgress, constraints);
			this.tfOrderTransportProgress = new JTextField(this.transportOrder.getOrderTransportProgress(), 24);
			this.tfOrderTransportProgress.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 4;
			this.panelBody.add(this.tfOrderTransportProgress, constraints);
			
			this.labelOrderTransportCost = new JLabel("运 输 成 本 ：");
			constraints.gridx = 0;
			constraints.gridy = 5;
			this.panelBody.add(this.labelOrderTransportCost, constraints);
			this.tfOrderTransportCost = new JTextField(this.transportOrder.getOrderTransportCost(), 24);
			this.tfOrderTransportCost.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 5;
			this.panelBody.add(this.tfOrderTransportCost, constraints);
			
			this.labelOrderStatus = new JLabel("订 单 状 态 ：");
			constraints.gridx = 0;
			constraints.gridy = 6;
			this.panelBody.add(this.labelOrderStatus, constraints);
			this.tfOrderStatus = new JTextField(this.transportOrder.getOrderStatus(), 24);
			this.tfOrderStatus.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 6;
			this.panelBody.add(this.tfOrderStatus, constraints);
			
			JPanel panelButton = new JPanel();
			this.buttonSave = new JButton("保存");
			this.buttonSave.addActionListener(this);
			this.buttonBack = new JButton("复原");
			this.buttonBack.addActionListener(this);
			panelButton.add(this.buttonSave);
			panelButton.add(this.buttonBack);
			constraints.gridy = 7;
			this.panelBody.add(panelButton, constraints);
			
			this.setTitle("修改运输订单信息界面");
		}
		
		public TorderModifyDialog() {
			// TODO Auto-generated constructor stub
		}
		public TorderModifyDialog(String orderId, TorderModifyAction modifyAction) {
			this.modifyAction = modifyAction;
			this.transportOrder = new TorderDAOImpl().findTorder(orderId);
			this.init();
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == this.buttonSave) {
				String orderId = this.tfOrderId.getText();
				String orderStartLocation = this.tfOrderStartLocation.getText();
				String orderDestination = this.tfOrderDestination.getText();
				String orderTransportTime = this.tfOrderTransportTime.getText();
				String orderTransportProgress = this.tfOrderTransportProgress.getText();
				String orderTransportCost = this.tfOrderTransportCost.getText();
				String orderStatus = this.tfOrderStatus.getText();
				TransportOrder transportOrder = new TransportOrder(orderId, orderStartLocation, orderDestination, orderTransportTime, orderTransportProgress, orderTransportCost, orderStatus);
				if(new TorderDAOImpl().modifyTorder(transportOrder)) {
					JOptionPane.showMessageDialog(this, "保存成功");
					this.modifyAction.refresh();
				} else {
					JOptionPane.showMessageDialog(this, "保存失败");
				}
			} else if(e.getSource() == this.buttonBack) {
				this.tfOrderId.setText(this.transportOrder.getOrderId());
				this.tfOrderStartLocation.setText(this.transportOrder.getOrderStartLocation());
				this.tfOrderDestination.setText(this.transportOrder.getOrderDestination());
				this.tfOrderTransportTime.setText(this.transportOrder.getOrderTransportTime());
				this.tfOrderTransportProgress.setText(this.transportOrder.getOrderTransportProgress());
				this.tfOrderTransportCost.setText(this.transportOrder.getOrderTransportCost());
				this.tfOrderStatus.setText(this.transportOrder.getOrderStatus());
				this.buttonSave.doClick();
			}
		}
	}
}
