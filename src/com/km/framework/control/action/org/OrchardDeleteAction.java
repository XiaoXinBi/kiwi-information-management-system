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
import com.km.framework.model.dao.impl.OrchardDAOImpl;
import com.km.framework.model.entity.SpecialOrchard;

public class OrchardDeleteAction implements Action, ActionListener {
	private SpecialOrchard specialOrchard = null;
	
	private JPanel panelBody = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private JButton buttonRemove = null;
	private JButton buttonRefresh = null;
	
	private Vector<Vector<Object>> getTableData(SpecialOrchard specialOrchard) {
		this.specialOrchard = specialOrchard;
		Vector<Vector<Object>> temp = new Vector<>();
		List<SpecialOrchard> list = new OrchardDAOImpl().findOrchard(this.specialOrchard);
		for (SpecialOrchard specialOrchard2 : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(specialOrchard2.getOrchard().getOrchardId());
			temp2.add(specialOrchard2.getOrchard().getOrchardLocation());
			temp2.add(specialOrchard2.getLand().getLandId());
			temp2.add(specialOrchard2.getLand().getLandArea());
			temp2.add(specialOrchard2.getLand().getLandLocation());
			temp2.add(specialOrchard2.getLand().getLandSoil());
			temp2.add(specialOrchard2.getPlantingRecord().getPlantingRecordDate());
			temp2.add(specialOrchard2.getKiwifruit().getKiwifruitVariety());
			temp2.add(specialOrchard2.getLand().getLandStatus());
			temp.add(temp2);
		}
		return temp;
	}
	
