/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author PC
 */
public class NhanVien {
    private String maNV, hoTen, chucVu, phongCongTac;

    public NhanVien(String maNV, String hoTen, String chucVu, String phongCongTac) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.chucVu = chucVu;
        this.phongCongTac = phongCongTac;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }

    public String getPhongCongTac() {
        return phongCongTac;
    }

    public void setPhongCongTac(String phongCongTac) {
        this.phongCongTac = phongCongTac;
    }
    
}
