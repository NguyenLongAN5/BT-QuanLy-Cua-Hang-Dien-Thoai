package com.mycompany.quanlycuahangdienthoai;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DienThoaiDA0 {

    // HIỂN THỊ DANH SÁCH ĐIỆN THOẠI
    public static void hienThi(DefaultTableModel model) {

        model.setRowCount(0);

        String sql = "SELECT * FROM dbo.DienThoai";

        try (
            Connection conn = ConnectSQL.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {

            while (rs.next()) {

                Object[] row = {
                    rs.getObject(1),
                    rs.getObject(2),
                    rs.getObject(3),
                    rs.getObject(4),
                    rs.getObject(5)
                };

                model.addRow(row);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Lỗi tải điện thoại: " + e.getMessage());
        }
    }

    // THÊM ĐIỆN THOẠI
    public static boolean them(String maSP, String tenSP,
            double gia, int soLuong, String hangSX,
            String mauSac, String dungLuong) {

        String sql = "INSERT INTO dbo.DienThoai "
                + "(MaSP, TenSP, Gia, SoLuong, HangSX, MauSac, DungLuong) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
            Connection conn = ConnectSQL.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, maSP);
            ps.setString(2, tenSP);
            ps.setDouble(3, gia);
            ps.setInt(4, soLuong);
            ps.setString(5, hangSX);
            ps.setString(6, mauSac);
            ps.setString(7, dungLuong);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Lỗi thêm điện thoại: " + e.getMessage());
            return false;
        }
    }
}