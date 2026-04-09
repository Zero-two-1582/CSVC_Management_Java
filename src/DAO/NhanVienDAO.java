/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import db.DBConnection;
import model.NhanVien;
import java.util.*;
import java.sql.*;
/**
 *
 * @author PC
 */
public class NhanVienDAO {
    public List<NhanVien> getAllNhanVien(){
        List<NhanVien> list = new ArrayList<>();
        String sql = "select * from nhanvien";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                NhanVien nv = new NhanVien(rs.getString("maNV"), rs.getString("hoTen"), rs.getString("chucVu"), rs.getString("phongCongTac"));
                list.add(nv);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    } 
    public boolean insertNhanVien(NhanVien nv){
        String sql = "insert into nhanvien(manv, hoten, chucvu, phongcongtac) values(?,?,?,?)";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, nv.getMaNV());
                    ps.setString(2, nv.getHoTen());
                    ps.setString(3, nv.getChucVu());
                    ps.setString(4, nv.getPhongCongTac());
                    return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean updateNhanvien(NhanVien nv){
        String sql = "update nhanvien set hoten=?, chucvu=?, phongcongtac=? where manv=?";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, nv.getHoTen());
                    ps.setString(2, nv.getChucVu());
                    ps.setString(3, nv.getPhongCongTac());
                    ps.setString(4, nv.getMaNV());
                    return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean deleteNhanVien(String maNV){
        String sql = "delete from nhanvien where maNV=?";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maNV);
            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
