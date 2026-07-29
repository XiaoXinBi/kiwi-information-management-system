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
import com.km.framework.model.dao.impl.OrchardDAOImpl;
import com.km.framework.model.entity.Kiwifruit;
import com.km.framework.model.entity.Land;
import com.km.framework.model.entity.Orchard;
import com.km.framework.model.entity.PlantingRecord;
import com.km.framework.model.entity.SpecialOrchard;

public class OrchardQueryAction implements ActionListener, Action {
	private SpecialOrchard specialOrchard = null;
	
	private JPanel panelBody = null;
	
	private JPanel panelQuery = null;
	private JLabel labelOrchardId = null;
	private JTextField tfOrchardId = null;
	private JLabel labelLandId = null;
	private JTextField tfLandId = null;
	private JLabel labelPlantingRecordDate = null;
	private JTextField tfPlantingRecordDate = null;
	private JLabel labelKiwifruitVariety = null;
	private JTextField tfKiwifruitVariety = null;
	private JButton buttonQuery = null;
	private JButton buttonClear = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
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
	
	private void refresh(SpecialOrchard specialOrchard) {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(specialOrchard);
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelQuery = new JPanel(new GridLayout(1, 6));
		
		JPanel panelOrchardId = new JPanel();
		this.labelOrchardId = new JLabel("果 园 编 号 ：");
		this.tfOrchardId = new JTextField(8);
		panelOrchardId.add(this.labelOrchardId);
		panelOrchardId.add(this.tfOrchardId);
		this.panelQuery.add(panelOrchardId);
		
		JPanel panelLandId = new JPanel();
		this.labelLandId = new JLabel("果 园 地 块 编 号 ：");
		this.tfLandId = new JTextField(8);
		panelLandId.add(this.labelLandId);
		panelLandId.add(this.tfLandId);
		this.panelQuery.add(panelLandId);
		
		JPanel panelPlantingRecordDate = new JPanel();
		this.labelPlantingRecordDate = new JLabel("种 植 时 间 ：");
		this.tfPlantingRecordDate = new JTextField(8);
		panelPlantingRecordDate.add(this.labelPlantingRecordDate);
		panelPlantingRecordDate.add(this.tfPlantingRecordDate);
		this.panelQuery.add(panelPlantingRecordDate);
		
		JPanel panelKiwifruitVariety = new JPanel();
		this.labelKiwifruitVariety = new JLabel("猕 猴 桃 品 种 ：");
		this.tfKiwifruitVariety = new JTextField(8);
		panelKiwifruitVariety.add(this.labelKiwifruitVariety);
		panelKiwifruitVariety.add(this.tfKiwifruitVariety);
		this.panelQuery.add(panelKiwifruitVariety);
		
		JPanel panelButton = new JPanel();
		this.buttonQuery = new JButton("查询");
		this.buttonQuery.addActionListener(this);
		this.buttonClear = new JButton("清空");
		this.buttonClear.addActionListener(this);
		panelButton.add(this.buttonQuery);
		panelButton.add(this.buttonClear);
		this.panelQuery.add(panelButton);
		
		this.panelBody.add(this.panelQuery, BorderLayout.NORTH);
		
		this.tableTitle.add("果园编号");
		this.tableTitle.add("果园地理位置");
		this.tableTitle.add("果园地块编号");
		this.tableTitle.add("果园地块面积");
		this.tableTitle.add("果园地块地理位置");
		this.tableTitle.add("果园地块土壤类型");
		this.tableTitle.add("种植时间");
		this.tableTitle.add("种植品种");
		this.tableTitle.add("果园地块状态");
		this.tableData = this.getTableData(new SpecialOrchard());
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
			Orchard orchard = new Orchard();
			orchard.setOrchardId(this.tfOrchardId.getText());
			Land land = new Land();
			land.setLandId(this.tfLandId.getText());
			PlantingRecord plantingRecord = new PlantingRecord();
			plantingRecord.setPlantingRecordDate(this.tfPlantingRecordDate.getText());
			Kiwifruit kiwifruit = new Kiwifruit();
			kiwifruit.setKiwifruitVariety(this.tfKiwifruitVariety.getText());
			this.refresh(new SpecialOrchard(orchard, land, plantingRecord, kiwifruit));
		} else if(e.getSource() == this.buttonClear) {
			this.tfOrchardId.setText("");
			this.tfLandId.setText("");
			this.tfPlantingRecordDate.setText("");
			this.tfKiwifruitVariety.setText("");
		}
	}
	
}
