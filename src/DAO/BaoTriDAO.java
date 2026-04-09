/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import db.DBConnection;
import model.BaoTri;
import java.sql.*;
import java.util.*;
/**
 *
 * @author PC
 */
public class BaoTriDAO {
    public List<BaoTri> getAllBaoTri(){
        List<BaoTri> list = new ArrayList<>();
        String sql = "select * from baotri";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while(rs.next()){
                    BaoTri bt = new BaoTri(rs.getString("mabt"), 
                            rs.getString("matb"), rs.getDate("ngaybt"), 
                            rs.getString("noidung"), rs.getString("nhanvienPhuTrach"));
                    list.add(bt);
                }       
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public boolean insertBaoTri(BaoTri bt){
        String sql = "insert into baotri(maBT, maTB, ngayBT, noidung, nhanvienphutrach) values(?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, bt.getMaBT());
                    ps.setString(2, bt.getMaTB());
                    //chuyen java util date -> java sql date de truyen vao database
                    java.sql.Date sqlDate = new java.sql.Date(bt.getNgayBT().getTime());
                    ps.setDate(3, sqlDate);
                    ps.setString(4, bt.getNoiDung());
                    ps.setString(5, bt.getNhanvienPhuTrach());
                    return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean updateBaoTri(BaoTri bt){
        String sql = "update baotri set maTB=?, ngayBT=?, noidung=?, nhanvienphutrach=? where maBT=?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, bt.getMaTB());
                    //chuyen java util date -> java sql date de truyen vao database
                    java.sql.Date sqlDate = new java.sql.Date(bt.getNgayBT().getTime());
                    ps.setDate(2, sqlDate);
                    ps.setString(3, bt.getNoiDung());
                    ps.setString(4, bt.getNhanvienPhuTrach());
                    ps.setString(5, bt.getMaBT());
                    return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean deleteBaoTri(String maBT){
        String sql = "delete from baotri where maBT=?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, maBT);
                    return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

