/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.kandidat.DAO;
import model.kandidat.ModelKandidat;

import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Pongo
 */

public class ControllerKandidat {
        private final DAO dao;

    public ControllerKandidat() {
        this.dao = new DAO();
    }

    public void tambahKandidat(String nama, String jalur,
                               double nilaiWriting, double nilaiCoding, double nilaiInterview)
            throws IllegalArgumentException, SQLException {

        validasiInput(nama, jalur, nilaiWriting, nilaiCoding, nilaiInterview);

        ModelKandidat kandidat = new ModelKandidat(nama, jalur, nilaiWriting, nilaiCoding, nilaiInterview);
        dao.tambahKandidat(kandidat);
    }

    public List<ModelKandidat> getAllKandidat() throws SQLException {
        return dao.getAllKandidat();
    }

    public ModelKandidat getKandidatById(int id) throws SQLException {
        return dao.getKandidatById(id);
    }

    public void updateKandidat(int id, String nama, String jalur,
                               double nilaiWriting, double nilaiCoding, double nilaiInterview)
            throws IllegalArgumentException, SQLException {

        validasiInput(nama, jalur, nilaiWriting, nilaiCoding, nilaiInterview);

        ModelKandidat kandidat = new ModelKandidat(nama, jalur, nilaiWriting, nilaiCoding, nilaiInterview);
        kandidat.setId(id);
        kandidat.hitungNilaiAkhir();

        dao.updateKandidat(kandidat);
    }

    public void deleteKandidat(int id) throws SQLException {
        dao.deleteKandidat(id);
    }

    private void validasiInput(String nama, String jalur,
                               double nilaiWriting, double nilaiCoding, double nilaiInterview)
            throws IllegalArgumentException {

        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama kandidat tidak boleh kosong.");
        }
        if (jalur == null || (!jalur.equals("Android Dev") && !jalur.equals("Web Developer"))) {
            throw new IllegalArgumentException("Jalur harus 'Android Dev' atau 'Web Developer'.");
        }
        validasiNilai("Writing",   nilaiWriting);
        validasiNilai("Coding",    nilaiCoding);
        validasiNilai("Interview", nilaiInterview);
    }

    private void validasiNilai(String namaField, double nilai) throws IllegalArgumentException {
        if (nilai < 0 || nilai > 100) {
            throw new IllegalArgumentException(
                "Nilai " + namaField + " harus berada di rentang 0–100."
            );
        }
    }
}
