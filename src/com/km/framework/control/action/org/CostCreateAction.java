package com.km.framework.control.action.org;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.km.framework.control.action.Action;
import com.km.framework.model.dao.impl.CostAccountingDAOImpl;
import com.km.framework.model.entity.CostAccounting;

public class CostCreateAction implements Action, ActionListener {
	private JPanel panelBody = null;
	
	private JPanel panelMain = null;
	private JLabel labelIdRecord = null;    
	private JTextField tfRecordId = null;  
	private JLabel labelRcost = null;      
	private JTextField tfRcost = null;      
	private JLabel labelBudget = null;      
	private JTextField tfBudget = null;     
	
	private JButton buttonInsert = null;
	private JButton buttonReset = null;

	private final Font LABEL_FONT = new Font("微软雅黑", Font.BOLD, 14);
	private final Font TEXT_FONT = new Font("微软雅黑", Font.BOLD, 14);
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelMain = new JPanel(new GridBagLayout());
		this.panelMain.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 30, 20, 30));
		this.panelBody.add(this.panelMain, BorderLayout.CENTER);
		
		GridBagConstraints constraints = new GridBagConstraints();
		constraints.anchor = GridBagConstraints.EAST;
		constraints.insets = new Insets(10, 10, 10, 10);
		
		this.labelIdRecord = new JLabel("成 本 记   录 编 号   ：");
		this.labelIdRecord.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 0;
		this.panelMain.add(this.labelIdRecord, constraints);

		this.tfRecordId = new JTextField(45);
		this.tfRecordId.setFont(TEXT_FONT);
		this.tfRecordId.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 0;
		this.panelMain.add(this.tfRecordId, constraints);
		
		this.labelRcost = new JLabel("各环节实际成本编号：");
		this.labelRcost.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 1;
		this.panelMain.add(this.labelRcost, constraints);

		this.tfRcost = new JTextField(45);
		this.tfRcost.setFont(TEXT_FONT);
		this.tfRcost.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 1;
		this.panelMain.add(this.tfRcost, constraints);

		this.labelBudget = new JLabel("预                        算：");
		this.labelBudget.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 2;
		this.panelMain.add(this.labelBudget, constraints);

		this.tfBudget = new JTextField(45);
		this.tfBudget.setFont(TEXT_FONT);
		this.tfBudget.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 2;
		this.panelMain.add(this.tfBudget, constraints);
		
		
		JPanel panelButton1 = new JPanel();
		panelButton1.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 0, 20, 0));

		this.buttonInsert = new JButton("新    增");
		this.buttonInsert.setFont(new Font("微软雅黑", Font.PLAIN, 14));
		this.buttonInsert.setPreferredSize(new Dimension(110, 40));
		this.buttonInsert.addActionListener(this);

		this.buttonReset = new JButton("重    置");
		this.buttonReset.setFont(new Font("微软雅黑", Font.PLAIN, 14));
		this.buttonReset.setPreferredSize(new Dimension(110, 40));
		this.buttonReset.addActionListener(this);

		panelButton1.add(this.buttonInsert);
		panelButton1.add(this.buttonReset);
		this.panelBody.add(panelButton1, BorderLayout.SOUTH);
	}
	
	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		this.init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == this.buttonInsert) {
			String recordId = this.tfRecordId.getText();
			String rcost = this.tfRcost.getText();
			String budget = this.tfBudget.getText();
			
			if(recordId == null || recordId.length() <= 0 || rcost == null || rcost.length() <=0 || budget == null || budget.length() <= 0) {
				JOptionPane.showMessageDialog(this.panelBody, "成本记录编号/各环节实际成本编号/预算不能为空！");
				return;
			}
			
			if(new CostAccountingDAOImpl().addCostAccounting(new CostAccounting(recordId, rcost, budget))) {
				JOptionPane.showMessageDialog(this.panelBody, "成本核算记录新增成功！");
				resetFields();
			}
		} else if(e.getSource() == this.buttonReset) {
			resetFields();
		}
	}

	private void resetFields() {
		this.tfRecordId.setText("");
		this.tfRcost.setText("");
		this.tfBudget.setText("");
	}
}