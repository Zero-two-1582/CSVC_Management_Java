/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;


public class BaoTri {
    private String maBT;
    private String maTB;
    private Date ngayBT;
    private String noiDung;
    private String nhanvienPhuTrach;

    public BaoTri(String maBT, String maTB, Date ngayBT, String noiDung, String nhanvienPhuTrach) {
        this.maBT = maBT;
        this.maTB = maTB;
        this.ngayBT = ngayBT;
        this.noiDung = noiDung;
        this.nhanvienPhuTrach = nhanvienPhuTrach;
    }

    public String getMaBT() {
        return maBT;
    }

    public void setMaBT(String maBT) {
        this.maBT = maBT;
    }

    public String getMaTB() {
        return maTB;
    }

    public void setMaTB(String maTB) {
        this.maTB = maTB;
    }

    public Date getNgayBT() {
        return ngayBT;
    }

    public void setNgayBT(Date ngayBT) {
        this.ngayBT = ngayBT;
    }

    public String getNoiDung() {
        return noiDung;
    }

    public void setNoiDung(String noiDung) {
        this.noiDung = noiDung;
    }

    public String getNhanvienPhuTrach() {
        return nhanvienPhuTrach;
    }

    public void setNhanvienPhuTrach(String nhanvienPhuTrach) {
        this.nhanvienPhuTrach = nhanvienPhuTrach;
    }

    

    

    

    
    
    
}
