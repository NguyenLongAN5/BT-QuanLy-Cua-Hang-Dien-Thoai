/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlycuahangdienthoai;

import javax.swing.*;
import java.awt.*;

public class FrmDangNhapp extends JFrame {

    private JTextField txtTaiKhoan;
    private JPasswordField txtMatKhau;

    public FrmDangNhapp() {
        setTitle("Đăng nhập hệ thống");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Color.WHITE);

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(25, 105, 190));

        JLabel title = new JLabel(
            "QUẢN LÝ CỬA HÀNG ĐIỆN THOẠI",
            SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "ĐĂNG NHẬP HỆ THỐNG",
            SwingConstants.CENTER
        );
        subtitle.setFont(new Font("Arial", Font.BOLD, 20));
        subtitle.setForeground(Color.WHITE);

        header.add(title);
        header.add(subtitle);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUser = new JLabel("Tài khoản:");
        lblUser.setFont(new Font("Arial", Font.PLAIN, 19));

        txtTaiKhoan = new JTextField(20);
        txtTaiKhoan.setFont(new Font("Arial", Font.PLAIN, 19));

        JLabel lblPass = new JLabel("Mật khẩu:");
        lblPass.setFont(new Font("Arial", Font.PLAIN, 19));

        txtMatKhau = new JPasswordField(20);
        txtMatKhau.setFont(new Font("Arial", Font.PLAIN, 19));

        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(lblUser, gbc);

        gbc.gridx = 1;
        form.add(txtTaiKhoan, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(lblPass, gbc);

        gbc.gridx = 1;
        form.add(txtMatKhau, gbc);

        JButton btnLogin = new JButton("ĐĂNG NHẬP");
        JButton btnExit = new JButton("THOÁT");

        btnLogin.setFont(new Font("Arial", Font.BOLD, 16));
        btnExit.setFont(new Font("Arial", Font.BOLD, 16));

        btnLogin.setBackground(new Color(25, 105, 190));
        btnLogin.setForeground(Color.WHITE);

        JPanel buttons = new JPanel();
        buttons.setBackground(Color.WHITE);
        buttons.add(btnLogin);
        buttons.add(btnExit);

        main.add(header, BorderLayout.NORTH);
        main.add(form, BorderLayout.CENTER);
        main.add(buttons, BorderLayout.SOUTH);

        setContentPane(main);

        btnLogin.addActionListener(e -> dangNhap());
        btnExit.addActionListener(e -> System.exit(0));

        getRootPane().setDefaultButton(btnLogin);
    }

    private void dangNhap() {

        String taiKhoan = txtTaiKhoan.getText().trim();
        String matKhau = new String(txtMatKhau.getPassword());

        if (taiKhoan.isEmpty() || matKhau.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Vui lòng nhập tài khoản và mật khẩu!"
            );
            return;
        }

        if (taiKhoan.equals("admin")
                && matKhau.equals("123456")) {

            JOptionPane.showMessageDialog(
                this, "Đăng nhập thành công!"
            );

            JFrame frame = new JFrame(
                "QUẢN LÝ CỬA HÀNG ĐIỆN THOẠI"
            );

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new FrmTrangChu());
            frame.setSize(1000, 650);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            dispose();

        } else {
            JOptionPane.showMessageDialog(
                this, "Sai tài khoản hoặc mật khẩu!"
            );
            txtMatKhau.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FrmDangNhapp().setVisible(true);
        });
    }
}