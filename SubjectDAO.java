/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.dao;

import com.lab.bean.SubjectBean;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO {
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/lab7_db", "root", "admin");
    }

    public void addSubject(SubjectBean sb) throws Exception {
        try (Connection conn = getConnection()) {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO registered_subjects (matric_no, subject_code, subject_name) VALUES (?,?,?)");
            ps.setString(1, sb.getMatricNo());
            ps.setString(2, sb.getSubjectCode());
            ps.setString(3, sb.getSubjectName());
            ps.executeUpdate();
        }
    }

    public List<SubjectBean> getSubjectsByMatric(String matric) throws Exception {
        List<SubjectBean> list = new ArrayList<>();
        try (Connection conn = getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM registered_subjects WHERE matric_no=?");
            ps.setString(1, matric);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                SubjectBean sb = new SubjectBean();
                sb.setId(rs.getInt("id"));
                sb.setMatricNo(rs.getString("matric_no"));
                sb.setSubjectCode(rs.getString("subject_code"));
                sb.setSubjectName(rs.getString("subject_name"));
                list.add(sb);
            }
        }
        return list;
    }

    public void deleteSubject(int id) throws Exception {
        try (Connection conn = getConnection()) {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM registered_subjects WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}