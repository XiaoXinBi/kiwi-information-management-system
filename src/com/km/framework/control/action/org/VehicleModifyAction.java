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
import com.km.framework.model.dao.impl.VehicleDAOImpl;
import com.km.framework.model.entity.Driver;
import com.km.framework.model.entity.SpecialVehicle;
import com.km.framework.model.entity.TransportVehicle;

public class VehicleModifyAction implements Action, ActionListener {
	private SpecialVehicle specialVehicle = null;
	
	private JPanel panelBody = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private JButton buttonModify = null;
	private JButton buttonRefresh = null;
	
	private Vector<Vector<Object>> getTableData(SpecialVehicle specialVehicle) {
		this.specialVehicle = specialVehicle;
		Vector<Vector<Object>> temp = new Vector<>();
		List<SpecialVehicle> list = new VehicleDAOImpl().findVehicle(this.specialVehicle);
		for (SpecialVehicle specialVehicle2 : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(specialVehicle2.getTransportVehicle().getVehicleId());
			temp2.add(specialVehicle2.getTransportVehicle().getVehicleLicensePlate());
			temp2.add(specialVehicle2.getTransportVehicle().getVehicleLoadCapacity());
			temp2.add(specialVehicle2.getTransportVehicle().getVehicleRealLocation());
			temp2.add(specialVehicle2.getTransportVehicle().getVehicleTransportStatus());
			temp2.add(specialVehicle2.getTransportVehicle().getVehicleStatus());
			temp2.add(specialVehicle2.getDriver().getDriverId());
			temp2.add(specialVehicle2.getDriver().getDriverName());
			temp2.add(specialVehicle2.getDriver().getDriverTelephone());
			temp.add(temp2);
		}
		return temp;
	}
	
