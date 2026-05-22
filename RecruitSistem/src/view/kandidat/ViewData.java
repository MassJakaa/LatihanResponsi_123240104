/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.kandidat;

import controller.ControllerKandidat;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import model.kandidat.ModelKandidat;
import model.kandidat.ModelTable;

/**
 *
 * @author Pongo
 */

public class ViewData extends JFrame {

    private JTable               tabelKandidat;
    private ModelTable           modelTable;
    private JTextField           tfNama;
    private JComboBox<String>    cbJalur;
    private JTextField           tfWriting;
    private JTextField           tfCoding;
    private JTextField           tfInterview;
    private JButton              btnAdd;
    private JButton              btnUpdate;
    private JButton              btnDelete;
    private JButton              btnClear;

    private final ControllerKandidat controller;
    private int selectedId = -1;

    public ViewData() {
        this.controller = new ControllerKandidat();
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("Sistem Rekrutmen PT. OOP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getRootPane().setBorder(new EmptyBorder(10, 10, 10, 10));

        add(buatPanelTabel(), BorderLayout.CENTER);
        add(buatPanelInput(),  BorderLayout.EAST);
    }

    private JPanel buatPanelTabel() {
        modelTable   = new ModelTable(List.of());
        tabelKandidat = new JTable(modelTable);
        tabelKandidat.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelKandidat.setRowHeight(24);
        tabelKandidat.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        tabelKandidat.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String status = value == null ? "" : value.toString();
                if (!isSelected) {
                    setForeground("DITERIMA".equals(status)
                        ? new Color(0, 128, 0)
                        : Color.RED);
                }
                return this;
            }
        });

        tabelKandidat.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) isiFormDariBaris();
        });

        JScrollPane scroll = new JScrollPane(tabelKandidat);
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatPanelInput() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setPreferredSize(new Dimension(200, 0));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            new EmptyBorder(10, 10, 10, 10)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill   = GridBagConstraints.HORIZONTAL;
        gbc.gridx  = 0;
        gbc.weightx = 1.0;

        tfNama      = new JTextField();
        cbJalur     = new JComboBox<>(new String[]{"Android Dev", "Web Developer"});
        tfWriting   = new JTextField();
        tfCoding    = new JTextField();
        tfInterview = new JTextField();

        btnAdd    = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear  = new JButton("Clear");

        btnAdd.addActionListener(e    -> aksiAdd());
        btnUpdate.addActionListener(e -> aksiUpdate());
        btnDelete.addActionListener(e -> aksiDelete());
        btnClear.addActionListener(e  -> bersihkanForm());

        int row = 0;
        panel.add(labelBold("Name"),      posisi(gbc, row++));
        panel.add(tfNama,                 posisi(gbc, row++));
        panel.add(labelBold("Path"),      posisi(gbc, row++));
        panel.add(cbJalur,                posisi(gbc, row++));
        panel.add(labelBold("Writing"),   posisi(gbc, row++));
        panel.add(tfWriting,              posisi(gbc, row++));
        panel.add(labelBold("Coding"),    posisi(gbc, row++));
        panel.add(tfCoding,               posisi(gbc, row++));
        panel.add(labelBold("Interview"), posisi(gbc, row++));
        panel.add(tfInterview,            posisi(gbc, row++));

        gbc.gridy = row++;
        gbc.weighty = 1.0;
        panel.add(Box.createVerticalGlue(), gbc);
        gbc.weighty = 0;

        panel.add(btnAdd,    posisi(gbc, row++));
        panel.add(btnUpdate, posisi(gbc, row++));
        panel.add(btnDelete, posisi(gbc, row++));
        panel.add(btnClear,  posisi(gbc, row));

        return panel;
    }

    private GridBagConstraints posisi(GridBagConstraints gbc, int row) {
        gbc.gridy = row;
        return gbc;
    }

    private JLabel labelBold(String teks) {
        JLabel label = new JLabel(teks);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        return label;
    }

    private void aksiAdd() {
        try {
            controller.tambahKandidat(
                tfNama.getText().trim(),
                cbJalur.getSelectedItem().toString(),
                parseNilai(tfWriting.getText(),   "Writing"),
                parseNilai(tfCoding.getText(),    "Coding"),
                parseNilai(tfInterview.getText(), "Interview")
            );
            loadData();
            bersihkanForm();
            tampilPesan("Data kandidat berhasil ditambahkan.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            tampilPesan(ex.getMessage(), "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            tampilPesan("Gagal menambahkan data: " + ex.getMessage(), "Error Database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void aksiUpdate() {
        if (selectedId < 0) {
            tampilPesan("Pilih kandidat yang akan diubah terlebih dahulu.", "Perhatian", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            controller.updateKandidat(
                selectedId,
                tfNama.getText().trim(),
                cbJalur.getSelectedItem().toString(),
                parseNilai(tfWriting.getText(),   "Writing"),
                parseNilai(tfCoding.getText(),    "Coding"),
                parseNilai(tfInterview.getText(), "Interview")
            );
            loadData();
            bersihkanForm();
            tampilPesan("Data kandidat berhasil diperbarui.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            tampilPesan(ex.getMessage(), "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            tampilPesan("Gagal memperbarui data: " + ex.getMessage(), "Error Database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void aksiDelete() {
        if (selectedId < 0) {
            tampilPesan("Pilih kandidat yang akan dihapus terlebih dahulu.", "Perhatian", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Hapus data kandidat ini?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                controller.deleteKandidat(selectedId);
                loadData();
                bersihkanForm();
                tampilPesan("Data kandidat berhasil dihapus.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                tampilPesan("Gagal menghapus data: " + ex.getMessage(), "Error Database", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void isiFormDariBaris() {
        int row = tabelKandidat.getSelectedRow();
        if (row < 0) return;

        ModelKandidat k = modelTable.getKandidatAt(row);
        selectedId = k.getId();
        tfNama.setText(k.getNama());
        cbJalur.setSelectedItem(k.getJalur());
        tfWriting.setText(String.valueOf(k.getNilaiWriting()));
        tfCoding.setText(String.valueOf(k.getNilaiCoding()));
        tfInterview.setText(String.valueOf(k.getNilaiInterview()));
    }

    private void loadData() {
        try {
            List<ModelKandidat> list = controller.getAllKandidat();
            modelTable.setData(list);
        } catch (SQLException ex) {
            tampilPesan("Gagal memuat data: " + ex.getMessage(), "Error Database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void bersihkanForm() {
        selectedId = -1;
        tfNama.setText("");
        cbJalur.setSelectedIndex(0);
        tfWriting.setText("");
        tfCoding.setText("");
        tfInterview.setText("");
        tabelKandidat.clearSelection();
    }

    private double parseNilai(String teks, String namaField) throws IllegalArgumentException {
        try {
            return Double.parseDouble(teks.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Nilai " + namaField + " harus berupa angka.");
        }
    }

    private void tampilPesan(String pesan, String judul, int tipe) {
        JOptionPane.showMessageDialog(this, pesan, judul, tipe);
    }
}

