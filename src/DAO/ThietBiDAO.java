/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import db.DBConnection;
import java.util.*;
import java.sql.*;
import model.ThietBi;

/**
 *
 * @author PC
 */
public class ThietBiDAO {
    public List<ThietBi> getAllThietBi(){
        List<ThietBi> list = new ArrayList<>();
        String sql = "select * from thietbi";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement p = conn.prepareStatement(sql);
                ResultSet rs = p.executeQuery()) {
            while(rs.next()){
                ThietBi tb = new ThietBi(rs.getString("maTB"), 
                        rs.getString("tenTB"),
                        rs.getString("loaiTB"),  
                        rs.getString("tinhTrang"), 
                        rs.getString("maPhong"),
                        rs.getDate("ngayMua"));
                list.add(tb);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public boolean insertThietBi(ThietBi tb){
        String sql = "insert into thietbi(maTB, tenTB, loaiTB, ngaymua, tinhtrang, maphong) values(?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tb.getMaTB());
            ps.setString(2, tb.getTenTB());
            ps.setString(3, tb.getLoaiTB());
            // chuyển java.util.date sang java.sql.date để truyền vào SQL:
            java.sql.Date sqlDate = new java.sql.Date(tb.getNgayMua().getTime());
            ps.setDate(4, sqlDate);
            ps.setString(5, tb.getTinhTrang());
            ps.setString(6, tb.getMaPhong());
            
            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean updateThietBi(ThietBi tb){
        String sql = "update thietbi set tenTB=?, loaiTB=?, ngaymua=?, tinhtrang=?, maphong=? where maTB=?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, tb.getTenTB());
                    ps.setString(2, tb.getLoaiTB());
                    java.sql.Date sqlDate = new java.sql.Date(tb.getNgayMua().getTime());
                    ps.setDate(3, sqlDate);
                    ps.setString(4, tb.getTinhTrang());
                    ps.setString(5, tb.getMaPhong());
                    ps.setString(6, tb.getMaTB());
                    return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean deleteThietBi(String maTB){
        String sql = "delete from thietbi where maTB=?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, maTB);
            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