	private void refresh() {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(new SpecialOrchard());
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.tableTitle.add("果园编号");
		this.tableTitle.add("果园地理位置");
		this.tableTitle.add("果园地块编号");
		this.tableTitle.add("果园地块面积");
		this.tableTitle.add("果园地块地理位置");
		this.tableTitle.add("果园地块土壤类型");
		this.tableTitle.add("种植时间");
		this.tableTitle.add("种植品种");
		this.tableTitle.add("果园地块状态");
		this.tableModel = new DefaultTableModel(this.getTableData(new SpecialOrchard()), this.tableTitle);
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
			String orchardId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
			String landId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 2).toString();
			String plantingRecordDate = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 6).toString();
			String kiwifruitVariety = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 7).toString();
			OrchardDeleteDialog deleteDialog = new OrchardDeleteDialog(orchardId, landId, plantingRecordDate, kiwifruitVariety, this);
			deleteDialog.setBounds(1000, 500, 500, 600);
			deleteDialog.setVisible(true);
		} else if(e.getSource() == this.buttonRefresh) {
			this.refresh();
		}
	}
	
	public class OrchardDeleteDialog extends JDialog implements ActionListener {
		private OrchardDeleteAction deleteAction = null;
		private SpecialOrchard specialOrchard = null;
		
		private JPanel panelBody = null;
		
		private JLabel labelText = null;
		
		private JPanel panelMain = null;
		private JLabel labelOrchardId = null;
		private JTextField tfOrchardId = null;
		private JLabel labelOrchardLocation = null;
		private JTextField tfOrchardLocation = null;
		private JLabel labelLandId = null;
		private JTextField tfLandId = null;
		private JLabel labelLandArea = null;
		private JTextField tfLandArea = null;
		private JLabel labelLandLocation = null;
		private JTextField tfLandLocation = null;
		private JLabel labelLandSoil = null;
		private JTextField tfLandSoil = null;
		private JLabel labelPlantingRecordDate = null;
		private JTextField tfPlantingRecordDate = null;
		private JLabel labelKiwifruitVariety = null;
		private JTextField tfKiwifruitVariety = null;
		private JLabel labelLandStatus = null;
		private JTextField tfLandStatus = null;
		
		private JButton buttonYes = null;
		private JButton buttonNo = null;
		
		private void init() {
			this.panelBody = (JPanel)this.getContentPane();
			this.panelBody.setLayout(new BorderLayout());
			
			this.labelText = new JLabel("以下为要删除果园地块信息，请确认是否删除！");
			this.labelText.setFont(new Font("行楷", Font.BOLD, 20));
			this.panelBody.add(this.labelText, BorderLayout.NORTH);
			
			this.panelMain = new JPanel(new GridBagLayout());
			
			GridBagConstraints constraints = new GridBagConstraints();
			constraints.anchor = GridBagConstraints.EAST;
			
			this.labelOrchardId = new JLabel("果 园 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 0;
			this.panelMain.add(this.labelOrchardId, constraints);
			this.tfOrchardId = new JTextField(this.specialOrchard.getOrchard().getOrchardId(), 24);
			this.tfOrchardId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 0;
			this.panelMain.add(this.tfOrchardId, constraints);
			
			this.labelOrchardLocation = new JLabel("果 园 地 理 位 置 ：");
			constraints.gridx = 0;
			constraints.gridy = 1;
			this.panelMain.add(this.labelOrchardLocation, constraints);
			this.tfOrchardLocation = new JTextField(this.specialOrchard.getOrchard().getOrchardLocation(), 24);
			this.tfOrchardLocation.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 1;
			this.panelMain.add(this.tfOrchardLocation, constraints);
			
			this.labelLandId = new JLabel("果 园 地 块 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 2;
			this.panelMain.add(this.labelLandId, constraints);
			this.tfLandId = new JTextField(this.specialOrchard.getLand().getLandId(), 24);
			this.tfLandId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 2;
			this.panelMain.add(this.tfLandId, constraints);
			
			this.labelLandArea = new JLabel("果 园 地 块 面 积 ：");
			constraints.gridx = 0;
			constraints.gridy = 3;
			this.panelMain.add(this.labelLandArea, constraints);
			this.tfLandArea = new JTextField(this.specialOrchard.getLand().getLandArea(), 24);
			this.tfLandArea.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 3;
			this.panelMain.add(this.tfLandArea, constraints);
			
			this.labelLandLocation = new JLabel("果 园 地 块 地 理 位 置 ：");
			constraints.gridx = 0;
			constraints.gridy = 4;
			this.panelMain.add(this.labelLandLocation, constraints);
			this.tfLandLocation = new JTextField(this.specialOrchard.getLand().getLandLocation(), 24);
			this.tfLandLocation.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 4;
			this.panelMain.add(this.tfLandLocation, constraints);
			
			this.labelLandSoil = new JLabel("果 园 地 块 土 壤 类 型 ：");
			constraints.gridx = 0;
			constraints.gridy = 5;
			this.panelMain.add(this.labelLandSoil, constraints);
			this.tfLandSoil = new JTextField(this.specialOrchard.getLand().getLandSoil(), 24);
			this.tfLandSoil.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 5;
			this.panelMain.add(this.tfLandSoil, constraints);
			
			this.labelPlantingRecordDate = new JLabel("种 植 时 间 ：");
			constraints.gridx = 0;
			constraints.gridy = 6;
			this.panelMain.add(this.labelPlantingRecordDate, constraints);
			this.tfPlantingRecordDate = new JTextField(this.specialOrchard.getPlantingRecord().getPlantingRecordDate(), 24);
			this.tfPlantingRecordDate.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 6;
			this.panelMain.add(this.tfPlantingRecordDate, constraints);
			
			this.labelKiwifruitVariety = new JLabel("种 植 品 种 ：");
			constraints.gridx = 0;
			constraints.gridy = 7;
			this.panelMain.add(this.labelKiwifruitVariety, constraints);
			this.tfKiwifruitVariety = new JTextField(this.specialOrchard.getKiwifruit().getKiwifruitVariety(), 24);
			this.tfKiwifruitVariety.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 7;
			this.panelMain.add(this.tfKiwifruitVariety, constraints);
			
			this.labelLandStatus = new JLabel("果 园 地 块 状 态 ：");
			constraints.gridx = 0;
			constraints.gridy = 8;
			this.panelMain.add(this.labelLandStatus, constraints);
			this.tfLandStatus = new JTextField(this.specialOrchard.getLand().getLandStatus(), 24);
			this.tfLandStatus.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 8;
			this.panelMain.add(this.tfLandStatus, constraints);
			
			JPanel panelButton = new JPanel();
			this.buttonYes = new JButton("确认");
			this.buttonYes.addActionListener(this);
			this.buttonNo = new JButton("取消");
			this.buttonNo.addActionListener(this);
			panelButton.add(this.buttonYes);
			panelButton.add(this.buttonNo);
			constraints.gridy = 9;
			this.panelMain.add(panelButton, constraints);
			
			this.panelBody.add(this.panelMain, BorderLayout.CENTER);
			
			this.setTitle("删除果园地块信息界面");
		}
		
		public OrchardDeleteDialog() {
			// TODO Auto-generated constructor stub
		}
		public OrchardDeleteDialog(String orchardId, String landId, String plantingRecordDate, String kiwifruitVariety, OrchardDeleteAction deleteAction) {
			this.deleteAction = deleteAction;
			this.specialOrchard = new OrchardDAOImpl().findOrchard(orchardId, landId, plantingRecordDate, kiwifruitVariety);
			this.init();
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == this.buttonYes) {
				String landId = this.tfLandId.getText();
				if(new OrchardDAOImpl().removeOrchard(landId)) {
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
