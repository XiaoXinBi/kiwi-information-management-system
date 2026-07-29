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
import com.km.framework.model.dao.impl.VehicleDAOImpl;
import com.km.framework.model.entity.Driver;
import com.km.framework.model.entity.TransportVehicle;
import com.km.framework.model.entity.VehicleDriver;

public class VehicleCreateAction implements Action, ActionListener {
	private JPanel panelBody = null;
	
	private JPanel panelMain = null;
	private JLabel labelVehicleId = null;
	private JTextField tfVehicleId = null;
	private JLabel labelVehicleLicensePlate = null;
	private JTextField tfVehicleLicensePlate = null;
	private JLabel labelVehicleLoadCapacity = null;
	private JTextField tfVehicleLoadCapacity = null;
	private JLabel labelDriverId = null;
	private JTextField tfDriverId = null;
	private JLabel labelDriverName = null;
	private JTextField tfDriverName = null;
	private JLabel labelDriverTelephone = null;
	private JTextField tfDriverTelephone = null;
	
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
		
		this.labelVehicleId = new JLabel("运 输 车 辆 编 号：");
		this.labelVehicleId.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 0;
		this.panelMain.add(this.labelVehicleId, constraints);

		this.tfVehicleId = new JTextField(45);
		this.tfVehicleId.setFont(TEXT_FONT);
		this.tfVehicleId.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 0;
		this.panelMain.add(this.tfVehicleId, constraints);
		
		this.labelVehicleLicensePlate = new JLabel("运 输 车 辆 车 牌 号：");
		this.labelVehicleLicensePlate.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 1;
		this.panelMain.add(this.labelVehicleLicensePlate, constraints);

		this.tfVehicleLicensePlate = new JTextField(45);
		this.tfVehicleLicensePlate.setFont(TEXT_FONT);
		this.tfVehicleLicensePlate.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 1;
		this.panelMain.add(this.tfVehicleLicensePlate, constraints);
		
		this.labelVehicleLoadCapacity = new JLabel("运 输 车 辆 载 重：");
		this.labelVehicleLoadCapacity.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 2;
		this.panelMain.add(this.labelVehicleLoadCapacity, constraints);

		this.tfVehicleLoadCapacity = new JTextField(45);
		this.tfVehicleLoadCapacity.setFont(TEXT_FONT);
		this.tfVehicleLoadCapacity.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 2;
		this.panelMain.add(this.tfVehicleLoadCapacity, constraints);
		
		this.labelDriverId = new JLabel("司 机 编 号：");
		this.labelDriverId.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 3;
		this.panelMain.add(this.labelDriverId, constraints);

		this.tfDriverId = new JTextField(45);
		this.tfDriverId.setFont(TEXT_FONT);
		this.tfDriverId.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 3;
		this.panelMain.add(this.tfDriverId, constraints);
		
		this.labelDriverName = new JLabel("司 机 姓 名：");
		this.labelDriverName.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 4;
		this.panelMain.add(this.labelDriverName, constraints);

		this.tfDriverName = new JTextField(45);
		this.tfDriverName.setFont(TEXT_FONT);
		this.tfDriverName.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 4;
		this.panelMain.add(this.tfDriverName, constraints);
		
		this.labelDriverTelephone = new JLabel("司 机 电 话：");
		this.labelDriverTelephone.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 5;
		this.panelMain.add(this.labelDriverTelephone, constraints);

		this.tfDriverTelephone = new JTextField(45);
		this.tfDriverTelephone.setFont(TEXT_FONT);
		this.tfDriverTelephone.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 5;
		this.panelMain.add(this.tfDriverTelephone, constraints);
		
		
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
			String vehicleId = this.tfVehicleId.getText();
			String vehicleLicensePlate = this.tfVehicleLicensePlate.getText();
			String vehicleLoadCapacity = this.tfVehicleLoadCapacity.getText();
			TransportVehicle transportVehicle = new TransportVehicle(vehicleId, vehicleLicensePlate, vehicleLoadCapacity);
			String driverId = this.tfDriverId.getText();
			String driverName = this.tfDriverName.getText();
			String driverTelephone = this.tfDriverTelephone.getText();
			Driver driver = new Driver(driverId, driverName, driverTelephone);
			
			if(vehicleId == null || vehicleId.length() <= 0) {
				JOptionPane.showMessageDialog(this.panelBody, "车辆编号不能为空！");
				return;
			}
			if(driverId == null || driverId.length() <= 0) {
				JOptionPane.showMessageDialog(this.panelBody, "司机编号不能为空！");
				return;
			}
			if((new VehicleDAOImpl().findVehicle(transportVehicle) && new VehicleDAOImpl().findVehicle(driver) && new VehicleDAOImpl().addVehicle(new VehicleDriver(vehicleId, driverId))) ||
					(!new VehicleDAOImpl().findVehicle(transportVehicle) && new VehicleDAOImpl().findVehicle(driver) && new VehicleDAOImpl().addVehicle(transportVehicle) && new VehicleDAOImpl().addVehicle(new VehicleDriver(vehicleId, driverId))) ||
					(new VehicleDAOImpl().findVehicle(transportVehicle) && !new VehicleDAOImpl().findVehicle(driver) && new VehicleDAOImpl().addVehicle(driver) && new VehicleDAOImpl().addVehicle(new VehicleDriver(vehicleId, driverId))) ||
					(!new VehicleDAOImpl().findVehicle(transportVehicle) && !new VehicleDAOImpl().findVehicle(driver) && new VehicleDAOImpl().addVehicle(transportVehicle) && new VehicleDAOImpl().addVehicle(driver) && new VehicleDAOImpl().addVehicle(new VehicleDriver(vehicleId, driverId)))) {
				JOptionPane.showMessageDialog(this.panelBody, "车辆信息新增成功！");
				resetFields();
			}
		} else if(e.getSource() == this.buttonReset) {
			resetFields();
		}
	}

	private void resetFields() {
		this.tfVehicleId.setText("");
		this.tfVehicleLicensePlate.setText("");
		this.tfVehicleLoadCapacity.setText("");
		this.tfDriverId.setText("");
		this.tfDriverName.setText("");
		this.tfDriverTelephone.setText("");
	}
}