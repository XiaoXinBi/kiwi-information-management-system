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
import com.km.framework.model.dao.impl.PlantingPlanDAOImpl;
import com.km.framework.model.entity.PlantingPlan;

public class PlantingPlanCreateAction implements Action, ActionListener {
	private JPanel panelBody = null;
	
	private JPanel panelMain = null;
	private JLabel labelId = null;
	private JTextField tfId = null;
	private JLabel labelKiwifruitVariety = null;
	private JTextField tfKiwifruitVariety = null;
	private JLabel labelDensity = null;
	private JTextField tfDensity = null;
	private JLabel labelYield = null;
	private JTextField tfYield = null;
	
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
		
		this.labelId = new JLabel("年 度 种 植 计 划 编 号：");
		this.labelId.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 0;
		this.panelMain.add(this.labelId, constraints);

		this.tfId = new JTextField(45);
		this.tfId.setFont(TEXT_FONT);
		this.tfId.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 0;
		this.panelMain.add(this.tfId, constraints);
		
		this.labelKiwifruitVariety = new JLabel("种      植      品      种：");
		this.labelKiwifruitVariety.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 1;
		this.panelMain.add(this.labelKiwifruitVariety, constraints);

		this.tfKiwifruitVariety = new JTextField(45);
		this.tfKiwifruitVariety.setFont(TEXT_FONT);
		this.tfKiwifruitVariety.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 1;
		this.panelMain.add(this.tfKiwifruitVariety, constraints);
		
		this.labelDensity = new JLabel("种      植      密      度：");
		this.labelDensity.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 2;
		this.panelMain.add(this.labelDensity, constraints);

		this.tfDensity = new JTextField(45);
		this.tfDensity.setFont(TEXT_FONT);
		this.tfDensity.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 2;
		this.panelMain.add(this.tfDensity, constraints);
		
		this.labelYield = new JLabel("预      期      产      量：");
		this.labelYield.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 3;
		this.panelMain.add(this.labelYield, constraints);

		this.tfYield = new JTextField(45);
		this.tfYield.setFont(TEXT_FONT);
		this.tfYield.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 3;
		this.panelMain.add(this.tfYield, constraints);
		
		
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
			String id = this.tfId.getText();
			String kiwifruitVariety = this.tfKiwifruitVariety.getText();
			String density = this.tfDensity.getText();
			String yield = this.tfYield.getText();
			PlantingPlan plantingPlan = new PlantingPlan();
			plantingPlan.setPlantId(id);
			plantingPlan.setPlantDensity(density);
			plantingPlan.setPlantYield(yield);
			plantingPlan.setPlantAcultivar("");
			plantingPlan.setPlantAdensity("0");
			plantingPlan.setPlantAyield("0");
			
			if(id == null || id.length() <= 0) {
				JOptionPane.showMessageDialog(this.panelBody, "种植计划编号不能为空！");
				return;
			}
			
			if(new PlantingPlanDAOImpl().addPlantingPlan(kiwifruitVariety, plantingPlan)) {
				JOptionPane.showMessageDialog(this.panelBody, "种植计划新增成功！");
				resetFields();
			}
		} else if(e.getSource() == this.buttonReset) {
			resetFields();
		}
	}

	private void resetFields() {
		this.tfId.setText("");
		this.tfKiwifruitVariety.setText("");
		this.tfDensity.setText("");
		this.tfYield.setText("");
	}
}