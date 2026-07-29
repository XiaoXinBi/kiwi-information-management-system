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
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.km.framework.control.action.Action;
import com.km.framework.model.dao.impl.ProcessingBatchDAOImpl;
import com.km.framework.model.entity.ProcessingBatch;

public class BatchModifyAction implements Action, ActionListener {
    private ProcessingBatch processingBatch = null;

    private JPanel panelBody = null;

    private DefaultTableModel tableModel = null;
    private JTable tableBody = null;
    private Vector<String> tableTitle = new Vector<>();
    private Vector<Vector<Object>> tableData = null;

    private JButton buttonModify = null;
    private JButton buttonRefresh = null;

    // 获取表格数据
    private Vector<Vector<Object>> getTableData(ProcessingBatch processingBatch) {
        this.processingBatch = processingBatch;
        Vector<Vector<Object>> temp = new Vector<>();
        List<ProcessingBatch> list = new ProcessingBatchDAOImpl().findMisUser(this.processingBatch);
        for (ProcessingBatch batch : list) {
            Vector<Object> temp2 = new Vector<>();
            temp2.add(batch.getIdBatch());
            temp2.add(batch.getRawMaterialId());
            temp2.add(batch.getBatchProcessingTime());
            temp2.add(batch.getPersonId());
            temp2.add(batch.getInspectionId());
            temp2.add(batch.getBatchProcessingProgress());
            temp2.add(batch.getBatchProcessingStatus());
            temp.add(temp2);
        }
        return temp;
    }

    // 刷新表格
    private void refresh() {
        this.tableBody.removeAll();
        this.tableBody.repaint();
        this.tableData = this.getTableData(new ProcessingBatch());
        this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
        this.tableBody.setModel(this.tableModel);
    }

    // 初始化界面
    private void init() {
        this.panelBody.setLayout(new BorderLayout());

        // 表格标题
        this.tableTitle.add("批次编号");
        this.tableTitle.add("原料ID");
        this.tableTitle.add("加工时间");
        this.tableTitle.add("负责人ID");
        this.tableTitle.add("检验ID");
        this.tableTitle.add("加工进度");
        this.tableTitle.add("加工状态");

        // 初始化表格
        this.tableModel = new DefaultTableModel(this.getTableData(new ProcessingBatch()), this.tableTitle);
        this.tableBody = new JTable(this.tableModel);
        JScrollPane scrollPane = new JScrollPane(this.tableBody);
        this.panelBody.add(scrollPane, BorderLayout.CENTER);

        // 按钮面板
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
        if (e.getSource() == this.buttonModify) {
            // 校验选中行数
            if (this.tableBody.getSelectedRowCount() != 1) {
                JOptionPane.showMessageDialog(this.panelBody, "只能修改一条批次记录！");
                return;
            }
            // 获取选中批次ID
            String id = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
            // 打开修改弹窗
            BatchModifyDialog modifyDialog = new BatchModifyDialog(id, this);
            modifyDialog.setBounds(1000, 500, 600, 700);
            modifyDialog.setVisible(true);
        } else if (e.getSource() == this.buttonRefresh) {
            this.refresh();
        }
    }

    // 修改弹窗内部类
    public class BatchModifyDialog extends JDialog implements ActionListener {
        private BatchModifyAction modifyAction = null;
        private ProcessingBatch processingBatch = null;

        private JPanel panelBody = null;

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
        private JTextArea areaProgress = null;
        private JLabel labelStatus = null;
        private JTextField tfStatus = null;

        private JButton buttonSave = null;
        private JButton buttonBack = null;

