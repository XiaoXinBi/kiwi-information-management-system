package com.km.framework.control.action.org;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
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
import com.km.framework.model.dao.impl.AorDAOImpl;
import com.km.framework.model.entity.Aor;

public class AorModifyAction implements Action, ActionListener {
	private Aor aor = null;
	
	private JPanel panelBody = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private JButton buttonModify = null;
	private JButton buttonRefresh = null;
	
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
	
	private void refresh() {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(new Aor());
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.tableTitle.add("农事操作记录编号");
		this.tableTitle.add("农事操作");
		this.tableTitle.add("农事操作时间");
		this.tableTitle.add("操作效果评估");
		this.tableTitle.add("操作记录状态");
		this.tableModel = new DefaultTableModel(this.getTableData(new Aor()), this.tableTitle);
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
			String aorId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
			AorModifyDialog modifyDialog = new AorModifyDialog(aorId, this);
			modifyDialog.setBounds(1000, 500, 750, 900);
			modifyDialog.setVisible(true);
		} else if(e.getSource() == this.buttonRefresh) {
			this.refresh();
		}
	}

	public class AorModifyDialog extends JDialog implements ActionListener {
		private AorModifyAction modifyAction = null;
		private Aor aor = null;
		
		private JPanel panelBody = null;
		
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
		
		private JButton buttonSave = null;
		private JButton buttonBack = null;
		
		private void init() {
			this.panelBody = (JPanel)this.getContentPane();
			this.panelBody.setLayout(new GridBagLayout());
			
			GridBagConstraints constraints = new GridBagConstraints();
			constraints.anchor = GridBagConstraints.EAST;
			
			this.labelAorId = new JLabel("农 事 操 作 记 录 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 0;
			this.panelBody.add(this.labelAorId, constraints);
			this.tfAorId = new JTextField(this.aor.getAorId(), 24);
			this.tfAorId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 0;
			this.panelBody.add(this.tfAorId, constraints);
			
			this.labelAorOperation = new JLabel("农 事 操 作 ：");
			constraints.gridx = 0;
			constraints.gridy = 1;
			this.panelBody.add(this.labelAorOperation, constraints);
			this.tfAorOperation = new JTextField(this.aor.getAorOperation(), 24);
			constraints.gridx = 1;
			constraints.gridy = 1;
			this.panelBody.add(this.tfAorOperation, constraints);
			
			this.labelAorOperationTime = new JLabel("农 事 操 作 时 间 ：");
			constraints.gridx = 0;
			constraints.gridy = 2;
			this.panelBody.add(this.labelAorOperationTime, constraints);
			String timeStr = this.aor.getAorOperationTime();
			if (timeStr == null) timeStr = "";
			this.tfAorOperationTime = new JTextField(timeStr, 24);
			constraints.gridx = 1;
			constraints.gridy = 2;
			this.panelBody.add(this.tfAorOperationTime, constraints);
			
			this.labelAorOperationEvaluation = new JLabel("操 作 效 果 评 估 ：");
			constraints.gridx = 0;
			constraints.gridy = 3;
			this.panelBody.add(this.labelAorOperationEvaluation, constraints);
			this.tfAorOperationEvaluation = new JTextField(this.aor.getAorOperationEvaluation(), 24);
			constraints.gridx = 1;
			constraints.gridy = 3;
			this.panelBody.add(this.tfAorOperationEvaluation, constraints);
			
			this.labelAorStatus = new JLabel("操 作 记 录 状 态 ：");
			constraints.gridx = 0;
			constraints.gridy = 4;
			this.panelBody.add(this.labelAorStatus, constraints);
			this.tfAorStatus = new JTextField(this.aor.getAorStatus(), 24);
			constraints.gridx = 1;
			constraints.gridy = 4;
			this.panelBody.add(this.tfAorStatus, constraints);
			
			JPanel panelButton = new JPanel();
			this.buttonSave = new JButton("保存");
			this.buttonSave.addActionListener(this);
			this.buttonBack = new JButton("复原");
			this.buttonBack.addActionListener(this);
			panelButton.add(this.buttonSave);
			panelButton.add(this.buttonBack);
			constraints.gridy = 5;
			this.panelBody.add(panelButton, constraints);
			
			this.setTitle("修改农事操作记录界面");
		}
		
		public AorModifyDialog() {
			// TODO Auto-generated constructor stub
		}
		public AorModifyDialog(String aorId, AorModifyAction modifyAction) {
			this.modifyAction = modifyAction;
			this.aor = new AorDAOImpl().findAor(aorId);
			this.init();
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == this.buttonSave) {
				String aorId = this.tfAorId.getText();
				String aorOperation = this.tfAorOperation.getText();
				String aorOperationTime = this.tfAorOperationTime.getText();
				String aorOperationEvaluation = this.tfAorOperationEvaluation.getText();
				String aorStatus = this.tfAorStatus.getText();
				this.aor = new Aor(aorId, aorOperation, aorOperationTime, aorOperationEvaluation, aorStatus);
				if(new AorDAOImpl().modifyAor(aor)) {
					JOptionPane.showMessageDialog(this, "保存成功");
					this.modifyAction.refresh();
				} else {
					JOptionPane.showMessageDialog(this, "保存失败");
				}
			} else if(e.getSource() == this.buttonBack) {
				this.tfAorId.setText(this.aor.getAorId());
				this.tfAorOperation.setText(this.aor.getAorOperation());
				this.tfAorOperationTime.setText(this.aor.getAorOperationTime());
				this.tfAorOperationEvaluation.setText(this.aor.getAorOperationEvaluation());
				this.tfAorStatus.setText(this.aor.getAorStatus());
				this.buttonSave.doClick();
			}
		}
	}
}
