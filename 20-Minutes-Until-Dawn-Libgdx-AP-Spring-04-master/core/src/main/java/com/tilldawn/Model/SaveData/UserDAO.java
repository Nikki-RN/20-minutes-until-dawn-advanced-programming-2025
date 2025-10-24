package com.tilldawn.Model.SaveData;

import java.sql.*;

public class UserDAO {

    public boolean registerUser(User user) {
        String sql = "INSERT INTO users(username, password, avatar, weapon, time, answerToSecurityQuestion, score, killCount, mostSurvivalTime, hasUploadedAvatar, uploadedAvatarPath) " +
            "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getAvatar());
            pstmt.setString(4, user.getWeapon());
            pstmt.setString(5, user.getTime());
            pstmt.setString(6, user.getAnswerToSecurityQuestion());
            pstmt.setInt(7, user.getScore());
            pstmt.setInt(8, user.getKillCount());
            pstmt.setFloat(9, user.getMostSurvivalTime());
            pstmt.setInt(10, user.isHasUploadedAvatar() ? 1 : 0);
            pstmt.setString(11, user.getUploadedAvatarPath());

            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Registration failed: " + e.getMessage());
            return false;
        }
    }


    public User getUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                User user = new User(
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("avatar"),
                    rs.getString("weapon"),
                    rs.getString("time"),
                    rs.getString("answerToSecurityQuestion")
                );
                user.setScore(rs.getInt("score"));
                user.setKillCount(rs.getInt("killCount"));
                user.setMostSurvivalTime(rs.getFloat("mostSurvivalTime"));
                user.setHasUploadedAvatar(rs.getInt("hasUploadedAvatar") == 1);
                user.setUploadedAvatarPath(rs.getString("uploadedAvatarPath"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    public void updateUser(User user) {
        String sql = "UPDATE users SET " +
            "password = ?, avatar = ?, weapon = ?, time = ?, answerToSecurityQuestion = ?, " +
            "score = ?, killCount = ?, mostSurvivalTime = ?, hasUploadedAvatar = ?, uploadedAvatarPath = ? " +
            "WHERE username = ?";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getPassword());
            pstmt.setString(2, user.getAvatar());
            pstmt.setString(3, user.getWeapon());
            pstmt.setString(4, user.getTime());
            pstmt.setString(5, user.getAnswerToSecurityQuestion());
            pstmt.setInt(6, user.getScore());
            pstmt.setInt(7, user.getKillCount());
            pstmt.setFloat(8, user.getMostSurvivalTime());
            pstmt.setInt(9, user.isHasUploadedAvatar() ? 1 : 0);
            pstmt.setString(10, user.getUploadedAvatarPath());
            pstmt.setString(11, user.getUsername());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public boolean deleteUser(String username) {
        String sql = "DELETE FROM users WHERE username = ?";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
