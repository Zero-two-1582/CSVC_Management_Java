/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import db.DBConnection;
import java.util.*;
import java.sql.*;
import model.PhongHoc;
/**
 *
 * @author PC
 */
public class PhongHocDAO {
    public List<PhongHoc> getAllPhongHoc(){
        List<PhongHoc> list = new ArrayList<>();
        String sql = "select * from phonghoc";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement p = conn.prepareStatement(sql);
                ResultSet rs = p.executeQuery()){
            while(rs.next()){
                PhongHoc ph = new PhongHoc(
                rs.getString("MaPhong"),
                rs.getString("TenPhong"),
                rs.getString("LoaiPhong"),    
                rs.getString("ToaNha"),
                rs.getInt("SucChua"));
                list.add(ph);
            }
            
        }catch(SQLException e){
            e.printStackTrace();
        }
        return list;
    }
    public boolean insertPhongHoc(PhongHoc ph){
        String sql = "insert into phonghoc(maPhong, tenPhong, loaiPhong, sucChua, toaNha) values(?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, ph.getMaPhong());
            ps.setString(2, ph.getTenPhong());
            ps.setString(3, ph.getLoaiPhong());
            ps.setInt(4, ph.getSucChua());
            ps.setString(5, ph.getToaNha());
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean updatePhongHoc(PhongHoc ph){
        String sql = "update phonghoc set tenPhong=?, loaiPhong=?, sucChua=?, toaNha=? where maPhong=?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, ph.getTenPhong());
                    ps.setString(2, ph.getLoaiPhong());
                    ps.setInt(3, ph.getSucChua());
                    ps.setString(4, ph.getToaNha());
                    ps.setString(5, ph.getMaPhong());
                    return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean deletePhongHoc(String maPhong){
        String sql = "delete from phongHoc where maPhong=?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhong);
            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

