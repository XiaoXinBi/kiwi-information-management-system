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
import com.km.framework.model.dao.impl.ProductDAOImpl;
import com.km.framework.model.entity.Product;

public class ProductModifyAction implements Action, ActionListener {
	private Product product = null;
	private JPanel panelBody = null;
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	private JButton buttonModify;
	private JButton buttonRefresh;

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

	private void refresh() {
		tableBody.removeAll();
		tableBody.repaint();
		tableData = getTableData(new Product());
		tableModel = new DefaultTableModel(tableData, tableTitle);
		tableBody.setModel(tableModel);
	}

	private void init() {
		panelBody.setLayout(new BorderLayout());
		tableTitle.add("产品编号");
		tableTitle.add("产品规格");
		tableTitle.add("产品数量");
		tableTitle.add("生产日期");
		tableTitle.add("保质期");
		tableTitle.add("产品状态");

		tableModel = new DefaultTableModel(getTableData(new Product()), tableTitle);
		tableBody = new JTable(tableModel);
		JScrollPane sp = new JScrollPane(tableBody);
		panelBody.add(sp, BorderLayout.CENTER);

		JPanel panelBtn = new JPanel();
		buttonModify = new JButton("修改");
		buttonRefresh = new JButton("刷新");
		buttonModify.addActionListener(this);
		buttonRefresh.addActionListener(this);
		panelBtn.add(buttonModify);
		panelBtn.add(buttonRefresh);
		panelBody.add(panelBtn, BorderLayout.SOUTH);
	}

	@Override
	public void execute(JPanel panelWork) {
		this.panelBody = panelWork;
		init();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == buttonModify) {
			if (tableBody.getSelectedRowCount() != 1) {
				JOptionPane.showMessageDialog(panelBody, "请选择一条记录修改！");
				return;
			}
			String id = tableBody.getValueAt(tableBody.getSelectedRow(), 0).toString();
			ProductModifyDialog dialog = new ProductModifyDialog(id, this);
			dialog.setBounds(1000, 500, 550, 600);
			dialog.setVisible(true);
		} else if (e.getSource() == buttonRefresh) {
			refresh();
		}
	}

	public class ProductModifyDialog extends JDialog implements ActionListener {
		private ProductModifyAction action;
		private Product product;
		private JTextField tfId, tfSpec, tfQty, tfDate, tfShelf, tfStatus;
		private JButton btnSave, btnBack;

		public ProductModifyDialog(String id, ProductModifyAction action) {
			this.action = action;
			this.product = new ProductDAOImpl().findProduct(id);
			init();
		}

		private void init() {
			JPanel panel = (JPanel) getContentPane();
			panel.setLayout(new GridBagLayout());
			GridBagConstraints gbc = new GridBagConstraints();
			gbc.anchor = GridBagConstraints.EAST;

			gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("产品编号："), gbc);
			tfId = new JTextField(product.getIdProduct(), 20); tfId.setEditable(false);
			gbc.gridx = 1; panel.add(tfId, gbc);

			gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("产品规格："), gbc);
			tfSpec = new JTextField(product.getProductSpecification(), 20);
			gbc.gridx = 1; panel.add(tfSpec, gbc);

			gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("产品数量："), gbc);
			tfQty = new JTextField(product.getProductQuantity(), 20);
			gbc.gridx = 1; panel.add(tfQty, gbc);

			gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("生产日期："), gbc);
			tfDate = new JTextField(product.getProductProductionDate(), 20);
			gbc.gridx = 1; panel.add(tfDate, gbc);

			gbc.gridx = 0; gbc.gridy = 4; panel.add(new JLabel("保 质 期："), gbc);
			tfShelf = new JTextField(product.getProductShelfLife(), 20);
			gbc.gridx = 1; panel.add(tfShelf, gbc);

			gbc.gridx = 0; gbc.gridy = 5; panel.add(new JLabel("产品状态："), gbc);
			tfStatus = new JTextField(product.getProductStatus(), 20);
			gbc.gridx = 1; panel.add(tfStatus, gbc);

			btnSave = new JButton("保存");
			btnBack = new JButton("还原");
			btnSave.addActionListener(this);
			btnBack.addActionListener(this);
			gbc.gridy = 6;
			JPanel btnPanel = new JPanel();
			btnPanel.add(btnSave); btnPanel.add(btnBack);
			panel.add(btnPanel, gbc);

			setTitle("修改产品信息");
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btnSave) {
				Product p = new Product(
						tfId.getText(),
						tfSpec.getText(),
						tfQty.getText(),
						tfDate.getText(),
						tfShelf.getText(),
						tfStatus.getText()
				);
				if (new ProductDAOImpl().modifyProduct(p)) {
					JOptionPane.showMessageDialog(this, "修改成功！");
					action.refresh();
					dispose();
				} else {
					JOptionPane.showMessageDialog(this, "修改失败！");
				}
			} else if (e.getSource() == btnBack) {
				tfSpec.setText(product.getProductSpecification());
				tfQty.setText(product.getProductQuantity());
				tfDate.setText(product.getProductProductionDate());
				tfShelf.setText(product.getProductShelfLife());
				tfStatus.setText(product.getProductStatus());
			}
		}
	}
}