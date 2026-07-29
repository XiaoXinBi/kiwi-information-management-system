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
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.km.framework.control.action.Action;
import com.km.framework.model.dao.impl.OrchardDAOImpl;
import com.km.framework.model.entity.Land;
import com.km.framework.model.entity.PlantingRecord;
import com.km.framework.model.entity.SpecialOrchard;

public class OrchardModifyAction implements Action, ActionListener {
	private SpecialOrchard specialOrchard = null;
	
	private JPanel panelBody = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private JButton buttonModify = null;
	private JButton buttonRefresh = null;
	
	private Vector<Vector<Object>> getTableData(SpecialOrchard specialOrchard) {
		this.specialOrchard = specialOrchard;
		Vector<Vector<Object>> temp = new Vector<>();
		List<SpecialOrchard> list = new OrchardDAOImpl().findOrchard(this.specialOrchard);
		for (SpecialOrchard specialOrchard2 : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(specialOrchard2.getOrchard().getOrchardId());
			temp2.add(specialOrchard2.getLand().getLandId());
			temp2.add(specialOrchard2.getLand().getLandArea());
			temp2.add(specialOrchard2.getLand().getLandLocation());
			temp2.add(specialOrchard2.getLand().getLandSoil());
			temp2.add(specialOrchard2.getLand().getLandSoilUpadte());
			temp2.add(specialOrchard2.getPlantingRecord().getPlantingRecordId());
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
		this.tableTitle.add("果园地块编号");
		this.tableTitle.add("果园地块面积");
		this.tableTitle.add("果园地块地理位置");
		this.tableTitle.add("果园地块土壤类型");
		this.tableTitle.add("果园地块土壤类型检测更新时间");
		this.tableTitle.add("种植记录编号");
		this.tableTitle.add("种植时间");
		this.tableTitle.add("种植品种");
		this.tableTitle.add("果园地块状态");
		this.tableModel = new DefaultTableModel(this.getTableData(new SpecialOrchard()), this.tableTitle);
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
			String orchardId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
			String landId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 1).toString();
			String plantingRecordDate = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 7).toString();
			String kiwifruitVariety = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 8).toString();
			OrchardModifyDialog modifyDialog = new OrchardModifyDialog(orchardId, landId, plantingRecordDate, kiwifruitVariety, this);
			modifyDialog.setBounds(1000, 500, 750, 900);
			modifyDialog.setVisible(true);
		} else if(e.getSource() == this.buttonRefresh) {
			this.refresh();
		}
	}

	public class OrchardModifyDialog extends JDialog implements ActionListener {
		private OrchardModifyAction modifyAction = null;
		private SpecialOrchard specialOrchard = null;
		
		private JPanel panelBody = null;
		
		private JLabel labelOrchardId = null;
		private JTextField tfOrchardId = null;
		private JLabel labelLandId = null;
		private JTextField tfLandId = null;
		private JLabel labelLandArea = null;
		private JTextField tfLandArea = null;
		private JLabel labelLandLocation = null;
		private JTextField tfLandLocation = null;
		private JLabel labelLandSoil = null;
		private JTextField tfLandSoil = null;
		private JLabel labelLandSoilUpadte = null;
		private JTextField tfLandSoilUpdate = null;
		private JLabel labelPlantingRecordId = null;
		private JTextField tfPlantingRecordId = null;
		private JLabel labelPlantingRecordDate = null;
		private JTextField tfPlantingRecordDate = null;
		private JLabel labelKiwifruitVariety = null;
		private JTextField tfKiwifruitVariety = null;
		private JLabel labelLandStatus = null;
		private JTextField tfLandStatus = null;
		
		private JButton buttonSave = null;
		private JButton buttonBack = null;
		
		private void init() {
			this.panelBody = (JPanel)this.getContentPane();
			this.panelBody.setLayout(new GridBagLayout());
			
			GridBagConstraints constraints = new GridBagConstraints();
			constraints.anchor = GridBagConstraints.EAST;
			
			this.labelOrchardId = new JLabel("果 园 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 0;
			this.panelBody.add(this.labelOrchardId, constraints);
			this.tfOrchardId = new JTextField(this.specialOrchard.getOrchard().getOrchardId(), 24);
			this.tfOrchardId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 0;
			this.panelBody.add(this.tfOrchardId, constraints);
			
			this.labelLandId = new JLabel("果 园 地 块 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 1;
			this.panelBody.add(this.labelLandId, constraints);
			this.tfLandId = new JTextField(this.specialOrchard.getLand().getLandId(), 24);
			this.tfLandId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 1;
			this.panelBody.add(this.tfLandId, constraints);
			
			this.labelLandArea = new JLabel("果 园 地 块 面 积 ：");
			constraints.gridx = 0;
			constraints.gridy = 2;
			this.panelBody.add(this.labelLandArea, constraints);
			this.tfLandArea = new JTextField(this.specialOrchard.getLand().getLandArea(), 24);
			constraints.gridx = 1;
			constraints.gridy = 2;
			this.panelBody.add(this.tfLandArea, constraints);
			
			this.labelLandLocation = new JLabel("果 园 地 块 地 理 位 置 ：");
			constraints.gridx = 0;
			constraints.gridy = 3;
			this.panelBody.add(this.labelLandLocation, constraints);
			this.tfLandLocation = new JTextField(this.specialOrchard.getLand().getLandLocation(), 24);
			constraints.gridx = 1;
			constraints.gridy = 3;
			this.panelBody.add(this.tfLandLocation, constraints);
			
			this.labelLandSoil = new JLabel("果 园 地 块 土 壤 类 型 ：");
			constraints.gridx = 0;
			constraints.gridy = 4;
			this.panelBody.add(this.labelLandSoil, constraints);
			this.tfLandSoil = new JTextField(this.specialOrchard.getLand().getLandSoil(), 24);
			constraints.gridx = 1;
			constraints.gridy = 4;
			this.panelBody.add(this.tfLandSoil, constraints);

			this.labelLandSoilUpadte = new JLabel("果 园 地 块 土 壤 类 型 检 测 更 新 时 间 ：");
			constraints.gridx = 0;
			constraints.gridy = 5;
			this.panelBody.add(this.labelLandSoilUpadte, constraints);
			this.tfLandSoilUpdate = new JTextField(this.specialOrchard.getLand().getLandSoilUpadte(), 24);
			constraints.gridx = 1;
			constraints.gridy = 5;
			this.panelBody.add(this.tfLandSoilUpdate, constraints);
			
			this.labelPlantingRecordId = new JLabel("种 植 记 录 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 6;
			this.panelBody.add(this.labelPlantingRecordId, constraints);
			this.tfPlantingRecordId = new JTextField(this.specialOrchard.getPlantingRecord().getPlantingRecordId(), 24);
			this.tfPlantingRecordId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 6;
			this.panelBody.add(this.tfPlantingRecordId, constraints);
			
			this.labelPlantingRecordDate = new JLabel("种 植 时 间 ：");
			constraints.gridx = 0;
			constraints.gridy = 7;
			this.panelBody.add(this.labelPlantingRecordDate, constraints);
			this.tfPlantingRecordDate = new JTextField(this.specialOrchard.getPlantingRecord().getPlantingRecordDate(), 24);
			constraints.gridx = 1;
			constraints.gridy = 7;
			this.panelBody.add(this.tfPlantingRecordDate, constraints);
			
			this.labelKiwifruitVariety = new JLabel("种 植 品 种 ：");
			constraints.gridx = 0;
			constraints.gridy = 8;
			this.panelBody.add(this.labelKiwifruitVariety, constraints);
			this.tfKiwifruitVariety = new JTextField(this.specialOrchard.getKiwifruit().getKiwifruitVariety(), 24);
			constraints.gridx = 1;
			constraints.gridy = 8;
			this.panelBody.add(this.tfKiwifruitVariety, constraints);
			
			this.labelLandStatus = new JLabel("果 园 地 块 状 态 ：");
			constraints.gridx = 0;
			constraints.gridy = 9;
			this.panelBody.add(this.labelLandStatus, constraints);
			this.tfLandStatus = new JTextField(this.specialOrchard.getLand().getLandStatus(), 24);
			constraints.gridx = 1;
			constraints.gridy = 9;
			this.panelBody.add(this.tfLandStatus, constraints);
			
			JPanel panelButton = new JPanel();
			this.buttonSave = new JButton("保存");
			this.buttonSave.addActionListener(this);
			this.buttonBack = new JButton("复原");
			this.buttonBack.addActionListener(this);
			panelButton.add(this.buttonSave);
			panelButton.add(this.buttonBack);
			constraints.gridy = 10;
			this.panelBody.add(panelButton, constraints);
			
			this.setTitle("修改果园地块信息界面");
		}
		
		public OrchardModifyDialog() {
			// TODO Auto-generated constructor stub
		}
		public OrchardModifyDialog(String orchardId, String landId, String plantingRecordDate, String kiwifruitVariety, OrchardModifyAction modifyAction) {
			this.modifyAction = modifyAction;
			this.specialOrchard = new OrchardDAOImpl().findOrchard(orchardId, landId, plantingRecordDate, kiwifruitVariety);
			this.init();
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == this.buttonSave) {
				String landId = this.tfLandId.getText();
				String landArea = this.tfLandArea.getText();
				String landLocation = this.tfLandLocation.getText();
				String landSoil = this.tfLandSoil.getText();
				String landSoilUpdate = this.tfLandSoilUpdate.getText();
				String landStatus = this.tfLandStatus.getText();
				String orchardId = this.tfOrchardId.getText();
				Land land = new Land(landId, landArea, landLocation, landSoil, landSoilUpdate, landStatus, orchardId);
				PlantingRecord plantingRecord = new PlantingRecord();
				String plantingRecordDate = this.tfPlantingRecordDate.getText();
				plantingRecord.setPlantingRecordDate(plantingRecordDate);
				plantingRecord.setLandId(landId);
				String kiwifruitVariety = this.tfKiwifruitVariety.getText();
				if(new OrchardDAOImpl().modifyOrchard(land) && new OrchardDAOImpl().addOrchard(kiwifruitVariety, plantingRecord)) {
					JOptionPane.showMessageDialog(this, "保存成功");
					this.modifyAction.refresh();
				} else {
					JOptionPane.showMessageDialog(this, "保存失败");
				}
			} else if(e.getSource() == this.buttonBack) {
				this.tfLandArea.setText(this.specialOrchard.getLand().getLandArea());
				this.tfLandLocation.setText(this.specialOrchard.getLand().getLandLocation());
				this.tfLandSoil.setText(this.specialOrchard.getLand().getLandSoil());
				this.tfLandSoilUpdate.setText(this.specialOrchard.getLand().getLandSoilUpadte());
				this.tfLandStatus.setText(this.specialOrchard.getLand().getLandStatus());
				this.tfPlantingRecordDate.setText(this.specialOrchard.getPlantingRecord().getPlantingRecordDate());
				this.tfKiwifruitVariety.setText(this.specialOrchard.getKiwifruit().getKiwifruitVariety());
				this.buttonSave.doClick();
			}
		}
	}
}
