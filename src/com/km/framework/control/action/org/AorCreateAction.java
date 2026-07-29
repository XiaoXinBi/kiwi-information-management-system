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
import com.km.framework.model.dao.impl.AorDAOImpl;
import com.km.framework.model.entity.Aor;

public class AorCreateAction implements Action, ActionListener {
	private JPanel panelBody = null;
	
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
		
		this.labelAorId = new JLabel("农 事 操 作 记 录 编 号 ：");
		this.labelAorId.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 0;
		this.panelMain.add(this.labelAorId, constraints);

		this.tfAorId = new JTextField(45);
		this.tfAorId.setFont(TEXT_FONT);
		this.tfAorId.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 0;
		this.panelMain.add(this.tfAorId, constraints);
		
		this.labelAorOperation = new JLabel("农 事 操 作 ：");
		this.labelAorOperation.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 1;
		this.panelMain.add(this.labelAorOperation, constraints);

		this.tfAorOperation = new JTextField(45);
		this.tfAorOperation.setFont(TEXT_FONT);
		this.tfAorOperation.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 1;
		this.panelMain.add(this.tfAorOperation, constraints);
		
		this.labelAorOperationTime = new JLabel("农 事 操 作 时 间 ：");
		this.labelAorOperationTime.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 2;
		this.panelMain.add(this.labelAorOperationTime, constraints);

		this.tfAorOperationTime = new JTextField(45);
		this.tfAorOperationTime.setFont(TEXT_FONT);
		this.tfAorOperationTime.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 2;
		this.panelMain.add(this.tfAorOperationTime, constraints);
		
		this.labelAorOperationEvaluation = new JLabel("操 作 效 果 评 估 ：");
		this.labelAorOperationEvaluation.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 3;
		this.panelMain.add(this.labelAorOperationEvaluation, constraints);

		this.tfAorOperationEvaluation = new JTextField(45);
		this.tfAorOperationEvaluation.setFont(TEXT_FONT);
		this.tfAorOperationEvaluation.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 3;
		this.panelMain.add(this.tfAorOperationEvaluation, constraints);
		
		this.labelAorStatus = new JLabel("操 作 记 录 状 态 ：");
		this.labelAorStatus.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 4;
		this.panelMain.add(this.labelAorStatus, constraints);

		this.tfAorStatus = new JTextField(45);
		this.tfAorStatus.setFont(TEXT_FONT);
		this.tfAorStatus.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 4;
		this.panelMain.add(this.tfAorStatus, constraints);
		
		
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
			String aorId = this.tfAorId.getText();
			String aorOperation = this.tfAorOperation.getText();
			String aorOperationTime = this.tfAorOperationTime.getText();
			String aorOperationEvaluation = this.tfAorOperationEvaluation.getText();
			String aorStatus = this.tfAorStatus.getText();
			Aor aor = new Aor(aorId, aorOperation, aorOperationTime, aorOperationEvaluation, aorStatus);
			
			if(aorId == null || aorId.length() <= 0) {
				JOptionPane.showMessageDialog(this.panelBody, "农事操作记录编号不能为空！");
				return;
			}
			
			if(new AorDAOImpl().addAor(aor)) {
				JOptionPane.showMessageDialog(this.panelBody, "农事操作记录新增成功！");
				resetFields();
			}
		} else if(e.getSource() == this.buttonReset) {
			resetFields();
		}
	}

	private void resetFields() {
		this.tfAorId.setText("");
		this.tfAorOperation.setText("");
		this.tfAorOperationTime.setText("");
		this.tfAorOperationEvaluation.setText("");
		this.tfAorStatus.setText("");
	}
}