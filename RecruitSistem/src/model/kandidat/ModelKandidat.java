/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.kandidat;

/**
 *
 * @author Pongo
 */
public class ModelKandidat {

    private int    id;
    private String nama;
    private String jalur;
    private double nilaiWriting;
    private double nilaiCoding;
    private double nilaiInterview;
    private double nilaiAkhir;
    private String status;

    private static final double BATAS_MINIMUM = 85.0;

    public ModelKandidat() {}

    public ModelKandidat(String nama, String jalur,
                         double nilaiWriting, double nilaiCoding, double nilaiInterview) {
        this.nama           = nama;
        this.jalur          = jalur;
        this.nilaiWriting   = nilaiWriting;
        this.nilaiCoding    = nilaiCoding;
        this.nilaiInterview = nilaiInterview;
        hitungNilaiAkhir();
    }

    public ModelKandidat(int id, String nama, String jalur,
                         double nilaiWriting, double nilaiCoding, double nilaiInterview,
                         double nilaiAkhir, String status) {
        this.id             = id;
        this.nama           = nama;
        this.jalur          = jalur;
        this.nilaiWriting   = nilaiWriting;
        this.nilaiCoding    = nilaiCoding;
        this.nilaiInterview = nilaiInterview;
        this.nilaiAkhir     = nilaiAkhir;
        this.status         = status;
    }

    public void hitungNilaiAkhir() {
        this.nilaiAkhir = (nilaiWriting + nilaiCoding + nilaiInterview) / 3.0;
        this.status     = (nilaiAkhir >= BATAS_MINIMUM) ? "DITERIMA" : "TIDAK DITERIMA";
    }

    public int getId()                       { return id; }
    public void setId(int id)                { this.id = id; }

    public String getNama()                  { return nama; }
    public void setNama(String nama)         { this.nama = nama; }

    public String getJalur()                 { return jalur; }
    public void setJalur(String jalur)       { this.jalur = jalur; }

    public double getNilaiWriting()          { return nilaiWriting; }
    public void setNilaiWriting(double v)    { this.nilaiWriting = v; }

    public double getNilaiCoding()           { return nilaiCoding; }
    public void setNilaiCoding(double v)     { this.nilaiCoding = v; }

    public double getNilaiInterview()        { return nilaiInterview; }
    public void setNilaiInterview(double v)  { this.nilaiInterview = v; }

    public double getNilaiAkhir()            { return nilaiAkhir; }
    public void setNilaiAkhir(double v)      { this.nilaiAkhir = v; }

    public String getStatus()                { return status; }
    public void setStatus(String status)     { this.status = status; }

    @Override
    public String toString() {
        return String.format(
            "ModelKandidat{id=%d, nama='%s', jalur='%s', " +
            "writing=%.2f, coding=%.2f, interview=%.2f, akhir=%.2f, status='%s'}",
            id, nama, jalur, nilaiWriting, nilaiCoding, nilaiInterview, nilaiAkhir, status
        );
    }
}
