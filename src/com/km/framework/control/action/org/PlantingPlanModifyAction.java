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
import com.km.framework.model.dao.impl.PlantingPlanDAOImpl;
import com.km.framework.model.entity.PlantingPlan;

public class PlantingPlanModifyAction implements Action, ActionListener {
	private PlantingPlan plantingPlan = null;
	
	private JPanel panelBody = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private JButton buttonModify = null;
	private JButton buttonRefresh = null;
	
	private Vector<Vector<Object>> getTableData(PlantingPlan plantingPlan) {
		this.plantingPlan = plantingPlan;
		Vector<Vector<Object>> temp = new Vector<>();
		List<PlantingPlan> list = new PlantingPlanDAOImpl().findPlantingPlan(this.plantingPlan);
		for (PlantingPlan plantingPlan2 : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(plantingPlan2.getPlantId());
			temp2.add(plantingPlan2.getKiwifruitVariety());
			temp2.add(plantingPlan2.getPlantAdensity());
			temp2.add(plantingPlan2.getPlantDensity());
			temp2.add(plantingPlan2.getPlantAdensity());
			temp2.add(Double.parseDouble(plantingPlan2.getPlantDensity()) - Double.parseDouble(plantingPlan2.getPlantAdensity()));
			temp2.add(plantingPlan2.getPlantYield());
			temp2.add(plantingPlan2.getPlantAyield());
			temp2.add(Double.parseDouble(plantingPlan2.getPlantYield()) - Double.parseDouble(plantingPlan2.getPlantAyield()));
			temp2.add(plantingPlan2.getPlantTime());
			temp2.add(plantingPlan2.getPlantStatus());
			temp.add(temp2);
		}
		return temp;
	}
	
