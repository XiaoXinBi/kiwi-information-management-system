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
import com.km.framework.model.dao.impl.CostAccountingDAOImpl;
import com.km.framework.model.entity.CostAccounting;

public class CostQueryAction implements ActionListener, Action {
	private CostAccounting costAccounting = null;
	
	private JPanel panelBody = null;
	
	private JPanel panelQuery = null;
	private JLabel labelIdRecord = null;
	private JTextField tfRecordId = null;
	private JLabel labelRcost = null;
	private JTextField tfRcost = null;
	private JLabel labelBudget = null;
	private JTextField tfBudget = null;
	private JButton buttonQuery = null;
	private JButton buttonClear = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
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
	
	private void refresh(CostAccounting costAccounting) {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(costAccounting);
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelQuery = new JPanel(new GridLayout(1, 5));
		
		JPanel panelId = new JPanel();
		this.labelIdRecord = new JLabel("成本记录编号：");
		this.tfRecordId = new JTextField(8);
		panelId.add(this.labelIdRecord);
		panelId.add(this.tfRecordId);
		this.panelQuery.add(panelId);
		
		JPanel panelName = new JPanel();
		this.labelRcost = new JLabel("实际成本编号：");
		this.tfRcost = new JTextField(8);
		panelName.add(this.labelRcost);
		panelName.add(this.tfRcost);
		this.panelQuery.add(panelName);
		
		JPanel panelMemo = new JPanel();
		this.labelBudget = new JLabel("预算：");
		this.tfBudget = new JTextField(8);
		panelMemo.add(this.labelBudget);
		panelMemo.add(this.tfBudget);
		this.panelQuery.add(panelMemo);
		
		JPanel panelButton = new JPanel();
		this.buttonQuery = new JButton("查询");
		this.buttonQuery.addActionListener(this);
		this.buttonClear = new JButton("清空");
		this.buttonClear.addActionListener(this);
		panelButton.add(this.buttonQuery);
		panelButton.add(this.buttonClear);
		this.panelQuery.add(panelButton);
		
		this.panelBody.add(this.panelQuery, BorderLayout.NORTH);
		
		this.tableTitle.add("成本记录编号");
		this.tableTitle.add("各环节实际成本编号");
		this.tableTitle.add("预算");
		this.tableModel = new DefaultTableModel(this.getTableData(new CostAccounting()), this.tableTitle);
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
			String idCostRecord = this.tfRecordId.getText();
			String linkId = this.tfRcost.getText();
			String costBudget = this.tfBudget.getText();
			this.refresh(new CostAccounting(idCostRecord, linkId, costBudget));
		} else if(e.getSource() == this.buttonClear) {
			this.tfRecordId.setText("");
			this.tfRcost.setText("");
			this.tfBudget.setText("");
		}
	}
	
}