        // 初始化弹窗
        private void init() {
            this.panelBody = (JPanel) this.getContentPane();
            this.panelBody.setLayout(new GridBagLayout());

            GridBagConstraints constraints = new GridBagConstraints();
            constraints.anchor = GridBagConstraints.EAST;

            // 批次ID（不可编辑）
            this.labelIdBatch = new JLabel("批次编号：");
            constraints.gridx = 0;
            constraints.gridy = 0;
            this.panelBody.add(this.labelIdBatch, constraints);
            this.tfIdBatch = new JTextField(this.processingBatch.getIdBatch(), 16);
            this.tfIdBatch.setEditable(false);
            constraints.gridx = 1;
            constraints.gridy = 0;
            this.panelBody.add(this.tfIdBatch, constraints);

            // 原料ID
            this.labelRawMaterialId = new JLabel("原料ID：");
            constraints.gridx = 0;
            constraints.gridy = 1;
            this.panelBody.add(this.labelRawMaterialId, constraints);
            this.tfRawMaterialId = new JTextField(this.processingBatch.getRawMaterialId(), 16);
            constraints.gridx = 1;
            constraints.gridy = 1;
            this.panelBody.add(this.tfRawMaterialId, constraints);

            // 加工时间
            this.labelProcessingTime = new JLabel("加工时间：");
            constraints.gridx = 0;
            constraints.gridy = 2;
            this.panelBody.add(this.labelProcessingTime, constraints);
            this.tfProcessingTime = new JTextField(this.processingBatch.getBatchProcessingTime(), 16);
            constraints.gridx = 1;
            constraints.gridy = 2;
            this.panelBody.add(this.tfProcessingTime, constraints);

            // 负责人ID
            this.labelPersonId = new JLabel("负责人ID：");
            constraints.gridx = 0;
            constraints.gridy = 3;
            this.panelBody.add(this.labelPersonId, constraints);
            this.tfPersonId = new JTextField(this.processingBatch.getPersonId(), 16);
            constraints.gridx = 1;
            constraints.gridy = 3;
            this.panelBody.add(this.tfPersonId, constraints);

            // 检验ID
            this.labelInspectionId = new JLabel("检验ID：");
            constraints.gridx = 0;
            constraints.gridy = 4;
            this.panelBody.add(this.labelInspectionId, constraints);
            this.tfInspectionId = new JTextField(this.processingBatch.getInspectionId(), 16);
            constraints.gridx = 1;
            constraints.gridy = 4;
            this.panelBody.add(this.tfInspectionId, constraints);

            // 加工进度
            this.labelProgress = new JLabel("加工进度：");
            constraints.gridx = 0;
            constraints.gridy = 5;
            this.panelBody.add(this.labelProgress, constraints);
            this.areaProgress = new JTextArea(this.processingBatch.getBatchProcessingProgress(), 5, 16);
            JScrollPane scrollPane = new JScrollPane(this.areaProgress);
            constraints.gridx = 1;
            constraints.gridy = 5;
            this.panelBody.add(scrollPane, constraints);

            // 加工状态
            this.labelStatus = new JLabel("加工状态：");
            constraints.gridx = 0;
            constraints.gridy = 6;
            this.panelBody.add(this.labelStatus, constraints);
            this.tfStatus = new JTextField(this.processingBatch.getBatchProcessingStatus(), 16);
            constraints.gridx = 1;
            constraints.gridy = 6;
            this.panelBody.add(this.tfStatus, constraints);

            // 按钮面板
            JPanel panelButton = new JPanel();
            this.buttonSave = new JButton("保存");
            this.buttonSave.addActionListener(this);
            this.buttonBack = new JButton("还原");
            this.buttonBack.addActionListener(this);
            panelButton.add(this.buttonSave);
            panelButton.add(this.buttonBack);
            constraints.gridy = 7;
            this.panelBody.add(panelButton, constraints);

            this.setTitle("修改批次信息");
        }

        public BatchModifyDialog() {
        }

        public BatchModifyDialog(String batchId, BatchModifyAction modifyAction) {
            this.modifyAction = modifyAction;
            this.processingBatch = new ProcessingBatchDAOImpl().findProcessingBatchByBatch(batchId);
            this.init();
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == this.buttonSave) {
                // 获取修改后的值
                String idBatch = this.tfIdBatch.getText();
                String rawMaterialId = this.tfRawMaterialId.getText();
                String processingTime = this.tfProcessingTime.getText();
                String personId = this.tfPersonId.getText();
                String inspectionId = this.tfInspectionId.getText();
                String progress = this.areaProgress.getText();
                String status = this.tfStatus.getText();

                // 构造修改对象
                ProcessingBatch batch = new ProcessingBatch(idBatch, rawMaterialId, processingTime, personId,
                        inspectionId, progress, status);
                // 执行修改
                if (new ProcessingBatchDAOImpl().modifyProcessingBatch(batch)) {
                    JOptionPane.showMessageDialog(this, "修改成功！");
                    this.modifyAction.refresh();
                } else {
                    JOptionPane.showMessageDialog(this, "修改失败！");
                }
            } else if (e.getSource() == this.buttonBack) {
                // 还原原始数据
                this.tfRawMaterialId.setText(this.processingBatch.getRawMaterialId());
                this.tfProcessingTime.setText(this.processingBatch.getBatchProcessingTime());
                this.tfPersonId.setText(this.processingBatch.getPersonId());
                this.tfInspectionId.setText(this.processingBatch.getInspectionId());
                this.areaProgress.setText(this.processingBatch.getBatchProcessingProgress());
                this.tfStatus.setText(this.processingBatch.getBatchProcessingStatus());
            }
        }
    }
}