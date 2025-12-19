package com.internship.dao;

import com.internship.model.InternshipApplication;
import com.internship.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InternshipDAOImpl implements InternshipDAO {

    @Override
    public void addApplication(InternshipApplication app) {

        String sql = "INSERT INTO internship_application (name, experience, resume, email) VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, app.getName());
            ps.setInt(2, app.getExperience());
            ps.setString(3, app.getResume());
            ps.setString(4, app.getEmail());

            ps.executeUpdate();
            System.out.println("Application Submitted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<InternshipApplication> getAllApplications() {

        List<InternshipApplication> list = new ArrayList<>();
        String sql = "SELECT * FROM internship_application";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                InternshipApplication app = new InternshipApplication();
                app.setId(rs.getInt("id"));
                app.setName(rs.getString("name"));
                app.setExperience(rs.getInt("experience"));
                app.setResume(rs.getString("resume"));
                app.setEmail(rs.getString("email"));

                list.add(app);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void updateApplication(InternshipApplication app) {

        String sql = "UPDATE internship_application SET name=?, experience=?, resume=?, email=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, app.getName());
            ps.setInt(2, app.getExperience());
            ps.setString(3, app.getResume());
            ps.setString(4, app.getEmail());
            ps.setInt(5, app.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Application Updated Successfully");
            } else {
                System.out.println("No Application Found with given ID");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteApplication(int id) {

        String sql = "DELETE FROM internship_application WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Application Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
