package com.bartin.visualapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardFrame extends JFrame {
    public DashboardFrame() {
        setTitle("Kütüphane Yönetim Sistemi - Ana Panel");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(25, 118, 210));
        JLabel headerLabel = new JLabel("Bartın Üniversitesi Kütüphane Yönetim Paneli");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerPanel.add(headerLabel);
        add(headerPanel, BorderLayout.NORTH);
        
        // Sidebar (Menu)
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new GridLayout(6, 1, 10, 10));
        sidebarPanel.setBackground(new Color(240, 240, 240));
        sidebarPanel.setPreferredSize(new Dimension(200, 0));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        
        JButton btnAddBook = new JButton("Yeni Kitap Ekle");
        JButton btnListBooks = new JButton("Kitapları Listele");
        JButton btnBorrow = new JButton("Kitap Ödünç Ver");
        JButton btnReturn = new JButton("Kitap İade Al");
        JButton btnLogout = new JButton("Çıkış Yap");
        
        sidebarPanel.add(btnAddBook);
        sidebarPanel.add(btnListBooks);
        sidebarPanel.add(btnBorrow);
        sidebarPanel.add(btnReturn);
        sidebarPanel.add(new JLabel("")); // spacer
        sidebarPanel.add(btnLogout);
        
        add(sidebarPanel, BorderLayout.WEST);
        
        // Main Content (Table)
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel contentTitle = new JLabel("Mevcut Kitaplar Listesi");
        contentTitle.setFont(new Font("Arial", Font.BOLD, 18));
        contentTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        contentPanel.add(contentTitle, BorderLayout.NORTH);
        
        String[] columns = {"Kitap ID", "Kitap Adı", "Yazar", "Durum"};
        String[][] data = {
            {"101", "Java Programlama", "Ahmet Yılmaz", "Mevcut"},
            {"102", "Veri Yapıları", "Ayşe Demir", "Ödünç Verildi"},
            {"103", "Ağ Teknolojileri", "Mehmet Kaya", "Mevcut"},
            {"104", "Yapay Zeka", "Zeynep Çelik", "Mevcut"},
            {"105", "Mobil Programlama", "Canan Öz", "Mevcut"}
        };
        
        JTable bookTable = new JTable(new DefaultTableModel(data, columns));
        bookTable.setRowHeight(30);
        contentPanel.add(new JScrollPane(bookTable), BorderLayout.CENTER);
        
        add(contentPanel, BorderLayout.CENTER);
        
        // Logout action
        btnLogout.addActionListener(e -> {
            dispose(); // Kapat Ana Panel
            new LoginFrame().setVisible(true); // Aç Login ekranı
        });
    }
}
