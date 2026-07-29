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
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.km.framework.control.action.Action;
import com.km.framework.model.dao.impl.CostAccountingDAOImpl;
import com.km.framework.model.entity.CostAccounting;

public class CostDeleteAction implements Action, ActionListener {
	private  CostAccounting costAccounting = null;
	
	private JPanel panelBody = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private JButton buttonRemove = null;
	private JButton buttonRefresh = null;
	
	private Vector<Vector<Object>> getTableData(CostAccounting costAccounting) {
		this.costAccounting = costAccounting;
		Vector<Vector<Object>> temp = new Vector<>();
		List<CostAccounting> list = new CostAccountingDAOImpl().findCostAccounting(this.costAccounting);
		for (CostAccounting costAccounting2 : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(costAccounting2.getIdCostRecord());
			temp2.add(costAccounting2.getLinkId());
			temp2.add(costAccounting2.getCostBudget());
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
			String id = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
			CostDeleteDialog deleteDialog = new CostDeleteDialog(id, this);
			deleteDialog.setBounds(1000, 500, 500, 600);
			deleteDialog.setVisible(true);
		} else if(e.getSource() == this.buttonRefresh) {
			this.refresh();
		}
	}
	
	public class CostDeleteDialog extends JDialog implements ActionListener {
		private CostDeleteAction deleteAction = null;
		private CostAccounting costAccounting = null;
		
		private JPanel panelBody = null;
		
		private JLabel labelText = null;
		
		private JPanel panelMain = null;
		private JLabel labelId = null;
		private JTextField tfId = null;
		private JLabel labelName = null;
		private JTextField tfName = null;
		private JLabel labelMemo = null;
		private JTextArea areaMemo = null;
		
		private JButton buttonYes = null;
		private JButton buttonNo = null;
		
		private void init() {
			this.panelBody = (JPanel)this.getContentPane();
			this.panelBody.setLayout(new BorderLayout());
			
			this.labelText = new JLabel("以下为要删除成本核算记录信息，请确认是否删除！");
			this.labelText.setFont(new Font("行楷", Font.BOLD, 20));
			this.panelBody.add(this.labelText, BorderLayout.NORTH);
			
			this.panelMain = new JPanel(new GridBagLayout());
			
			GridBagConstraints constraints = new GridBagConstraints();
			constraints.anchor = GridBagConstraints.EAST;
			
			this.labelId = new JLabel("成 本 记 录 编 号：");
			constraints.gridx = 0;
			constraints.gridy = 0;
			this.panelMain.add(this.labelId, constraints);
			this.tfId = new JTextField(this.costAccounting.getIdCostRecord(), 16);
			this.tfId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 0;
			this.panelMain.add(this.tfId, constraints);
			
			this.labelName = new JLabel("各环节实际成本编号：");
			constraints.gridx = 0;
			constraints.gridy = 1;
			this.panelMain.add(this.labelName, constraints);
			this.tfName = new JTextField(this.costAccounting.getLinkId(), 16);
			this.tfName.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 1;
			this.panelMain.add(this.tfName, constraints);
			
			this.labelMemo = new JLabel("预                  算 ：");
			constraints.gridx = 0;
			constraints.gridy = 2;
			this.panelMain.add(this.labelMemo, constraints);
			this.areaMemo = new JTextArea(this.costAccounting.getCostBudget(), 10, 16);
			this.areaMemo.setEditable(false);
			JScrollPane scrollPane = new JScrollPane(this.areaMemo);
			constraints.gridx = 1;
			constraints.gridy = 2;
			this.panelMain.add(scrollPane, constraints);
			
			JPanel panelButton = new JPanel();
			this.buttonYes = new JButton("确认");
			this.buttonYes.addActionListener(this);
			this.buttonNo = new JButton("取消");
			this.buttonNo.addActionListener(this);
			panelButton.add(this.buttonYes);
			panelButton.add(this.buttonNo);
			constraints.gridy = 3;
			this.panelMain.add(panelButton, constraints);
			
			this.panelBody.add(this.panelMain, BorderLayout.CENTER);
			
			this.setTitle("删除成本核算记录界面");
		}
		
		public CostDeleteDialog() {
			// TODO Auto-generated constructor stub
		}
		public CostDeleteDialog(String idCostRecord, CostDeleteAction deleteAction) {
			this.deleteAction = deleteAction;
			this.costAccounting = new CostAccountingDAOImpl().findCostAccounting(idCostRecord);
			this.init();
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == this.buttonYes) {
				String idCostRecord = this.tfId.getText();
				if(new CostAccountingDAOImpl().removeCostAccounting(idCostRecord)) {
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
