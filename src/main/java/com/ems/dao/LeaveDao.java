package com.ems.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.ems.model.LeaveRequest;
import com.ems.util.DBConnection;

public class LeaveDao {

    // ------------------------- APPLY LEAVE -------------------------
    public static boolean applyLeave(int empId, String type, String from, String to, String reason) {

        String sql = "INSERT INTO leave_requests(employee_id, leave_type, from_date, to_date, reason, status) "
                   + "VALUES (?,?,?,?,?, 'Pending')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, type);
            ps.setString(3, from);
            ps.setString(4, to);
            ps.setString(5, reason);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // ------------------------ EMPLOYEE: MY LEAVES ------------------------
    public static List<LeaveRequest> getLeavesByEmployee(int empId) {
        List<LeaveRequest> list = new ArrayList<>();

        String sql = "SELECT * FROM leave_requests WHERE employee_id=? ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LeaveRequest lr = new LeaveRequest();

                lr.setId(rs.getInt("id"));
                lr.setEmployeeId(rs.getInt("employee_id"));
                lr.setLeaveType(rs.getString("leave_type"));
                lr.setFromDate(rs.getDate("from_date"));
                lr.setToDate(rs.getDate("to_date"));
                lr.setReason(rs.getString("reason"));
                lr.setStatus(rs.getString("status"));

                list.add(lr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    // ----------------------- ADMIN: ALL LEAVES -----------------------
    public static List<LeaveRequest> getAllLeaves() {
        List<LeaveRequest> list = new ArrayList<>();

        String sql = "SELECT lr.*, e.name AS emp_name "
                   + "FROM leave_requests lr "
                   + "JOIN employees e ON lr.employee_id = e.id "
                   + "ORDER BY lr.id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                LeaveRequest lr = new LeaveRequest();

                lr.setId(rs.getInt("id"));
                lr.setEmployeeId(rs.getInt("employee_id"));
                lr.setEmployeeName(rs.getString("emp_name"));
                lr.setLeaveType(rs.getString("leave_type"));
                lr.setFromDate(rs.getDate("from_date"));
                lr.setToDate(rs.getDate("to_date"));
                lr.setReason(rs.getString("reason"));
                lr.setStatus(rs.getString("status"));

                list.add(lr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    // ----------------------- UPDATE STATUS -----------------------
    public static int updateStatus(int leaveId, String status) {
        String sql = "UPDATE leave_requests SET status=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, leaveId);

            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
