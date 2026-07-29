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
import com.km.framework.model.dao.impl.AorDAOImpl;
import com.km.framework.model.entity.Aor;

public class AorDeleteAction implements Action, ActionListener {
	private Aor aor = null;
	
	private JPanel panelBody = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private JButton buttonRemove = null;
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
			String aorId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
			AorDeleteDialog deleteDialog = new AorDeleteDialog(aorId, this);
			deleteDialog.setBounds(1000, 500, 500, 600);
			deleteDialog.setVisible(true);
		} else if(e.getSource() == this.buttonRefresh) {
			this.refresh();
		}
	}
	
	public class AorDeleteDialog extends JDialog implements ActionListener {
		private AorDeleteAction deleteAction = null;
		private Aor aor = null;
		
		private JPanel panelBody = null;
		
		private JLabel labelText = null;
		
		private JPanel panelMain = null;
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
		
		private JButton buttonYes = null;
		private JButton buttonNo = null;
		
		private void init() {
			this.panelBody = (JPanel)this.getContentPane();
			this.panelBody.setLayout(new BorderLayout());
			
			this.labelText = new JLabel("以下为要删除农事操作记录信息，请确认是否删除！");
			this.labelText.setFont(new Font("行楷", Font.BOLD, 20));
			this.panelBody.add(this.labelText, BorderLayout.NORTH);
			
			this.panelMain = new JPanel(new GridBagLayout());
			
			GridBagConstraints constraints = new GridBagConstraints();
			constraints.anchor = GridBagConstraints.EAST;
			
			this.labelAorId = new JLabel("农 事 操 作 记 录 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 0;
			this.panelMain.add(this.labelAorId, constraints);
			this.tfAorId = new JTextField(this.aor.getAorId(), 24);
			this.tfAorId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 0;
			this.panelMain.add(this.tfAorId, constraints);
			
			this.labelAorOperation = new JLabel("农 事 操 作 ：");
			constraints.gridx = 0;
			constraints.gridy = 1;
			this.panelMain.add(this.labelAorOperation, constraints);
			this.tfAorOperation = new JTextField(this.aor.getAorOperation(), 24);
			this.tfAorOperation.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 1;
			this.panelMain.add(this.tfAorOperation, constraints);
			
			this.labelAorOperationTime = new JLabel("农 事 操 作 时 间 ：");
			constraints.gridx = 0;
			constraints.gridy = 2;
			this.panelMain.add(this.labelAorOperationTime, constraints);
			this.tfAorOperationTime = new JTextField(this.aor.getAorOperationTime(), 24);
			this.tfAorOperationTime.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 2;
			this.panelMain.add(this.tfAorOperationTime, constraints);
			
			this.labelAorOperationEvaluation = new JLabel("操 作 效 果 评 估 ：");
			constraints.gridx = 0;
			constraints.gridy = 3;
			this.panelMain.add(this.labelAorOperationEvaluation, constraints);
			this.tfAorOperationEvaluation = new JTextField(this.aor.getAorOperationEvaluation(), 24);
			this.tfAorOperationEvaluation.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 3;
			this.panelMain.add(this.tfAorOperationEvaluation, constraints);
			
			this.labelAorStatus = new JLabel("操 作 记 录 状 态 ：");
			constraints.gridx = 0;
			constraints.gridy = 4;
			this.panelMain.add(this.labelAorStatus, constraints);
			this.tfAorStatus = new JTextField(this.aor.getAorStatus(), 24);
			this.tfAorStatus.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 4;
			this.panelMain.add(this.tfAorStatus, constraints);
			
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
		
		public AorDeleteDialog() {
			// TODO Auto-generated constructor stub
		}
		public AorDeleteDialog(String aorId, AorDeleteAction deleteAction) {
			this.deleteAction = deleteAction;
			this.aor = new AorDAOImpl().findAor(aorId);
			this.init();
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == this.buttonYes) {
				String aorId = this.tfAorId.getText();
				if(new AorDAOImpl().removeAor(aorId)) {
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
