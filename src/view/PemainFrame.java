package view;

import java.awt.Dimension;
import java.awt.Font;
import javax.swing.*;

import net.miginfocom.swing.MigLayout;
import view.tablemodel.PemainTableModel;

public class PemainFrame extends JFrame {

    private final JTextField searchField = new JTextField(30);
    private final JButton addButton = new JButton("Tambah Pemain");
    private final JButton refreshButton = new JButton("Refresh");
    private final JButton deleteButton = new JButton("Hapus");

    private final JLabel totalRecordsLabel = new JLabel("0 Pemain");
    private final JTable pemainTable = new JTable();
    private final PemainTableModel pemainTableModel = new PemainTableModel();
    private final JProgressBar progressBar = new JProgressBar();

    public PemainFrame() {
        initUI();
    }

    private void initUI() {
        setTitle("Manajemen Pemain Persib");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new MigLayout(
                "fill, insets 20",
                "[grow,fill]",
                "[]10[]10[grow,fill]10[]10[]"));

        pemainTable.setModel(pemainTableModel);
        progressBar.setStringPainted(true);

        add(new JLabel("Daftar Pemain Persib"), "wrap");

        JPanel searchPanel = new JPanel(new MigLayout(""));
        searchPanel.add(new JLabel("Cari:"));
        searchPanel.add(searchField, "growx");

        JPanel buttonPanel = new JPanel(new MigLayout("right"));
        addButton.setFont(addButton.getFont().deriveFont(Font.BOLD));
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(addButton);

        JPanel topPanel = new JPanel(
        new MigLayout("fillx", "[grow][]", "[]")
);

topPanel.add(searchPanel, "growx");
topPanel.add(buttonPanel, "right");

add(topPanel, "growx, wrap");


        add(new JScrollPane(pemainTable), "growx, growy, wrap");
pemainTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

pemainTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
pemainTable.setRowHeight(26);
pemainTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);


        add(progressBar, "growx, h 20!, wrap");
        add(totalRecordsLabel, "right");

        pack();
        setMinimumSize(new Dimension(1100, 650));
        setLocationRelativeTo(null);
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getRefreshButton() {
        return refreshButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public JTable getPemainTable() {
        return pemainTable;
    }

    public PemainTableModel getPemainTableModel() {
        return pemainTableModel;
    }

    public JProgressBar getProgressBar() {
        return progressBar;
    }

    public JLabel getTotalRecordsLabel() {
        return totalRecordsLabel;
    }
}
