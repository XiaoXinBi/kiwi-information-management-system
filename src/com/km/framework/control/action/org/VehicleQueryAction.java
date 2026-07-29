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
import com.km.framework.model.dao.impl.VehicleDAOImpl;
import com.km.framework.model.entity.TransportVehicle;

public class VehicleQueryAction implements ActionListener, Action {
	private TransportVehicle transportVehicle = null;
	
	private JPanel panelBody = null;
	
	private JPanel panelQuery = null;
	private JLabel labelVehileId = null;
	private JTextField tfVehileId = null;
	private JLabel labelVehicleLicensePlate = null;
	private JTextField tfVehicleLicensePlate = null;
	private JButton buttonQuery = null;
	private JButton buttonClear = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private Vector<Vector<Object>> getTableData(TransportVehicle transportVehicle) {
		this.transportVehicle = transportVehicle;
		Vector<Vector<Object>> temp = new Vector<>();
		List<TransportVehicle> list = new VehicleDAOImpl().findVehicle2(this.transportVehicle);
		for (TransportVehicle transportVehicle2 : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(transportVehicle2.getVehicleId());
			temp2.add(transportVehicle2.getVehicleLicensePlate());
			temp2.add(transportVehicle2.getVehicleLoadCapacity());
			temp2.add(transportVehicle2.getVehicleRealLocation());
			temp2.add(transportVehicle2.getVehicleTransportStatus());
			temp2.add(transportVehicle2.getVehicleStatus());
			temp.add(temp2);
		}
		return temp;
	}
	
	private void refresh(TransportVehicle transportVehicle) {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(transportVehicle);
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelQuery = new JPanel(new GridLayout(1, 3));
		
		JPanel panelVehileId = new JPanel();
		this.labelVehileId = new JLabel("车 辆 编 号 ：");
		this.tfVehileId = new JTextField(8);
		panelVehileId.add(this.labelVehileId);
		panelVehileId.add(this.tfVehileId);
		this.panelQuery.add(panelVehileId);
		
		JPanel panelVehicleLicensePlate = new JPanel();
		this.labelVehicleLicensePlate = new JLabel("车 牌 号 ：");
		this.tfVehicleLicensePlate = new JTextField(8);
		panelVehicleLicensePlate.add(this.labelVehicleLicensePlate);
		panelVehicleLicensePlate.add(this.tfVehicleLicensePlate);
		this.panelQuery.add(panelVehicleLicensePlate);
		
		JPanel panelButton = new JPanel();
		this.buttonQuery = new JButton("查询");
		this.buttonQuery.addActionListener(this);
		this.buttonClear = new JButton("清空");
		this.buttonClear.addActionListener(this);
		panelButton.add(this.buttonQuery);
		panelButton.add(this.buttonClear);
		this.panelQuery.add(panelButton);
		
		this.panelBody.add(this.panelQuery, BorderLayout.NORTH);
		
		this.tableTitle.add("车辆编号");
		this.tableTitle.add("车牌号");
		this.tableTitle.add("载重能力");
		this.tableTitle.add("实时位置");
		this.tableTitle.add("运输状态");
		this.tableTitle.add("车辆状态");
		this.tableData = this.getTableData(new TransportVehicle());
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
			String vehicleId = this.tfVehileId.getText();
			String vehicleLicensePlate = this.tfVehicleLicensePlate.getText();
			this.refresh(new TransportVehicle(vehicleId, vehicleLicensePlate));
		} else if(e.getSource() == this.buttonClear) {
			this.tfVehileId.setText("");
			this.tfVehicleLicensePlate.setText("");
		}
	}
	
}
