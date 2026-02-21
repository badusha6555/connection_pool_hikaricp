package dao;

import config.DatabaseConfig;
import model.FriendsModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
    public void createFriends(FriendsModel user) throws SQLException, ClassNotFoundException {
         String sql = "INSERT INTO friends(name,age) VALUES (?,?)";

         try(Connection connection= DatabaseConfig.getDataSource().getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)){
             preparedStatement.setString(1, user.getName());
             preparedStatement.setInt(2, user.getAge());
             preparedStatement.execute();
         }

    }

    public List<FriendsModel> findAll() throws SQLException {
        String sql = "SELECT id, name, age FROM friends";
        List<FriendsModel> friendsList = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                friendsList.add(new FriendsModel(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getInt("age")
                ));
            }
        }
        return friendsList;
    }

    public void editFriend(Long id,String name,Integer age) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE friends SET name=? ,age=? WHERE id=?";
        try(Connection conn = DatabaseConfig.getDataSource().getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setLong(3, id);
            ps.execute();
        }
    }

    public void deleteFriends(Long id) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM friends WHERE id=?";
        try(Connection conn = DatabaseConfig.getDataSource().getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setLong(1, id);
            ps.execute();

        }
    }

}
