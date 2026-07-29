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
import com.km.framework.model.dao.impl.AorDAOImpl;
import com.km.framework.model.entity.Aor;

public class AorQueryAction implements ActionListener, Action {
	private Aor aor = null;
	
	private JPanel panelBody = null;
	
	private JPanel panelQuery = null;
	private JLabel labelAorId = null;
	private JTextField tfAorId = null;
	private JLabel labelAorOperation = null;
	private JTextField tfAorOperation = null;
	private JLabel labelAorOperationTime = null;
	private JTextField tfAorOperationTime = null;
	private JLabel labelAorOperationEvaluation = null;
	private JTextField tfAorOperationEvaluation = null;
	private JLabel labelAorStatus = null;
	private JTextField tfAorStatus = null;
	private JButton buttonQuery = null;
	private JButton buttonClear = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private Vector<Vector<Object>> getTableData(Aor aor) {
		this.aor = aor;
		Vector<Vector<Object>> temp = new Vector<>();
		List<Aor> list = new AorDAOImpl().findAor(this.aor);
		for (Aor aor2 : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(aor2.getAorId());
			temp2.add(aor2.getAorOperation());
			temp2.add(aor2.getAorOperationTime());
			temp2.add(aor2.getAorOperationEvaluation());
			temp2.add(aor2.getAorStatus());
			temp.add(temp2);
		}
		return temp;
	}
	
	private void refresh(Aor aor) {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(aor);
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelQuery = new JPanel(new GridLayout(1, 6));
		
		JPanel panelAorId = new JPanel();
		this.labelAorId = new JLabel("农 事 操 作 记 录 编 号 ：");
		this.tfAorId = new JTextField(8);
		panelAorId.add(this.labelAorId);
		panelAorId.add(this.tfAorId);
		this.panelQuery.add(panelAorId);
		
		JPanel panelAorOperation = new JPanel();
		this.labelAorOperation = new JLabel("农 事 操 作 ：");
		this.tfAorOperation = new JTextField(8);
		panelAorOperation.add(this.labelAorOperation);
		panelAorOperation.add(this.tfAorOperation);
		this.panelQuery.add(panelAorOperation);
		
		JPanel panelAorOperationTime = new JPanel();
		this.labelAorOperationTime = new JLabel("农 事 操 作 时 间 ：");
		this.tfAorOperationTime = new JTextField(8);
		panelAorOperationTime.add(this.labelAorOperationTime);
		panelAorOperationTime.add(this.tfAorOperationTime);
		this.panelQuery.add(panelAorOperationTime);
		
		JPanel panelAorOperationEvaluation  = new JPanel();
		this.labelAorOperationEvaluation  = new JLabel("操 作 效 果 评 估 ：");
		this.tfAorOperationEvaluation  = new JTextField(8);
		panelAorOperationEvaluation.add(this.labelAorOperationEvaluation);
		panelAorOperationEvaluation.add(this.tfAorOperationEvaluation);
		this.panelQuery.add(panelAorOperationEvaluation);
		
		JPanel panelAorStatus = new JPanel();
		this.labelAorStatus = new JLabel("操 作 记 录 状 态 ：");
		this.tfAorStatus = new JTextField(8);
		panelAorStatus.add(this.labelAorStatus);
		panelAorStatus.add(this.tfAorStatus);
		this.panelQuery.add(panelAorStatus);
		
		JPanel panelButton = new JPanel();
		this.buttonQuery = new JButton("查询");
		this.buttonQuery.addActionListener(this);
		this.buttonClear = new JButton("清空");
		this.buttonClear.addActionListener(this);
		panelButton.add(this.buttonQuery);
		panelButton.add(this.buttonClear);
		this.panelQuery.add(panelButton);
		
		this.panelBody.add(this.panelQuery, BorderLayout.NORTH);
		
		this.tableTitle.add("农事操作记录编号");
		this.tableTitle.add("农事操作");
		this.tableTitle.add("农事操作时间");
		this.tableTitle.add("操作效果评估");
		this.tableTitle.add("操作记录状态");
		this.tableData = this.getTableData(new Aor());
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
			String aorId = this.tfAorId.getText();
			String aorOperation = this.tfAorOperation.getText();
			String aorOperationTime = this.tfAorOperationTime.getText();
			String aorOperationEvaluation = this.tfAorOperationEvaluation.getText();
			String aorStatus = this.tfAorStatus.getText();
			this.refresh(new Aor(aorId, aorOperation, aorOperationTime, aorOperationEvaluation, aorStatus));
		} else if(e.getSource() == this.buttonClear) {
			this.tfAorId.setText("");
			this.tfAorOperation.setText("");
			this.tfAorOperationTime.setText("");
			this.tfAorOperationEvaluation.setText("");
			this.tfAorStatus.setText("");
		}
	}
	
}
