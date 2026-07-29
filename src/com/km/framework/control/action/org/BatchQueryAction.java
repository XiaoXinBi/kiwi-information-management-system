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
import com.km.framework.model.dao.impl.ProcessingBatchDAOImpl;
import com.km.framework.model.entity.ProcessingBatch;

public class BatchQueryAction implements ActionListener, Action {
    private ProcessingBatch processingBatch = null;

    private JPanel panelBody = null;

    private JPanel panelQuery = null;
    private JLabel labelIdBatch = null;
    private JTextField tfIdBatch = null;
    private JButton buttonQuery = null;
    private JButton buttonClear = null;

    private DefaultTableModel tableModel = null;
    private JTable tableBody = null;
    private Vector<String> tableTitle = new Vector<>();
    private Vector<Vector<Object>> tableData = null;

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
    private void refresh(ProcessingBatch processingBatch) {
        this.tableBody.removeAll();
        this.tableBody.repaint();
        this.tableData = this.getTableData(processingBatch);
        this.tableModel = new DefaultTableModel(this.tableData, this.tableTitle);
        this.tableBody.setModel(tableModel);
    }

    // 初始化界面
    private void init() {
        this.panelBody.setLayout(new BorderLayout());

        // 查询面板
        this.panelQuery = new JPanel(new GridLayout(1, 3));

        // 批次ID查询项
        JPanel panelId = new JPanel();
        this.labelIdBatch = new JLabel("批次编号：");
        this.tfIdBatch = new JTextField(15);
        panelId.add(this.labelIdBatch);
        panelId.add(this.tfIdBatch);
        this.panelQuery.add(panelId);

        // 按钮面板
        JPanel panelButton = new JPanel();
        this.buttonQuery = new JButton("查询");
        this.buttonQuery.addActionListener(this);
        this.buttonClear = new JButton("清空");
        this.buttonClear.addActionListener(this);
        panelButton.add(this.buttonQuery);
        panelButton.add(this.buttonClear);
        this.panelQuery.add(panelButton);

        this.panelBody.add(this.panelQuery, BorderLayout.NORTH);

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
    }

    @Override
    public void execute(JPanel panelWork) {
        this.panelBody = panelWork;
        this.init();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.buttonQuery) {
            String idBatch = this.tfIdBatch.getText();
            // 构造查询条件
            ProcessingBatch queryBatch = new ProcessingBatch();
            queryBatch.setIdBatch(idBatch);
            this.refresh(queryBatch);
        } else if (e.getSource() == this.buttonClear) {
            // 清空输入框
            this.tfIdBatch.setText("");
            // 刷新空条件查询
            this.refresh(new ProcessingBatch());
        }
    }
}