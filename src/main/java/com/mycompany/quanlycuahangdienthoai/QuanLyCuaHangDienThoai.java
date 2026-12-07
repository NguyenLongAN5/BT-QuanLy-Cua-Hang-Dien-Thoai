package com.mycompany.quanlycuahangdienthoai;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.sql.Connection;
import java.sql.SQLException;

public class QuanLyCuaHangDienThoai {

    public static void main(String[] args) {

        try (Connection conn = ConnectSQL.getConnection()) {

            if (conn == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "Kết nối SQL Server thất bại!"
                );
                return;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Lỗi kết nối SQL Server: " + e.getMessage()
            );
            return;
        }

        SwingUtilities.invokeLater(() -> {
            new FrmDangNhapp().setVisible(true);
        });
    }
}
