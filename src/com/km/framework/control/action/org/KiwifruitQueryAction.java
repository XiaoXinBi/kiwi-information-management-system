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
import com.km.framework.model.dao.impl.KiwifruitDAOImpl;
import com.km.framework.model.entity.Kiwifruit;

public class KiwifruitQueryAction implements ActionListener, Action {
	private Kiwifruit kiwifruit = null;
	
	private JPanel panelBody = null;
	
	private JPanel panelQuery = null;
	private JLabel labelKiwifruitId = null;
	private JTextField tfKiwifruitId = null;
	private JLabel labelKiwifruitVariety = null;
	private JTextField tfKiwifruitVariety = null;
	private JLabel labelKiwifruitPrice = null;
	private JTextField tfKiwifruitPrice = null;
	private JButton buttonQuery = null;
	private JButton buttonClear = null;
	
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	
	private Vector<Vector<Object>> getTableData(Kiwifruit kiwifruit) {
		this.kiwifruit = kiwifruit;
		Vector<Vector<Object>> temp = new Vector<>();
		List<Kiwifruit> list = new KiwifruitDAOImpl().findKiwifruit(this.kiwifruit);
		for (Kiwifruit kiwifruit2 : list) {
			Vector<Object> temp2 = new Vector<>();
			temp2.add(kiwifruit2.getKiwifruitId());
			temp2.add(kiwifruit2.getKiwifruitVariety());
			temp2.add(kiwifruit2.getKiwifruitPrice());
			temp.add(temp2);
		}
		return temp;
	}
	
	private void refresh(Kiwifruit kiwifruit) {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(kiwifruit);
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(this.tableModel);
	}
	
	private void init() {
		this.panelBody.setLayout(new BorderLayout());
		
		this.panelQuery = new JPanel(new GridLayout(1, 6));
		
		JPanel panelKiwifruitId = new JPanel();
		this.labelKiwifruitId = new JLabel("猕 猴 桃  编 号 ：");
		this.tfKiwifruitId = new JTextField(8);
		panelKiwifruitId.add(this.labelKiwifruitId);
		panelKiwifruitId.add(this.tfKiwifruitId);
		this.panelQuery.add(panelKiwifruitId);
		
		JPanel panelKiwifruitVariety = new JPanel();
		this.labelKiwifruitVariety = new JLabel("猕 猴 桃 品 种 ：");
		this.tfKiwifruitVariety = new JTextField(8);
		panelKiwifruitVariety.add(this.labelKiwifruitVariety);
		panelKiwifruitVariety.add(this.tfKiwifruitVariety);
		this.panelQuery.add(panelKiwifruitVariety);
		
		JPanel panelKiwifruitPrice = new JPanel();
		this.labelKiwifruitPrice = new JLabel("猕 猴 桃 单 价 ：");
		this.tfKiwifruitPrice = new JTextField(8);
		panelKiwifruitPrice.add(this.labelKiwifruitPrice);
		panelKiwifruitPrice.add(this.tfKiwifruitPrice);
		this.panelQuery.add(panelKiwifruitPrice);
		
		JPanel panelButton = new JPanel();
		this.buttonQuery = new JButton("查询");
		this.buttonQuery.addActionListener(this);
		this.buttonClear = new JButton("清空");
		this.buttonClear.addActionListener(this);
		panelButton.add(this.buttonQuery);
		panelButton.add(this.buttonClear);
		this.panelQuery.add(panelButton);
		
		this.panelBody.add(this.panelQuery, BorderLayout.NORTH);
		
		this.tableTitle.add("农事操作记录编号");
		this.tableTitle.add("农事操作");
		this.tableTitle.add("农事操作时间");
		this.tableData = this.getTableData(new Kiwifruit());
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
			String kiwifruitId = this.tfKiwifruitId.getText();
			String kiwifruitVariety = this.tfKiwifruitVariety.getText();
			String kiwifruitPrice = this.tfKiwifruitPrice.getText();
			this.refresh(new Kiwifruit(kiwifruitId, kiwifruitVariety, kiwifruitPrice));
		} else if(e.getSource() == this.buttonClear) {
			this.tfKiwifruitId.setText("");
			this.tfKiwifruitVariety.setText("");
			this.tfKiwifruitPrice.setText("");
		}
	}
	
}
