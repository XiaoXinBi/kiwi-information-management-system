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
import com.km.framework.model.dao.impl.ProductDAOImpl;
import com.km.framework.model.entity.Product;

public class ProductQueryAction implements ActionListener, Action {
	private Product product = null;

	private JPanel panelBody = null;

	private JPanel panelQuery = null;
	private JLabel labelProductId = null;
	private JTextField tfProductId = null;
	private JButton buttonQuery = null;
	private JButton buttonClear = null;

	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;

	private Vector<Vector<Object>> getTableData(Product product) {
		this.product = product;
		Vector<Vector<Object>> temp = new Vector<>();
		List<Product> list = new ProductDAOImpl().findProduct(product);
		for (Product p : list) {
			Vector<Object> row = new Vector<>();
			row.add(p.getIdProduct());
			row.add(p.getProductSpecification());
			row.add(p.getProductQuantity());
			row.add(p.getProductProductionDate());
			row.add(p.getProductShelfLife());
			row.add(p.getProductStatus());
			temp.add(row);
		}
		return temp;
	}

	private void refresh(Product product) {
		this.tableBody.removeAll();
		this.tableBody.repaint();
		this.tableData = this.getTableData(product);
		this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
		this.tableBody.setModel(tableModel);
	}

	private void init() {
		this.panelBody.setLayout(new BorderLayout());

		this.panelQuery = new JPanel(new GridLayout(1, 3));

		JPanel panelId = new JPanel();
		this.labelProductId = new JLabel("产品编号：");
		this.tfProductId = new JTextField(10);
		panelId.add(labelProductId);
		panelId.add(tfProductId);
		this.panelQuery.add(panelId);

		JPanel panelBtn = new JPanel();
		this.buttonQuery = new JButton("查询");
		this.buttonClear = new JButton("清空");
		buttonQuery.addActionListener(this);
		buttonClear.addActionListener(this);
		panelBtn.add(buttonQuery);
		panelBtn.add(buttonClear);
		this.panelQuery.add(panelBtn);

		this.panelBody.add(panelQuery, BorderLayout.NORTH);

		this.tableTitle.add("产品编号");
		this.tableTitle.add("产品规格");
		this.tableTitle.add("产品数量");
		this.tableTitle.add("生产日期");
		this.tableTitle.add("保质期");
		this.tableTitle.add("产品状态");

		this.tableModel = new DefaultTableModel(getTableData(new Product()), tableTitle);
		this.tableBody = new JTable(tableModel);
		JScrollPane sp = new JScrollPane(tableBody);
		this.panelBody.add(sp, BorderLayout.CENTER);
	}

	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		this.init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == buttonQuery) {
			String id = tfProductId.getText();
			Product p = new Product();
			p.setIdProduct(id);
			refresh(p);
		} else if (e.getSource() == buttonClear) {
			tfProductId.setText("");
			refresh(new Product());
		}
	}
}