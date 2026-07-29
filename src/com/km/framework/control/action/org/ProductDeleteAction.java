package com.km.framework.control.action.org;

import java.awt.BorderLayout;
import java.awt.Font;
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

public class ProductDeleteAction implements Action, ActionListener {
	private Product product = null;
	private JPanel panelBody = null;
	private DefaultTableModel tableModel = null;
	private JTable tableBody = null;
	private Vector<String> tableTitle = new Vector<>();
	private Vector<Vector<Object>> tableData = null;
	private JButton buttonDelete;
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
		buttonDelete = new JButton("删除");
		buttonRefresh = new JButton("刷新");
		buttonDelete.addActionListener(this);
		buttonRefresh.addActionListener(this);
		panelBtn.add(buttonDelete);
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
		if (e.getSource() == buttonDelete) {
			if (tableBody.getSelectedRowCount() != 1) {
				JOptionPane.showMessageDialog(panelBody, "请选择一条记录删除！");
				return;
			}
			String id = tableBody.getValueAt(tableBody.getSelectedRow(), 0).toString();
			ProductDeleteDialog dialog = new ProductDeleteDialog(id, this);
			dialog.setBounds(1000, 500, 550, 600);
			dialog.setVisible(true);
		} else if (e.getSource() == buttonRefresh) {
			refresh();
		}
	}

	public class ProductDeleteDialog extends JDialog implements ActionListener {
		private ProductDeleteAction action;
		private Product product;
		private JButton btnYes, btnNo;

		public ProductDeleteDialog(String id, ProductDeleteAction action) {
			this.action = action;
			this.product = new ProductDAOImpl().findProduct(id);
			init();
		}

		private void init() {
			JPanel main = new JPanel(new BorderLayout());
			JLabel tip = new JLabel("确定要删除该产品吗？");
			tip.setFont(new Font("宋体", Font.BOLD, 18));
			main.add(tip, BorderLayout.NORTH);

			JPanel panel = new JPanel(new GridBagLayout());
			GridBagConstraints gbc = new GridBagConstraints();
			gbc.anchor = GridBagConstraints.EAST;

			gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("产品编号："), gbc);
			JTextField tfId = new JTextField(product.getIdProduct(), 20); tfId.setEditable(false);
			gbc.gridx = 1; panel.add(tfId, gbc);

			gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("产品规格："), gbc);
			JTextField tfSpec = new JTextField(product.getProductSpecification(), 20); tfSpec.setEditable(false);
			gbc.gridx = 1; panel.add(tfSpec, gbc);

			gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("产品数量："), gbc);
			JTextField tfQty = new JTextField(product.getProductQuantity(), 20); tfQty.setEditable(false);
			gbc.gridx = 1; panel.add(tfQty, gbc);

			gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("生产日期："), gbc);
			JTextField tfDate = new JTextField(product.getProductProductionDate(), 20); tfDate.setEditable(false);
			gbc.gridx = 1; panel.add(tfDate, gbc);

			gbc.gridx = 0; gbc.gridy = 4; panel.add(new JLabel("保 质 期："), gbc);
			JTextField tfShelf = new JTextField(product.getProductShelfLife(), 20); tfShelf.setEditable(false);
			gbc.gridx = 1; panel.add(tfShelf, gbc);

			gbc.gridx = 0; gbc.gridy = 5; panel.add(new JLabel("产品状态："), gbc);
			JTextField tfStatus = new JTextField(product.getProductStatus(), 20); tfStatus.setEditable(false);
			gbc.gridx = 1; panel.add(tfStatus, gbc);

			btnYes = new JButton("确认删除");
			btnNo = new JButton("取消");
			btnYes.addActionListener(this);
			btnNo.addActionListener(this);
			gbc.gridy = 6;
			JPanel btnPanel = new JPanel();
			btnPanel.add(btnYes); btnPanel.add(btnNo);
			panel.add(btnPanel, gbc);

			main.add(panel, BorderLayout.CENTER);
			setContentPane(main);
			setTitle("删除确认");
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btnYes) {
				if (new ProductDAOImpl().removeProduct(product.getIdProduct())) {
					JOptionPane.showMessageDialog(this, "删除成功！");
					action.refresh();
					dispose();
				} else {
					JOptionPane.showMessageDialog(this, "删除失败！");
				}
			} else if (e.getSource() == btnNo) {
				dispose();
			}
		}
	}
}