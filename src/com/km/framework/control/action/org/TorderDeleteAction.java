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
import com.km.framework.model.dao.impl.TorderDAOImpl;
import com.km.framework.model.entity.TransportOrder;

public class TorderDeleteAction implements Action, ActionListener {
	private TransportOrder transportOrder = null;
	
	private JPanel panelBody = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private JButton buttonRemove = null;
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
		this.buttonRemove = new JButton("删除");
		this.buttonRemove.addActionListener(this);
		this.buttonRefresh = new JButton("刷新");
		this.buttonRefresh.addActionListener(this);
		panelButton.add(this.buttonRemove);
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
		if(e.getSource() == this.buttonRemove) {
			if(this.tableBody.getSelectedRowCount() != 1) {
				JOptionPane.showMessageDialog(this.panelBody, "只能删除一条");
				return;
			}
			String torderId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
			TorderDeleteDialog deleteDialog = new TorderDeleteDialog(torderId, this);
			deleteDialog.setBounds(1000, 500, 500, 600);
			deleteDialog.setVisible(true);
		} else if(e.getSource() == this.buttonRefresh) {
			this.refresh();
		}
	}
	
	public class TorderDeleteDialog extends JDialog implements ActionListener {
		private TorderDeleteAction deleteAction = null;
		private TransportOrder transportOrder = null;
		
		private JPanel panelBody = null;
		
		private JLabel labelText = null;
		
		private JPanel panelMain = null;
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
		
		private JButton buttonYes = null;
		private JButton buttonNo = null;
		
		private void init() {
			this.panelBody = (JPanel)this.getContentPane();
			this.panelBody.setLayout(new BorderLayout());
			
			this.labelText = new JLabel("以下为要删除运输订单信息，请确认是否删除！");
			this.labelText.setFont(new Font("行楷", Font.BOLD, 20));
			this.panelBody.add(this.labelText, BorderLayout.NORTH);
			
			this.panelMain = new JPanel(new GridBagLayout());
			
			GridBagConstraints constraints = new GridBagConstraints();
			constraints.anchor = GridBagConstraints.EAST;
			
			this.labelOrderId = new JLabel("订 单 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 0;
			this.panelMain.add(this.labelOrderId, constraints);
			this.tfOrderId = new JTextField(this.transportOrder.getOrderId(), 24);
			this.tfOrderId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 0;
			this.panelMain.add(this.tfOrderId, constraints);
			
			this.labelOrderStartLocation = new JLabel("起 始 地 ：");
			constraints.gridx = 0;
			constraints.gridy = 1;
			this.panelMain.add(this.labelOrderStartLocation, constraints);
			this.tfOrderStartLocation = new JTextField(this.transportOrder.getOrderStartLocation(), 24);
			this.tfOrderStartLocation.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 1;
			this.panelMain.add(this.tfOrderStartLocation, constraints);
			
			this.labelOrderDestination = new JLabel("目 的 地 ：");
			constraints.gridx = 0;
			constraints.gridy = 2;
			this.panelMain.add(this.labelOrderDestination, constraints);
			this.tfOrderDestination = new JTextField(this.transportOrder.getOrderDestination(), 24);
			this.tfOrderDestination.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 2;
			this.panelMain.add(this.tfOrderDestination, constraints);
			
			this.labelOrderTransportTime = new JLabel("运 输 开 始 时 间 ：");
			constraints.gridx = 0;
			constraints.gridy = 3;
			this.panelMain.add(this.labelOrderTransportTime, constraints);
			this.tfOrderTransportTime = new JTextField(this.transportOrder.getOrderTransportTime(), 24);
			this.tfOrderTransportTime.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 3;
			this.panelMain.add(this.tfOrderTransportTime, constraints);
			
			this.labelOrderTransportProgress = new JLabel("运 输 进 度 ：");
			constraints.gridx = 0;
			constraints.gridy = 4;
			this.panelMain.add(this.labelOrderTransportProgress, constraints);
			this.tfOrderTransportProgress = new JTextField(this.transportOrder.getOrderTransportProgress(), 24);
			this.tfOrderTransportProgress.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 4;
			this.panelMain.add(this.tfOrderTransportProgress, constraints);
			
			this.labelOrderTransportCost = new JLabel("运 输 成 本 ：");
			constraints.gridx = 0;
			constraints.gridy = 5;
			this.panelBody.add(this.labelOrderTransportCost, constraints);
			this.tfOrderTransportCost = new JTextField(this.transportOrder.getOrderTransportCost(), 24);
			this.tfOrderTransportCost.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 5;
			this.panelMain.add(this.tfOrderTransportCost, constraints);
			
			this.labelOrderStatus = new JLabel("订 单 状 态 ：");
			constraints.gridx = 0;
			constraints.gridy = 6;
			this.panelBody.add(this.labelOrderStatus, constraints);
			this.tfOrderStatus = new JTextField(this.transportOrder.getOrderStatus(), 24);
			this.tfOrderStatus.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 6;
			this.panelMain.add(this.tfOrderStatus, constraints);
			
			JPanel panelButton = new JPanel();
			this.buttonYes = new JButton("确认");
			this.buttonYes.addActionListener(this);
			this.buttonNo = new JButton("取消");
			this.buttonNo.addActionListener(this);
			panelButton.add(this.buttonYes);
			panelButton.add(this.buttonNo);
			constraints.gridy = 5;
			this.panelMain.add(panelButton, constraints);
			
			this.panelBody.add(this.panelMain, BorderLayout.CENTER);
			
			this.setTitle("删除种植计划信息界面");
		}
		
		public TorderDeleteDialog() {
			// TODO Auto-generated constructor stub
		}
		public TorderDeleteDialog(String orderId, TorderDeleteAction deleteAction) {
			this.deleteAction = deleteAction;
			this.transportOrder = new TorderDAOImpl().findTorder(orderId);
			this.init();
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == this.buttonYes) {
				String orderId = this.tfOrderId.getText();
				if(new TorderDAOImpl().removeTorder(orderId)) {
					JOptionPane.showMessageDialog(this, "删除成功");
					this.deleteAction.refresh();
					this.dispose();
				} else {
					JOptionPane.showMessageDialog(this, "删除失败");
				}
			} else if(e.getSource() == this.buttonNo) {
				this.dispose();
			}
		}
	}
}
