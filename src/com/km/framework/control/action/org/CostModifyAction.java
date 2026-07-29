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
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.km.framework.control.action.Action;
import com.km.framework.model.dao.impl.CostAccountingDAOImpl;
import com.km.framework.model.entity.CostAccounting;

public class CostModifyAction implements Action, ActionListener {
	private CostAccounting costAccounting = null;
	
	private JPanel panelBody = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private JButton buttonModify = null;
	private JButton buttonRefresh = null;
	
	private Vector<Vector<Object>> getTableData(CostAccounting costAccounting) {
		this.costAccounting = costAccounting;
		Vector<Vector<Object>> temp = new Vector<>();
		List<CostAccounting> list = new CostAccountingDAOImpl().findCostAccounting(this.costAccounting);
		for (CostAccounting accounting : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(accounting.getIdCostRecord());
			temp2.add(accounting.getLinkId());
			temp2.add(accounting.getCostBudget());
			temp.add(temp2);
		}
		return temp;
	}
	
	private void refresh() {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(new CostAccounting());
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.tableTitle.add("成本记录编号");
		this.tableTitle.add("各环节实际成本编号");
		this.tableTitle.add("预算");
		this.tableModel = new DefaultTableModel(this.getTableData(new CostAccounting()), this.tableTitle);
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
				JOptionPane.showMessageDialog(this.panelBody, "只能修改一条成本核算记录！");
				return;
			}
			String id = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
			CostAccountingModifyDialog modifyDialog = new CostAccountingModifyDialog(id, this);
			modifyDialog.setBounds(1000, 500, 500, 600);
			modifyDialog.setVisible(true);
		} else if(e.getSource() == this.buttonRefresh) {
			this.refresh();
		}
	}

	public class CostAccountingModifyDialog extends JDialog implements ActionListener {
		private CostModifyAction modifyAction = null;
		private CostAccounting costAccounting = null;
		
		private JPanel panelBody = null;
		
		private JLabel labelIdRecord = null;
		private JTextField tfRecordId = null;
		private JLabel labelRcost = null;
		private JTextField tfRcost = null;
		private JLabel labelBudget = null;
		private JTextArea areaBudget = null;
		
		private JButton buttonSave = null;
		private JButton buttonBack = null;
		
		private void init() {
			this.panelBody = (JPanel)this.getContentPane();
			this.panelBody.setLayout(new GridBagLayout());
			
			GridBagConstraints constraints = new GridBagConstraints();
			constraints.anchor = GridBagConstraints.EAST;
			
			this.labelIdRecord = new JLabel("成 本 记 录 编 号：");
			constraints.gridx = 0;
			constraints.gridy = 0;
			this.panelBody.add(this.labelIdRecord, constraints);
			this.tfRecordId = new JTextField(this.costAccounting.getIdCostRecord(), 16);
			this.tfRecordId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 0;
			this.panelBody.add(this.tfRecordId, constraints);
			
			this.labelRcost = new JLabel("各环节实际成本编号：");
			constraints.gridx = 0;
			constraints.gridy = 1;
			this.panelBody.add(this.labelRcost, constraints);
			this.tfRcost = new JTextField(this.costAccounting.getLinkId(), 16);
			constraints.gridx = 1;
			constraints.gridy = 1;
			this.panelBody.add(this.tfRcost, constraints);
			
			this.labelBudget = new JLabel("预                  算：");
			constraints.gridx = 0;
			constraints.gridy = 2;
			this.panelBody.add(this.labelBudget, constraints);
			this.areaBudget = new JTextArea(this.costAccounting.getCostBudget(), 10, 16);
			JScrollPane scrollPane = new JScrollPane(this.areaBudget);
			constraints.gridx = 1;
			constraints.gridy = 2;
			this.panelBody.add(scrollPane, constraints);
			
			JPanel panelButton = new JPanel();
			this.buttonSave = new JButton("保存");
			this.buttonSave.addActionListener(this);
			this.buttonBack = new JButton("复原");
			this.buttonBack.addActionListener(this);
			panelButton.add(this.buttonSave);
			panelButton.add(this.buttonBack);
			constraints.gridy = 3;
			this.panelBody.add(panelButton, constraints);
			
			this.setTitle("修改成本核算记录界面");
		}
		
		public CostAccountingModifyDialog() {
			// TODO Auto-generated constructor stub
		}
		public CostAccountingModifyDialog(String costRecordId, CostModifyAction modifyAction) {
			this.modifyAction = modifyAction;
			this.costAccounting = new CostAccountingDAOImpl().findCostAccounting(costRecordId);
			this.init();
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == this.buttonSave) {
				String idCostRecord = this.tfRecordId.getText();
				String linkId = this.tfRcost.getText();
				String costBudget = this.areaBudget.getText();
				CostAccounting accounting = new CostAccounting(idCostRecord, linkId, costBudget);
				if(new CostAccountingDAOImpl().modifyCostAccounting(accounting)) {
					JOptionPane.showMessageDialog(this, "保存成功");
					this.modifyAction.refresh();
				} else {
					JOptionPane.showMessageDialog(this, "保存失败");
				}
			} else if(e.getSource() == this.buttonBack) {
				this.tfRcost.setText(this.costAccounting.getLinkId());
				this.areaBudget.setText(this.costAccounting.getCostBudget());
			}
		}
	}
}