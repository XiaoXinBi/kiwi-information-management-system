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
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.km.framework.control.action.Action;
import com.km.framework.model.dao.impl.ProcessingBatchDAOImpl;
import com.km.framework.model.entity.ProcessingBatch;

public class BatchDeleteAction implements Action, ActionListener {
    private ProcessingBatch processingBatch = null;

    private JPanel panelBody = null;

    private DefaultTableModel tableModel = null;
    private JTable tableBody = null;
    private Vector<String> tableTitle = new Vector<>();
    private Vector<Vector<Object>> tableData = null;

    private JButton buttonRemove = null;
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
        this.buttonRemove = new JButton("删除");
        this.buttonRemove.addActionListener(this);
        this.buttonRefresh = new JButton("刷新");
        this.buttonRefresh.addActionListener(this);
        panelButton.add(this.buttonRemove);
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
        if (e.getSource() == this.buttonRemove) {
            // 校验选中行数
            if (this.tableBody.getSelectedRowCount() != 1) {
                JOptionPane.showMessageDialog(this.panelBody, "只能删除一条批次记录！");
                return;
            }
            // 获取选中批次ID
            String id = this.tableBody.getValueAt(this.tableBody.getSelectedRow(), 0).toString();
            // 打开删除确认弹窗
            BatchDeleteDialog deleteDialog = new BatchDeleteDialog(id, this);
            deleteDialog.setBounds(1000, 500, 600, 700);
            deleteDialog.setVisible(true);
        } else if (e.getSource() == this.buttonRefresh) {
            this.refresh();
        }
    }

    // 删除确认弹窗内部类
    public class BatchDeleteDialog extends JDialog implements ActionListener {
        private BatchDeleteAction deleteAction = null;
        private ProcessingBatch processingBatch = null;

        private JPanel panelBody = null;

        private JLabel labelText = null;

        private JPanel panelMain = null;
        private JLabel labelId = null;
        private JTextField tfId = null;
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

        private JButton buttonYes = null;
        private JButton buttonNo = null;

        // 初始化弹窗
        private void init() {
            this.panelBody = (JPanel) this.getContentPane();
            this.panelBody.setLayout(new BorderLayout());

            // 提示文本
            this.labelText = new JLabel("确认要删除该批次记录吗？");
            this.labelText.setFont(new Font("宋体", Font.BOLD, 20));
            this.panelBody.add(this.labelText, BorderLayout.NORTH);

            // 详情面板
            this.panelMain = new JPanel(new GridBagLayout());
            GridBagConstraints constraints = new GridBagConstraints();
            constraints.anchor = GridBagConstraints.EAST;

            // 批次ID
            this.labelId = new JLabel("批次编号：");
            constraints.gridx = 0;
            constraints.gridy = 0;
            this.panelMain.add(this.labelId, constraints);
            this.tfId = new JTextField(this.processingBatch.getIdBatch(), 16);
            this.tfId.setEditable(false);
            constraints.gridx = 1;
            constraints.gridy = 0;
            this.panelMain.add(this.tfId, constraints);

            // 原料ID
            this.labelRawMaterialId = new JLabel("原料ID：");
            constraints.gridx = 0;
            constraints.gridy = 1;
            this.panelMain.add(this.labelRawMaterialId, constraints);
            this.tfRawMaterialId = new JTextField(this.processingBatch.getRawMaterialId(), 16);
            this.tfRawMaterialId.setEditable(false);
            constraints.gridx = 1;
            constraints.gridy = 1;
            this.panelMain.add(this.tfRawMaterialId, constraints);

            // 加工时间
            this.labelProcessingTime = new JLabel("加工时间：");
            constraints.gridx = 0;
            constraints.gridy = 2;
            this.panelMain.add(this.labelProcessingTime, constraints);
            this.tfProcessingTime = new JTextField(this.processingBatch.getBatchProcessingTime(), 16);
            this.tfProcessingTime.setEditable(false);
            constraints.gridx = 1;
            constraints.gridy = 2;
            this.panelMain.add(this.tfProcessingTime, constraints);

            // 负责人ID
            this.labelPersonId = new JLabel("负责人ID：");
            constraints.gridx = 0;
            constraints.gridy = 3;
            this.panelMain.add(this.labelPersonId, constraints);
            this.tfPersonId = new JTextField(this.processingBatch.getPersonId(), 16);
            this.tfPersonId.setEditable(false);
            constraints.gridx = 1;
            constraints.gridy = 3;
            this.panelMain.add(this.tfPersonId, constraints);

            // 检验ID
            this.labelInspectionId = new JLabel("检验ID：");
            constraints.gridx = 0;
            constraints.gridy = 4;
            this.panelMain.add(this.labelInspectionId, constraints);
            this.tfInspectionId = new JTextField(this.processingBatch.getInspectionId(), 16);
            this.tfInspectionId.setEditable(false);
            constraints.gridx = 1;
            constraints.gridy = 4;
            this.panelMain.add(this.tfInspectionId, constraints);

            // 加工进度
            this.labelProgress = new JLabel("加工进度：");
            constraints.gridx = 0;
            constraints.gridy = 5;
            this.panelMain.add(this.labelProgress, constraints);
            this.areaProgress = new JTextArea(this.processingBatch.getBatchProcessingProgress(), 5, 16);
            this.areaProgress.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(this.areaProgress);
            constraints.gridx = 1;
            constraints.gridy = 5;
            this.panelMain.add(scrollPane, constraints);

            // 加工状态
            this.labelStatus = new JLabel("加工状态：");
            constraints.gridx = 0;
            constraints.gridy = 6;
            this.panelMain.add(this.labelStatus, constraints);
            this.tfStatus = new JTextField(this.processingBatch.getBatchProcessingStatus(), 16);
            this.tfStatus.setEditable(false);
            constraints.gridx = 1;
            constraints.gridy = 6;
            this.panelMain.add(this.tfStatus, constraints);

            // 按钮面板
            JPanel panelButton = new JPanel();
            this.buttonYes = new JButton("确认");
            this.buttonYes.addActionListener(this);
            this.buttonNo = new JButton("取消");
            this.buttonNo.addActionListener(this);
            panelButton.add(this.buttonYes);
            panelButton.add(this.buttonNo);
            constraints.gridy = 7;
            this.panelMain.add(panelButton, constraints);

            this.panelBody.add(this.panelMain, BorderLayout.CENTER);
            this.setTitle("删除批次记录");
        }

        public BatchDeleteDialog() {
        }

        public BatchDeleteDialog(String idBatch, BatchDeleteAction deleteAction) {
            this.deleteAction = deleteAction;
            this.processingBatch = new ProcessingBatchDAOImpl().findProcessingBatchByBatch(idBatch);
            this.init();
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == this.buttonYes) {
                // 执行删除
                String idBatch = this.tfId.getText();
                if (new ProcessingBatchDAOImpl().removeProcessingBatch(idBatch)) {
                    JOptionPane.showMessageDialog(this, "删除成功！");
                    this.deleteAction.refresh();
                    this.dispose(); // 关闭弹窗
                } else {
                    JOptionPane.showMessageDialog(this, "删除失败！");
                }
            } else if (e.getSource() == this.buttonNo) {
                this.dispose(); // 关闭弹窗
            }
        }
    }
}