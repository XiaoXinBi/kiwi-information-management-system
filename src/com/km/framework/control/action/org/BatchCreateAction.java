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
import com.km.framework.model.dao.impl.ProcessingBatchDAOImpl;
import com.km.framework.model.entity.ProcessingBatch;

public class BatchCreateAction implements Action, ActionListener {
    private JPanel panelBody = null;

    private JPanel panelMain = null;
    private JLabel labelIdBatch = null;
    private JTextField tfIdBatch = null;
    private JLabel labelRawMaterialId = null;
    private JTextField tfRawMaterialId = null;
    private JLabel labelProcessingTime = null;
    private JTextField tfProcessingTime = null;
    private JLabel labelPersonId = null;
    private JTextField tfPersonId = null;
    private JLabel labelInspectionId = null;
    private JTextField tfInspectionId = null;
    private JLabel labelProgress = null;
    private JTextField tfProgress = null;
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

        this.labelIdBatch = new JLabel("批次编号：");
        this.labelIdBatch.setFont(LABEL_FONT);
        constraints.gridx = 0;
        constraints.gridy = 0;
        this.panelMain.add(this.labelIdBatch, constraints);

        this.tfIdBatch = new JTextField(45);
        this.tfIdBatch.setFont(TEXT_FONT);
        this.tfIdBatch.setPreferredSize(new Dimension(0, 38));
        constraints.gridx = 1;
        constraints.gridy = 0;
        this.panelMain.add(this.tfIdBatch, constraints);

        this.labelRawMaterialId = new JLabel("原料ID：");
        this.labelRawMaterialId.setFont(LABEL_FONT);
        constraints.gridx = 0;
        constraints.gridy = 1;
        this.panelMain.add(this.labelRawMaterialId, constraints);

        this.tfRawMaterialId = new JTextField(45);
        this.tfRawMaterialId.setFont(TEXT_FONT);
        this.tfRawMaterialId.setPreferredSize(new Dimension(0, 38));
        constraints.gridx = 1;
        constraints.gridy = 1;
        this.panelMain.add(this.tfRawMaterialId, constraints);

        this.labelProcessingTime = new JLabel("加工时间：");
        this.labelProcessingTime.setFont(LABEL_FONT);
        constraints.gridx = 0;
        constraints.gridy = 2;
        this.panelMain.add(this.labelProcessingTime, constraints);

        this.tfProcessingTime = new JTextField(45);
        this.tfProcessingTime.setFont(TEXT_FONT);
        this.tfProcessingTime.setPreferredSize(new Dimension(0, 38));
        constraints.gridx = 1;
        constraints.gridy = 2;
        this.panelMain.add(this.tfProcessingTime, constraints);

        this.labelPersonId = new JLabel("负责人ID：");
        this.labelPersonId.setFont(LABEL_FONT);
        constraints.gridx = 0;
        constraints.gridy = 3;
        this.panelMain.add(this.labelPersonId, constraints);

        this.tfPersonId = new JTextField(45);
        this.tfPersonId.setFont(TEXT_FONT);
        this.tfPersonId.setPreferredSize(new Dimension(0, 38));
        constraints.gridx = 1;
        constraints.gridy = 3;
        this.panelMain.add(this.tfPersonId, constraints);

        this.labelInspectionId = new JLabel("检验ID：");
        this.labelInspectionId.setFont(LABEL_FONT);
        constraints.gridx = 0;
        constraints.gridy = 4;
        this.panelMain.add(this.labelInspectionId, constraints);

        this.tfInspectionId = new JTextField(45);
        this.tfInspectionId.setFont(TEXT_FONT);
        this.tfInspectionId.setPreferredSize(new Dimension(0, 38));
        constraints.gridx = 1;
        constraints.gridy = 4;
        this.panelMain.add(this.tfInspectionId, constraints);

        this.labelProgress = new JLabel("加工进度：");
        this.labelProgress.setFont(LABEL_FONT);
        constraints.gridx = 0;
        constraints.gridy = 5;
        this.panelMain.add(this.labelProgress, constraints);

        this.tfProgress = new JTextField(45);
        this.tfProgress.setFont(TEXT_FONT);
        this.tfProgress.setPreferredSize(new Dimension(0, 38));
        constraints.gridx = 1;
        constraints.gridy = 5;
        this.panelMain.add(this.tfProgress, constraints);

        this.labelStatus = new JLabel("加工状态：");
        this.labelStatus.setFont(LABEL_FONT);
        constraints.gridx = 0;
        constraints.gridy = 6;
        this.panelMain.add(this.labelStatus, constraints);

        this.tfStatus = new JTextField(45);
        this.tfStatus.setFont(TEXT_FONT);
        this.tfStatus.setPreferredSize(new Dimension(0, 38));
        constraints.gridx = 1;
        constraints.gridy = 6;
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
            String idBatch = this.tfIdBatch.getText();
            String rawMaterialId = this.tfRawMaterialId.getText();
            String processingTime = this.tfProcessingTime.getText();
            String personId = this.tfPersonId.getText();
            String inspectionId = this.tfInspectionId.getText();
            String progress = this.tfProgress.getText();
            String status = this.tfStatus.getText();

            if (idBatch == null || idBatch.isEmpty() ||
                rawMaterialId == null || rawMaterialId.isEmpty() ||
                processingTime == null || processingTime.isEmpty() ||
                personId == null || personId.isEmpty() ||
                inspectionId == null || inspectionId.isEmpty() ||
                progress == null || progress.isEmpty() ||
                status == null || status.isEmpty()) {
                JOptionPane.showMessageDialog(this.panelBody, "所有字段不能为空！");
                return;
            }

            if (new ProcessingBatchDAOImpl().addProcessingBatch(new ProcessingBatch(
                    idBatch, rawMaterialId, processingTime, personId, inspectionId, progress, status))) {
                JOptionPane.showMessageDialog(this.panelBody, "批次新增成功！");
                resetFields();
            } else {
                JOptionPane.showMessageDialog(this.panelBody, "批次新增失败！");
            }
        } else if (e.getSource() == this.buttonReset) {
            resetFields();
        }
    }

    private void resetFields() {
        this.tfIdBatch.setText("");
        this.tfRawMaterialId.setText("");
        this.tfProcessingTime.setText("");
        this.tfPersonId.setText("");
        this.tfInspectionId.setText("");
        this.tfProgress.setText("");
        this.tfStatus.setText("");
    }
}