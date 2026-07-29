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
import com.km.framework.model.dao.impl.PlantingPlanDAOImpl;
import com.km.framework.model.entity.PlantingPlan;

public class PlantingPlanQueryAction implements ActionListener, Action {
	private PlantingPlan plantingPlan = null;
	
	private JPanel panelBody = null;
	
	private JPanel panelQuery = null;
	private JLabel labelPlantId = null;
	private JTextField tfPlantId = null;
	private JLabel labelKiwifruitVariety = null;
	private JTextField tfKiwifruitVariety = null;
	private JLabel labelPlantAcultivar = null;
	private JTextField tfPlantAcultivar = null;
	private JLabel labelPlantTime = null;
	private JTextField tfPlantTime = null;
	private JLabel labelPlantStatus = null;
	private JTextField tfPlantStatus = null;
	private JButton buttonQuery = null;
	private JButton buttonClear = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private Vector<Vector<Object>> getTableData(PlantingPlan plantingPlan) {
		this.plantingPlan = plantingPlan;
		Vector<Vector<Object>> temp = new Vector<>();
		List<PlantingPlan> list = new PlantingPlanDAOImpl().findPlantingPlan(this.plantingPlan);
		for (PlantingPlan plantingPlan2 : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(plantingPlan2.getPlantId());
			temp2.add(plantingPlan2.getKiwifruitVariety());
			temp2.add(plantingPlan2.getPlantAcultivar());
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
	
	private void refresh(PlantingPlan plantingPlan) {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(plantingPlan);
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelQuery = new JPanel(new GridLayout(1, 6));
		
		JPanel panelPlantId = new JPanel();
		this.labelPlantId = new JLabel("种 植 计 划 编 号 ：");
		this.tfPlantId = new JTextField(8);
		panelPlantId.add(this.labelPlantId);
		panelPlantId.add(this.tfPlantId);
		this.panelQuery.add(panelPlantId);
		
		JPanel panelKiwifruitVariety = new JPanel();
		this.labelKiwifruitVariety = new JLabel("计 划 种 植 猕 猴 桃 品 种 ：");
		this.tfKiwifruitVariety = new JTextField(8);
		panelKiwifruitVariety.add(this.labelKiwifruitVariety);
		panelKiwifruitVariety.add(this.tfKiwifruitVariety);
		this.panelQuery.add(panelKiwifruitVariety);
		
		JPanel panelPlantAcultivar = new JPanel();
		this.labelPlantAcultivar = new JLabel("实 际 种 植 品 种 ：");
		this.tfPlantAcultivar = new JTextField(8);
		panelPlantAcultivar.add(this.labelPlantAcultivar);
		panelPlantAcultivar.add(this.tfPlantAcultivar);
		this.panelQuery.add(panelPlantAcultivar);
		
		JPanel panelPlantTime  = new JPanel();
		this.labelPlantTime  = new JLabel("计 划 时 间 ：");
		this.tfPlantTime  = new JTextField(8);
		panelPlantTime.add(this.labelPlantTime);
		panelPlantTime.add(this.tfPlantTime);
		this.panelQuery.add(panelPlantTime);
		
		JPanel panelPlantStatus = new JPanel();
		this.labelPlantStatus = new JLabel("种 植 计 划 状 态 ：");
		this.tfPlantStatus = new JTextField(8);
		panelPlantStatus.add(this.labelPlantStatus);
		panelPlantStatus.add(this.tfPlantStatus);
		this.panelQuery.add(panelPlantStatus);
		
		JPanel panelButton = new JPanel();
		this.buttonQuery = new JButton("查询");
		this.buttonQuery.addActionListener(this);
		this.buttonClear = new JButton("清空");
		this.buttonClear.addActionListener(this);
		panelButton.add(this.buttonQuery);
		panelButton.add(this.buttonClear);
		this.panelQuery.add(panelButton);
		
		this.panelBody.add(this.panelQuery, BorderLayout.NORTH);
		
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
		this.tableData = this.getTableData(new PlantingPlan());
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
			String plantId = this.tfPlantId.getText();
			String kiwifruitVariety = this.tfKiwifruitVariety.getText();
			String plantAcultivar = this.tfPlantAcultivar.getText();
			String plantTime = this.tfPlantTime.getText();
			String plantStatus = this.tfPlantStatus.getText();
			this.refresh(new PlantingPlan(plantId, plantAcultivar, plantTime, plantStatus, kiwifruitVariety));
		} else if(e.getSource() == this.buttonClear) {
			this.tfPlantId.setText("");
			this.tfKiwifruitVariety.setText("");
			this.tfPlantAcultivar.setText("");
			this.tfPlantTime.setText("");
			this.tfPlantStatus.setText("");
		}
	}
	
}