	private void refresh() {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(new PlantingPlan());
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.tableTitle.add("种植计划编号");
		this.tableTitle.add("计划种植猕猴桃品种");
		this.tableTitle.add("实际种植品种");
		this.tableTitle.add("计划种植密度");
		this.tableTitle.add("实际种植密度");
		this.tableTitle.add("种植密度差值");
		this.tableTitle.add("计划预期产量");
		this.tableTitle.add("实际产量");
		this.tableTitle.add("产量差值");
		this.tableTitle.add("种植计划时间");
		this.tableTitle.add("种植计划状态");
		this.tableModel = new DefaultTableModel(this.getTableData(new PlantingPlan()), this.tableTitle);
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
			String plantId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
			PlantingPlanModifyDialog modifyDialog = new PlantingPlanModifyDialog(plantId, this);
			modifyDialog.setBounds(1000, 500, 750, 900);
			modifyDialog.setVisible(true);
		} else if(e.getSource() == this.buttonRefresh) {
			this.refresh();
		}
	}

	public class PlantingPlanModifyDialog extends JDialog implements ActionListener {
		private PlantingPlanModifyAction modifyAction = null;
		private PlantingPlan plantingPlan = null;
		
		private JPanel panelBody = null;
		
		private JLabel labelPlantId = null;
		private JTextField tfPlantId = null;
		private JLabel labelKiwifruitVariety = null;
		private JTextField tfKiwifruitVariety = null;
		private JLabel labelPlantDensity = null;
		private JTextField tfPlantDensity = null;
		private JLabel labelPlantYield = null;
		private JTextField tfPlantYield = null;
		private JLabel labelPlantAcultivar = null;
		private JTextField tfPlantAcultivar = null;
		private JLabel labelPlantAdensity = null;
		private JTextField tfPlantAdensity = null;
		private JLabel labelAyield = null;
		private JTextField tfAyield = null;
		private JLabel labelPlantTime = null;
		private JTextField tfPlantTime = null;
		private JLabel labelPlantStatus = null;
		private JTextField tfPlantStatus = null;
		
		private JButton buttonSave = null;
		private JButton buttonBack = null;
		
		private void init() {
			this.panelBody = (JPanel)this.getContentPane();
			this.panelBody.setLayout(new GridBagLayout());
			
			GridBagConstraints constraints = new GridBagConstraints();
			constraints.anchor = GridBagConstraints.EAST;
			
			this.labelPlantId = new JLabel("种 植 计 划 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 0;
			this.panelBody.add(this.labelPlantId, constraints);
			this.tfPlantId = new JTextField(this.plantingPlan.getPlantId(), 24);
			this.tfPlantId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 0;
			this.panelBody.add(this.tfPlantId, constraints);
			
			this.labelKiwifruitVariety = new JLabel("计 划 种 植 猕 猴 桃 品 种 ：");
			constraints.gridx = 0;
			constraints.gridy = 1;
			this.panelBody.add(this.labelKiwifruitVariety, constraints);
			this.tfKiwifruitVariety = new JTextField(this.plantingPlan.getKiwifruitVariety(), 24);
			constraints.gridx = 1;
			constraints.gridy = 1;
			this.panelBody.add(this.tfKiwifruitVariety, constraints);
			
			this.labelPlantDensity = new JLabel("计 划 种 植 密 度 ：");
			constraints.gridx = 0;
			constraints.gridy = 2;
			this.panelBody.add(this.labelPlantDensity, constraints);
			this.tfPlantDensity = new JTextField(this.plantingPlan.getPlantDensity(), 24);
			constraints.gridx = 1;
			constraints.gridy = 2;
			this.panelBody.add(this.tfPlantDensity, constraints);
			
			this.labelPlantYield = new JLabel("计 划 预 期 产 量 ：");
			constraints.gridx = 0;
			constraints.gridy = 3;
			this.panelBody.add(this.labelPlantYield, constraints);
			this.tfPlantYield = new JTextField(this.plantingPlan.getPlantYield(), 24);
			constraints.gridx = 1;
			constraints.gridy = 3;
			this.panelBody.add(this.tfPlantYield, constraints);
			
			this.labelPlantAcultivar = new JLabel("实 际 种 植 品 种 ：");
			constraints.gridx = 0;
			constraints.gridy = 4;
			this.panelBody.add(this.labelPlantAcultivar, constraints);
			this.tfPlantAcultivar = new JTextField(this.plantingPlan.getPlantAcultivar(), 24);
			constraints.gridx = 1;
			constraints.gridy = 4;
			this.panelBody.add(this.tfPlantAcultivar, constraints);

			this.labelPlantAdensity = new JLabel("实 际 种 植 密 度 ：");
			constraints.gridx = 0;
			constraints.gridy = 5;
			this.panelBody.add(this.labelPlantAdensity, constraints);
			this.tfPlantAdensity = new JTextField(this.plantingPlan.getPlantAdensity(), 24);
			constraints.gridx = 1;
			constraints.gridy = 5;
			this.panelBody.add(this.tfPlantAdensity, constraints);
			
			this.labelAyield = new JLabel("实 际 产 量 ：");
			constraints.gridx = 0;
			constraints.gridy = 6;
			this.panelBody.add(this.labelAyield, constraints);
			this.tfAyield = new JTextField(this.plantingPlan.getPlantAyield(), 24);
			constraints.gridx = 1;
			constraints.gridy = 6;
			this.panelBody.add(this.tfAyield, constraints);
			
			this.labelPlantTime = new JLabel("计 划 时 间 ：");
			constraints.gridx = 0;
			constraints.gridy = 7;
			this.panelBody.add(this.labelPlantTime, constraints);
			this.tfPlantTime = new JTextField(this.plantingPlan.getPlantTime(), 24);
			constraints.gridx = 1;
			constraints.gridy = 7;
			this.panelBody.add(this.tfPlantTime, constraints);
			
			this.labelPlantStatus = new JLabel("种 植 计 划  状 态 ：");
			constraints.gridx = 0;
			constraints.gridy = 8;
			this.panelBody.add(this.labelPlantStatus, constraints);
			this.tfPlantStatus = new JTextField(this.plantingPlan.getPlantStatus(), 24);
			constraints.gridx = 1;
			constraints.gridy = 8;
			this.panelBody.add(this.tfPlantStatus, constraints);
			
			JPanel panelButton = new JPanel();
			this.buttonSave = new JButton("保存");
			this.buttonSave.addActionListener(this);
			this.buttonBack = new JButton("复原");
			this.buttonBack.addActionListener(this);
			panelButton.add(this.buttonSave);
			panelButton.add(this.buttonBack);
			constraints.gridy = 9;
			this.panelBody.add(panelButton, constraints);
			
			this.setTitle("修改种植计划界面");
		}
		
		public PlantingPlanModifyDialog() {
			// TODO Auto-generated constructor stub
		}
		public PlantingPlanModifyDialog(String plantId, PlantingPlanModifyAction modifyAction) {
			this.modifyAction = modifyAction;
			this.plantingPlan = new PlantingPlanDAOImpl().findPlantingPlan(plantId);
			this.init();
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == this.buttonSave) {
				String plantId = this.tfPlantId.getText();
				String kiwifruitVariety = this.tfKiwifruitVariety.getText();
				String plantDensity = this.tfPlantDensity.getText();
				String plantYield = this.tfPlantYield.getText();
				String plantAcultivar = this.tfPlantAcultivar.getText();
				String plantAdensity = this.tfPlantAdensity.getText();
				String plantAyield = this.tfAyield.getText();
				String plantTime = this.tfPlantTime.getText();
				String plantStatus = this.tfPlantStatus.getText();
				this.plantingPlan = new PlantingPlan(plantId, plantDensity, plantYield, plantAcultivar, plantAdensity, plantAyield, plantTime, plantStatus, kiwifruitVariety);
				if(new PlantingPlanDAOImpl().modifyPlantingPlan(plantingPlan)) {
					JOptionPane.showMessageDialog(this, "保存成功");
					this.modifyAction.refresh();
				} else {
					JOptionPane.showMessageDialog(this, "保存失败");
				}
			} else if(e.getSource() == this.buttonBack) {
				this.tfPlantId.setText(this.plantingPlan.getPlantId());
				this.tfKiwifruitVariety.setText(this.plantingPlan.getKiwifruitVariety());
				this.tfPlantDensity.setText(this.plantingPlan.getPlantDensity());
				this.tfPlantYield.setText(this.plantingPlan.getPlantYield());
				this.tfPlantAcultivar.setText(this.plantingPlan.getPlantAcultivar());
				this.tfPlantAdensity.setText(this.plantingPlan.getPlantAdensity());
				this.tfAyield.setText(this.plantingPlan.getPlantAyield());
				this.tfPlantTime.setText(this.plantingPlan.getPlantTime());
				this.tfPlantStatus.setText(this.plantingPlan.getPlantStatus());
				this.buttonSave.doClick();
			}
		}
	}
}
