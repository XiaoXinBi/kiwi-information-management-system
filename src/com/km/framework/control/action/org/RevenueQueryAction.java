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
import com.km.framework.model.dao.impl.RevenueSettlementDAOImpl;
import com.km.framework.model.entity.RevenueSettlement;

public class RevenueQueryAction implements ActionListener, Action {
	private RevenueSettlement revenueSettlement = null;
	
	private JPanel panelBody = null;
	
	private JPanel panelQuery = null;
	private JLabel labelIdRevenue = null;
	private JTextField tfRevenueId = null;
	private JButton buttonQuery = null;
	private JButton buttonClear = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private Vector<Vector<Object>> getTableData(RevenueSettlement revenueSettlement) {
		this.revenueSettlement = revenueSettlement;
		Vector<Vector<Object>> temp = new Vector<>();
		List<RevenueSettlement> list = new RevenueSettlementDAOImpl().findRevenueSettlement(this.revenueSettlement);
		for (RevenueSettlement revenue : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(revenue.getIdRevenueSettlement());
			temp2.add(revenue.getOrderId());
			temp2.add(revenue.getRevenueAmount());
			temp2.add(revenue.getRevenueRecordStatus());
			temp.add(temp2);
		}
		return temp;
	}
	
	private void refresh(RevenueSettlement revenueSettlement) {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(revenueSettlement);
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelQuery = new JPanel(new GridLayout(1, 3));
		
		JPanel panelId = new JPanel();
		this.labelIdRevenue = new JLabel("½áËã±àºÅ£º");
		this.tfRevenueId = new JTextField(8);
		panelId.add(this.labelIdRevenue);
		panelId.add(this.tfRevenueId);
		this.panelQuery.add(panelId);
		
		JPanel panelButton = new JPanel();
		this.buttonQuery = new JButton("²éÑ¯");
		this.buttonQuery.addActionListener(this);
		this.buttonClear = new JButton("Çå¿Õ");
		this.buttonClear.addActionListener(this);
		panelButton.add(this.buttonQuery);
		panelButton.add(this.buttonClear);
		this.panelQuery.add(panelButton);
		
		this.panelBody.add(this.panelQuery, BorderLayout.NORTH);
		
		this.tableTitle.add("½áËã±àºÅ");
		this.tableTitle.add("¶©µ¥±àºÅ");
		this.tableTitle.add("½áËã½ð¶î");
		this.tableTitle.add("¼ÇÂ¼×´Ì¬");
		this.tableModel = new DefaultTableModel(this.getTableData(new RevenueSettlement()), this.tableTitle);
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
			String idRevenue = this.tfRevenueId.getText();
			RevenueSettlement revenue = new RevenueSettlement();
			revenue.setIdRevenueSettlement(idRevenue);
			this.refresh(revenue);
		} else if(e.getSource() == this.buttonClear) {
			this.tfRevenueId.setText("");
		}
	}
	
}