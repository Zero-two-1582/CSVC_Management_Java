/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import db.DBConnection;
import java.sql.*;
import model.TaiKhoan;

public class TaiKhoanDAO {
    public TaiKhoan login(String user, String pass){
        String sql = "select * from TaiKhoan where TenDangNhap=? and MatKhau=?";
        try(Connection c = DBConnection.getConnection();
            PreparedStatement p = c.prepareStatement(sql)){
            p.setString(1, user);
            p.setString(2, pass);
            ResultSet rs = p.executeQuery();
            if(rs.next()){
                return new TaiKhoan(rs.getString("TenDangNhap"),
                                    rs.getString("MatKhau"),
                                    rs.getString("LoaiTaiKhoan"));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
