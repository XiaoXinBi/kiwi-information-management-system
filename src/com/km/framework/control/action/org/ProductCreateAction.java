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
import com.km.framework.model.dao.impl.ProductDAOImpl;
import com.km.framework.model.entity.Product;

public class ProductCreateAction implements Action, ActionListener {
	private JPanel panelBody = null;

	private JPanel panelMain = null;
	private JLabel labelProductId = null;
	private JTextField tfProductId = null;
	private JLabel labelSpecification = null;
	private JTextField tfSpecification = null;
	private JLabel labelQuantity = null;
	private JTextField tfQuantity = null;
	private JLabel labelProDate = null;
	private JTextField tfProDate = null;
	private JLabel labelShelfLife = null;
	private JTextField tfShelfLife = null;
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

		this.labelProductId = new JLabel("产品编号：");
		this.labelProductId.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 0;
		this.panelMain.add(this.labelProductId, constraints);

		this.tfProductId = new JTextField(45);
		this.tfProductId.setFont(TEXT_FONT);
		this.tfProductId.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 0;
		this.panelMain.add(this.tfProductId, constraints);

		this.labelSpecification = new JLabel("产品规格：");
		this.labelSpecification.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 1;
		this.panelMain.add(this.labelSpecification, constraints);

		this.tfSpecification = new JTextField(45);
		this.tfSpecification.setFont(TEXT_FONT);
		this.tfSpecification.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 1;
		this.panelMain.add(this.tfSpecification, constraints);

		this.labelQuantity = new JLabel("产品数量：");
		this.labelQuantity.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 2;
		this.panelMain.add(this.labelQuantity, constraints);

		this.tfQuantity = new JTextField(45);
		this.tfQuantity.setFont(TEXT_FONT);
		this.tfQuantity.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 2;
		this.panelMain.add(this.tfQuantity, constraints);

		this.labelProDate = new JLabel("生产日期：");
		this.labelProDate.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 3;
		this.panelMain.add(this.labelProDate, constraints);

		this.tfProDate = new JTextField(45);
		this.tfProDate.setFont(TEXT_FONT);
		this.tfProDate.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 3;
		this.panelMain.add(this.tfProDate, constraints);

		this.labelShelfLife = new JLabel("保质期：");
		this.labelShelfLife.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 4;
		this.panelMain.add(this.labelShelfLife, constraints);

		this.tfShelfLife = new JTextField(45);
		this.tfShelfLife.setFont(TEXT_FONT);
		this.tfShelfLife.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 4;
		this.panelMain.add(this.tfShelfLife, constraints);

		this.labelStatus = new JLabel("产品状态：");
		this.labelStatus.setFont(LABEL_FONT);
		constraints.gridx = 0;
		constraints.gridy = 5;
		this.panelMain.add(this.labelStatus, constraints);

		this.tfStatus = new JTextField(45);
		this.tfStatus.setFont(TEXT_FONT);
		this.tfStatus.setPreferredSize(new Dimension(0, 38));
		constraints.gridx = 1;
		constraints.gridy = 5;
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
		if (e.getSource() == this.buttonInsert) {
			String idProduct = this.tfProductId.getText();
			String spec = this.tfSpecification.getText();
			String quantity = this.tfQuantity.getText();
			String proDate = this.tfProDate.getText();
			String shelfLife = this.tfShelfLife.getText();
			String status = this.tfStatus.getText();

			if (idProduct == null || idProduct.isEmpty()
					|| spec == null || spec.isEmpty()
					|| quantity == null || quantity.isEmpty()
					|| proDate == null || proDate.isEmpty()
					|| shelfLife == null || shelfLife.isEmpty()
					|| status == null || status.isEmpty()) {
				JOptionPane.showMessageDialog(panelBody, "所有字段不能为空！");
				return;
			}

			Product product = new Product(idProduct, spec, quantity, proDate, shelfLife, status);
			if (new ProductDAOImpl().addProduct(product)) {
				JOptionPane.showMessageDialog(panelBody, "产品新增成功！");
				resetFields();
			} else {
				JOptionPane.showMessageDialog(panelBody, "新增失败！");
			}

		} else if (e.getSource() == this.buttonReset) {
			resetFields();
		}
	}

	private void resetFields() {
		this.tfProductId.setText("");
		this.tfSpecification.setText("");
		this.tfQuantity.setText("");
		this.tfProDate.setText("");
		this.tfShelfLife.setText("");
		this.tfStatus.setText("");
	}
}