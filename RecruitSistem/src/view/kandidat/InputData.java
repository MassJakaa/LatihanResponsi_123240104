/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.kandidat;

import controller.ControllerKandidat;
import model.kandidat.ModelKandidat;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

/**
 *
 * @author Pongo
 */
public class InputData extends JDialog {

    private JTextField        tfNama;
    private JComboBox<String> cbJalur;
    private JTextField        tfWriting;
    private JTextField        tfCoding;
    private JTextField        tfInterview;

    private JButton btnSimpan;
    private JButton btnBatal;

    private final ControllerKandidat controller;
    private final ModelKandidat      kandidatEdit;  // null = mode tambah
    private boolean disimpan = false;

    public InputData(Frame parent, ControllerKandidat controller) {
        this(parent, controller, null);
    }

    public InputData(Frame parent, ControllerKandidat controller, ModelKandidat kandidatEdit) {
        super(parent, kandidatEdit == null ? "Tambah Kandidat" : "Edit Kandidat", true);
        this.controller   = controller;
        this.kandidatEdit = kandidatEdit;
        initUI();
        if (kandidatEdit != null) isiDataEdit();
        pack();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(15, 15, 10, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(5, 5, 5, 5);
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        tfNama      = new JTextField(18);
        cbJalur     = new JComboBox<>(new String[]{"Android Dev", "Web Developer"});
        tfWriting   = new JTextField(18);
        tfCoding    = new JTextField(18);
        tfInterview = new JTextField(18);
        btnSimpan   = new JButton("Simpan");
        btnBatal    = new JButton("Batal");

        btnSimpan.addActionListener(e -> aksiSimpan());
        btnBatal.addActionListener(e  -> dispose());

        String[] labels = {"Nama", "Jalur", "Nilai Writing", "Nilai Coding", "Nilai Interview"};
        JComponent[] fields = {tfNama, cbJalur, tfWriting, tfCoding, tfInterview};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridy = i;
            gbc.gridx = 0;
            panel.add(new JLabel(labels[i] + ":"), gbc);
            gbc.gridx = 1;
            panel.add(fields[i], gbc);
        }

        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBtn.add(btnBatal);
        panelBtn.add(btnSimpan);

        setLayout(new BorderLayout());
        add(panel,    BorderLayout.CENTER);
        add(panelBtn, BorderLayout.SOUTH);
    }

    private void aksiSimpan() {
        try {
            double writing   = parseNilai(tfWriting.getText(),   "Writing");
            double coding    = parseNilai(tfCoding.getText(),    "Coding");
            double interview = parseNilai(tfInterview.getText(), "Interview");

            if (kandidatEdit == null) {
                controller.tambahKandidat(
                    tfNama.getText().trim(),
                    cbJalur.getSelectedItem().toString(),
                    writing, coding, interview
                );
            } else {
                controller.updateKandidat(
                    kandidatEdit.getId(),
                    tfNama.getText().trim(),
                    cbJalur.getSelectedItem().toString(),
                    writing, coding, interview
                );
            }
            disimpan = true;
            dispose();

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + ex.getMessage(),
                "Error Database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void isiDataEdit() {
        tfNama.setText(kandidatEdit.getNama());
        cbJalur.setSelectedItem(kandidatEdit.getJalur());
        tfWriting.setText(String.valueOf(kandidatEdit.getNilaiWriting()));
        tfCoding.setText(String.valueOf(kandidatEdit.getNilaiCoding()));
        tfInterview.setText(String.valueOf(kandidatEdit.getNilaiInterview()));
    }

    private double parseNilai(String teks, String namaField) throws IllegalArgumentException {
        try {
            return Double.parseDouble(teks.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Nilai " + namaField + " harus berupa angka.");
        }
    }

    public boolean isDisimpan() { return disimpan; }
}
