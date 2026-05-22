/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.kandidat;

import javax.swing.table.AbstractTableModel;
import java.util.List;

/**
 *
 * @author Pongo
 */

public class ModelTable extends AbstractTableModel {

    private static final String[] KOLOM = {
        "Name", "Path", "Writing", "Coding", "Interview", "Score", "Status"
    };

    private List<ModelKandidat> data;

    public ModelTable(List<ModelKandidat> data) {
        this.data = data;
    }

    @Override
    public int getRowCount()    { return data.size(); }

    @Override
    public int getColumnCount() { return KOLOM.length; }

    @Override
    public String getColumnName(int col) { return KOLOM[col]; }

    @Override
    public Object getValueAt(int row, int col) {
        ModelKandidat k = data.get(row);
        return switch (col) {
            case 0 -> k.getNama();
            case 1 -> k.getJalur();
            case 2 -> String.format("%.2f", k.getNilaiWriting());
            case 3 -> String.format("%.2f", k.getNilaiCoding());
            case 4 -> String.format("%.2f", k.getNilaiInterview());
            case 5 -> String.format("%.2f", k.getNilaiAkhir());
            case 6 -> k.getStatus();
            default -> "";
        };
    }

    @Override
    public boolean isCellEditable(int row, int col) { return false; }

    public void setData(List<ModelKandidat> data) {
        this.data = data;
        fireTableDataChanged();
    }

    public ModelKandidat getKandidatAt(int row) {
        return data.get(row);
    }
}
