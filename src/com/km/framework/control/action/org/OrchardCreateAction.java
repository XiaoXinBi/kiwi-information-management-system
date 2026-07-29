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
import com.km.framework.model.dao.impl.OrchardDAOImpl;
import com.km.framework.model.entity.Land;
import com.km.framework.model.entity.Orchard;
import com.km.framework.model.entity.PlantingRecord;

public class OrchardCreateAction implements Action, ActionListener {
	private JPanel panelBody = null;
	
	private JPanel panelMain = null;
	private JLabel labelorchardId = null;
	private JTextField tfOrchardId = null;
	private JLabel labelorchardLocation = null;
	private JTextField tfOrchardLocation = null;
	private JLabel labelId = null;
	private JTextField tfId = null;
	private JLabel labelArea = null;
	private JTextField tfArea = null;
	private JLabel labelLocation = null;
	private JTextField tfLocation = null;
	private JLabel labelSoil= null;
	private JTextField tfSoil = null;
	private JLabel labelLandSoilUpdate = null;
	private JTextField tfLandSoilUpadte = null;
	private JLabel labelPlantingTime = null;
	private JTextField tfPlantingTime =null;
	private JLabel labelvariety = null;
	private JTextField tfvariety = null;
	private JLabel labelStatus = null;
	private JTextField tfStatus = null;
	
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
		
		this.labelorchardId = new JLabel("果   园  编   号：");
		this.labelorchardId.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 0;
		this.panelMain.add(this.labelorchardId, constraints);

		this.tfOrchardId = new JTextField(45);
		this.tfOrchardId.setFont(TEXT_FONT);
		this.tfOrchardId.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 0;
		this.panelMain.add(this.tfOrchardId, constraints);
		
		this.labelorchardLocation = new JLabel("果   园 地 理 位 置：");
		this.labelorchardLocation.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 1;
		this.panelMain.add(this.labelorchardLocation, constraints);

		this.tfOrchardLocation = new JTextField(45);
		this.tfOrchardLocation.setFont(TEXT_FONT);
		this.tfOrchardLocation.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 1;
		this.panelMain.add(this.tfOrchardLocation, constraints);
		
		this.labelId = new JLabel("果   园  地  块  编   号：");
		this.labelId.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 2;
		this.panelMain.add(this.labelId, constraints);

		this.tfId = new JTextField(45);
		this.tfId.setFont(TEXT_FONT);
		this.tfId.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 2;
		this.panelMain.add(this.tfId, constraints);
		
		this.labelArea = new JLabel("果   园  地  块  面   积：");
		this.labelArea.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 3;
		this.panelMain.add(this.labelArea, constraints);

		this.tfArea = new JTextField(45);
		this.tfArea.setFont(TEXT_FONT);
		this.tfArea.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 3;
		this.panelMain.add(this.tfArea, constraints);
		
		this.labelLocation = new JLabel("果 园 地 块 地 理 位 置：");
		this.labelLocation.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 4;
		this.panelMain.add(this.labelLocation, constraints);

		this.tfLocation = new JTextField(45);
		this.tfLocation.setFont(TEXT_FONT);
		this.tfLocation.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 4;
		this.panelMain.add(this.tfLocation, constraints);
		
		this.labelSoil = new JLabel("果 园 地 块 土 壤 类 型：");
		this.labelSoil.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 5;
		this.panelMain.add(this.labelSoil, constraints);

		this.tfSoil = new JTextField(45);
		this.tfSoil.setFont(TEXT_FONT);
		this.tfSoil.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 5;
		this.panelMain.add(this.tfSoil, constraints);
		
		this.labelLandSoilUpdate = new JLabel("土 壤 类 型 检 测 时 间：");
		this.labelLandSoilUpdate.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 6;
		this.panelMain.add(this.labelLandSoilUpdate, constraints);

		this.tfLandSoilUpadte = new JTextField(45);
		this.tfLandSoilUpadte.setFont(TEXT_FONT);
		this.tfLandSoilUpadte.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 6;
		this.panelMain.add(this.tfLandSoilUpadte, constraints);
		
		this.labelPlantingTime = new JLabel("种 植 时 间：");
		this.labelPlantingTime.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 7;
		this.panelMain.add(this.labelPlantingTime, constraints);

		this.tfPlantingTime = new JTextField(45);
		this.tfPlantingTime.setFont(TEXT_FONT);
		this.tfPlantingTime.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 7;
		this.panelMain.add(this.tfPlantingTime, constraints);
		
		this.labelvariety = new JLabel("种 植 品 种：");
		this.labelvariety.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 8;
		this.panelMain.add(this.labelvariety, constraints);

		this.tfvariety = new JTextField(45);
		this.tfvariety.setFont(TEXT_FONT);
		this.tfvariety.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 8;
		this.panelMain.add(this.tfvariety, constraints);
		
		this.labelStatus = new JLabel("果 园 地 块 状 态：");
		this.labelStatus.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 9;
		this.panelMain.add(this.labelStatus, constraints);

		this.tfStatus = new JTextField(45);
		this.tfStatus.setFont(TEXT_FONT);
		this.tfStatus.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 9;
		this.panelMain.add(this.tfStatus, constraints);
		
		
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
			String orcharId = this.tfOrchardId.getText();
			String orchardLocation = this.tfOrchardLocation.getText();
			
			String id = this.tfId.getText();
			String area = this.tfArea.getText();
			String location = this.tfLocation.getText();
			String soil = this.tfSoil.getText();
			String soilUpdata = this.tfLandSoilUpadte.getText();
			String status = this.tfStatus.getText();
			
			String time = this.tfPlantingTime.getText();
			String variety = this.tfvariety.getText();
			
			if(id == null || id.length() <= 0) {
				JOptionPane.showMessageDialog(this.panelBody, "果园地块编号不能为空！");
				return;
			}
			
			if(new OrchardDAOImpl().addOrchard(new Land(id, area, location, soil, soilUpdata, status)) && new OrchardDAOImpl().addOrchard(variety, new PlantingRecord("", time, "", id)) && new OrchardDAOImpl().addOrchard(new Orchard(orcharId, "", orchardLocation))) {
				JOptionPane.showMessageDialog(this.panelBody, "果园地块新增成功！");
				resetFields();
			}
		} else if(e.getSource() == this.buttonReset) {
			resetFields();
		}
	}

	private void resetFields() {
		this.tfOrchardId.setText("");
		this.tfOrchardLocation.setText("");
		this.tfId.setText("");
		this.tfArea.setText("");
		this.tfLocation.setText("");
		this.tfSoil.setText("");
		this.tfLandSoilUpadte.setText("");
		this.tfPlantingTime.setText("");
		this.tfvariety.setText("");
	}
}