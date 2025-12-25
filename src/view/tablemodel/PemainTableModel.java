package view.tablemodel;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Pemain;

public class PemainTableModel extends AbstractTableModel {

    private List<Pemain> pemainList = new ArrayList<>();

    private final String[] columnNames = {
        "ID", "Nama", "Posisi", "Nomor", "Usia", "Status"
    };

    public void setData(List<Pemain> pemainList) {
        this.pemainList = pemainList;
        fireTableDataChanged();
    }

    public Pemain getPemainAt(int row) {
        return pemainList.get(row);
    }

    @Override
    public int getRowCount() {
        return pemainList.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int row, int column) {
        Pemain p = pemainList.get(row);
        return switch (column) {
            case 0 -> p.getIdPemain();
            case 1 -> p.getNamaPemain();
            case 2 -> p.getPosisi();
            case 3 -> p.getNomorPunggung();
            case 4 -> p.getUsia();
            case 5 -> p.getStatus();
            default -> null;
        };
    }
}
