package model;

import com.google.gson.annotations.SerializedName;

public class Pemain {

    @SerializedName("id_pemain")
    private int idPemain;

    @SerializedName("nama_pemain")
    private String namaPemain;

    @SerializedName("posisi")
    private String posisi;

    @SerializedName("nomor_punggung")
    private int nomorPunggung;

    @SerializedName("usia")
    private int usia;

    @SerializedName("status")
    private String status;

    public int getIdPemain() {
        return idPemain;
    }

    public void setIdPemain(int idPemain) {
        this.idPemain = idPemain;
    }

    public String getNamaPemain() {
        return namaPemain;
    }

    public void setNamaPemain(String namaPemain) {
        this.namaPemain = namaPemain;
    }

    public String getPosisi() {
        return posisi;
    }

    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }

    public int getNomorPunggung() {
        return nomorPunggung;
    }

    public void setNomorPunggung(int nomorPunggung) {
        this.nomorPunggung = nomorPunggung;
    }

    public int getUsia() {
        return usia;
    }

    public void setUsia(int usia) {
        this.usia = usia;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
