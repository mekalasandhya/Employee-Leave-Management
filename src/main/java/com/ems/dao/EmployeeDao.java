package com.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.ems.model.Employee;
import com.ems.util.DBConnection;

public class EmployeeDao {

    public static Employee login(String username, String password) {

        Employee emp = null;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM employees WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setusername(rs.getString("username"));   // FIXED
                emp.setPassword(rs.getString("password"));
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return emp;
    }

    public static Employee getEmployeeById(int id) {

        Employee emp = null;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM employees WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setusername(rs.getString("username"));   // FIXED
                emp.setPassword(rs.getString("password"));
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return emp;
    }
}