	private void refresh() {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(new SpecialVehicle());
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.tableTitle.add("车辆编号");
		this.tableTitle.add("车牌号");
		this.tableTitle.add("载重能力");
		this.tableTitle.add("实时位置");
		this.tableTitle.add("运输状态");
		this.tableTitle.add("车辆状态");
		this.tableTitle.add("司机编号");
		this.tableTitle.add("司机姓名");
		this.tableTitle.add("司机电话");
		this.tableModel = new DefaultTableModel(this.getTableData(new SpecialVehicle()), this.tableTitle);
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
			String vehicleId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
			String driverId = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 6).toString();
			VehicleModifyDialog modifyDialog = new VehicleModifyDialog(vehicleId, driverId, this);
			modifyDialog.setBounds(1000, 500, 750, 900);
			modifyDialog.setVisible(true);
		} else if(e.getSource() == this.buttonRefresh) {
			this.refresh();
		}
	}

	public class VehicleModifyDialog extends JDialog implements ActionListener {
		private VehicleModifyAction modifyAction = null;
		private SpecialVehicle specialVehicle = null;
		
		private JPanel panelBody = null;
		
		private JLabel labelVehileId = null;
		private JTextField tfVehileId = null;
		private JLabel labelVehicleLicensePlate = null;
		private JTextField tfVehicleLicensePlate = null;
		private JLabel labelVehicleLoadCapacity = null;
		private JTextField tfVehicleLoadCapacity = null;
		private JLabel labelVehicleRealLocation = null;
		private JTextField tfVehicleRealLocation = null;
		private JLabel labelVehicleTransportStatus = null;
		private JTextField tfVehicleTransportStatus = null;
		private JLabel lableVehicleStatus = null;
		private JTextField tfVehicleStatus = null;
		private JLabel labelDriverId = null;
		private JTextField tfDriverId = null;
		private JLabel labelDriverName = null;
		private JTextField tfDriverName = null;
		private JLabel labelDriverTelephone = null;
		private JTextField tfDriverTelephone = null;
		
		private JButton buttonSave = null;
		private JButton buttonBack = null;
		
		private void init() {
			this.panelBody = (JPanel)this.getContentPane();
			this.panelBody.setLayout(new GridBagLayout());
			
			GridBagConstraints constraints = new GridBagConstraints();
			constraints.anchor = GridBagConstraints.EAST;
			
			this.labelVehileId = new JLabel("车 辆 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 0;
			this.panelBody.add(this.labelVehileId, constraints);
			this.tfVehileId = new JTextField(this.specialVehicle.getTransportVehicle().getVehicleId(), 24);
			this.tfVehileId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 0;
			this.panelBody.add(this.tfVehileId, constraints);
			
			this.labelVehicleLicensePlate = new JLabel("车 牌 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 1;
			this.panelBody.add(this.labelVehicleLicensePlate, constraints);
			this.tfVehicleLicensePlate = new JTextField(this.specialVehicle.getTransportVehicle().getVehicleLicensePlate(), 24);
			this.tfVehicleLicensePlate.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 1;
			this.panelBody.add(this.tfVehicleLicensePlate, constraints);
			
			this.labelVehicleLoadCapacity = new JLabel("载 重 能 力 ：");
			constraints.gridx = 0;
			constraints.gridy = 2;
			this.panelBody.add(this.labelVehicleLoadCapacity, constraints);
			this.tfVehicleLoadCapacity = new JTextField(this.specialVehicle.getTransportVehicle().getVehicleLoadCapacity(), 24);
			this.tfVehicleLoadCapacity.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 2;
			this.panelBody.add(this.tfVehicleLoadCapacity, constraints);
			
			this.labelVehicleRealLocation = new JLabel("实 时 位 置 ：");
			constraints.gridx = 0;
			constraints.gridy = 3;
			this.panelBody.add(this.labelVehicleRealLocation, constraints);
			this.tfVehicleRealLocation = new JTextField(this.specialVehicle.getTransportVehicle().getVehicleRealLocation(), 24);
			constraints.gridx = 1;
			constraints.gridy = 3;
			this.panelBody.add(this.tfVehicleRealLocation, constraints);
			
			this.labelVehicleTransportStatus = new JLabel("运 输 状 态 ：");
			constraints.gridx = 0;
			constraints.gridy = 4;
			this.panelBody.add(this.labelVehicleTransportStatus, constraints);
			this.tfVehicleTransportStatus = new JTextField(this.specialVehicle.getTransportVehicle().getVehicleTransportStatus(), 24);
			constraints.gridx = 1;
			constraints.gridy = 4;
			this.panelBody.add(this.tfVehicleTransportStatus, constraints);

			this.lableVehicleStatus = new JLabel("车 辆 状 态 ：");
			constraints.gridx = 0;
			constraints.gridy = 5;
			this.panelBody.add(this.lableVehicleStatus, constraints);
			this.tfVehicleStatus = new JTextField(this.specialVehicle.getTransportVehicle().getVehicleStatus(), 24);
			constraints.gridx = 1;
			constraints.gridy = 5;
			this.panelBody.add(this.tfVehicleStatus, constraints);
			
			this.labelDriverId = new JLabel("司 机 编 号 ：");
			constraints.gridx = 0;
			constraints.gridy = 6;
			this.panelBody.add(this.labelDriverId, constraints);
			this.tfDriverId = new JTextField(this.specialVehicle.getDriver().getDriverId(), 24);
			this.tfDriverId.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 6;
			this.panelBody.add(this.tfDriverId, constraints);
			
			this.labelDriverName = new JLabel("司 机 姓 名 ：");
			constraints.gridx = 0;
			constraints.gridy = 7;
			this.panelBody.add(this.labelDriverName, constraints);
			this.tfDriverName = new JTextField(this.specialVehicle.getDriver().getDriverName(), 24);
			this.tfDriverName.setEditable(false);
			constraints.gridx = 1;
			constraints.gridy = 7;
			this.panelBody.add(this.tfDriverName, constraints);
			
			this.labelDriverTelephone = new JLabel("司 机 电 话 ：");
			constraints.gridx = 0;
			constraints.gridy = 8;
			this.panelBody.add(this.labelDriverTelephone, constraints);
			this.tfDriverTelephone = new JTextField(this.specialVehicle.getDriver().getDriverTelephone(), 24);
			constraints.gridx = 1;
			constraints.gridy = 8;
			this.panelBody.add(this.tfDriverTelephone, constraints);
			
			JPanel panelButton = new JPanel();
			this.buttonSave = new JButton("保存");
			this.buttonSave.addActionListener(this);
			this.buttonBack = new JButton("复原");
			this.buttonBack.addActionListener(this);
			panelButton.add(this.buttonSave);
			panelButton.add(this.buttonBack);
			constraints.gridy = 9;
			this.panelBody.add(panelButton, constraints);
			
			this.setTitle("修改运输车辆信息界面");
		}
		
		public VehicleModifyDialog() {
			// TODO Auto-generated constructor stub
		}
		public VehicleModifyDialog(String vehicleId, String driverId, VehicleModifyAction modifyAction) {
			this.modifyAction = modifyAction;
			this.specialVehicle = new VehicleDAOImpl().findVehicle(vehicleId, driverId);
			this.init();
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == this.buttonSave) {
				String vehicleId = this.tfVehileId.getText();
				String vehicleLicensePlate = this.tfVehicleLicensePlate.getText();
				String vehicleLoadCapacity = this.tfVehicleLoadCapacity.getText();
				String vehicleRealLocation = this.tfVehicleRealLocation.getText();
				String vehicleTransportStatus = this.tfVehicleTransportStatus.getText();
				String vehicleStatus = this.tfVehicleStatus.getText();
				TransportVehicle transportVehicle = new TransportVehicle(vehicleId, vehicleLicensePlate, vehicleLoadCapacity, vehicleRealLocation, vehicleTransportStatus, vehicleStatus);
				String driverId = this.tfDriverId.getText();
				String driverName = this.tfDriverName.getText();
				String driverTelephone = this.tfDriverTelephone.getText();
				Driver driver = new Driver(driverId, driverName, driverTelephone);
				if(new VehicleDAOImpl().modifyVehicle(transportVehicle) && new VehicleDAOImpl().modifyVehicle(driver)) {
					JOptionPane.showMessageDialog(this, "保存成功");
					this.modifyAction.refresh();
				} else {
					JOptionPane.showMessageDialog(this, "保存失败");
				}
			} else if(e.getSource() == this.buttonBack) {
				this.tfVehileId.setText(this.specialVehicle.getTransportVehicle().getVehicleId());
				this.tfVehicleLicensePlate.setText(this.specialVehicle.getTransportVehicle().getVehicleLicensePlate());
				this.tfVehicleLoadCapacity.setText(this.specialVehicle.getTransportVehicle().getVehicleLoadCapacity());
				this.tfVehicleRealLocation.setText(this.specialVehicle.getTransportVehicle().getVehicleRealLocation());
				this.tfVehicleTransportStatus.setText(this.specialVehicle.getTransportVehicle().getVehicleTransportStatus());
				this.tfVehicleStatus.setText(this.specialVehicle.getTransportVehicle().getVehicleStatus());
				this.tfDriverId.setText(this.specialVehicle.getDriver().getDriverId());
				this.tfDriverName.setText(this.specialVehicle.getDriver().getDriverName());
				this.tfDriverTelephone.setText(this.specialVehicle.getDriver().getDriverTelephone());
				this.buttonSave.doClick();
			}
		}
	}
}
