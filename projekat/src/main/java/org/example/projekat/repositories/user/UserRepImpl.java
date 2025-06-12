package org.example.projekat.repositories.user;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.User;
import org.example.projekat.repositories.MySqlAbstractRep;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class UserRepImpl extends MySqlAbstractRep implements UserRep{



    @Override
    public User getUser(String email) {
        User user =null;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM korisnici WHERE email = ?");
            stmt.setString(1, email);
            rs = stmt.executeQuery();
            if (rs.next()) {
                user = new User(rs.getInt("id"),rs.getString("email"),rs.getString("ime"),rs.getString("prezime"),rs.getString("tip"),rs.getBoolean("status"), rs.getString("sifra"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            this.closeStatement(stmt);
            this.closeConnection(conn);
        }
        return user;
    }

    @Override
    public User addUser(User user) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            String[] genCol = {"id"};
            preparedStatement = connection.prepareStatement("insert into korisnici (email,ime,prezime,tip,status,sifra) values (?, ?, ?, ?, ? ,?)",genCol);
            preparedStatement.setString(1, user.getEmail());
            preparedStatement.setString(2, user.getIme());
            preparedStatement.setString(3, user.getPrezime());
            preparedStatement.setString(4,user.getRole());
            preparedStatement.setBoolean(5,user.getStatus());
            preparedStatement.setString(6, user.getSifra());
            preparedStatement.executeUpdate();
            resultSet = preparedStatement.getGeneratedKeys();
            if(resultSet.next()) {
                user.setId(resultSet.getInt(1));
            }

        }catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
        return user;
    }

    @Override
    public List<User> getAllUsers(int size, int pocetak) {

        List<User> users = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM korisnici limit ? offset ?");
            stmt.setInt(1,size);
            stmt.setInt(2,pocetak);
            rs = stmt.executeQuery();

            while (rs.next()) {
                users.add(new User(rs.getInt("id"),rs.getString("email"),rs.getString("ime"),rs.getString("prezime"),rs.getString("tip"),rs.getBoolean("status")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            this.closeStatement(stmt);
            this.closeResultSet(rs);
            this.closeConnection(conn);
        }
        return users;
    }

    @Override
    public void updateUser(User user) {

        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("UPDATE korisnici SET email = ?, ime= ?, prezime = ?, tip = ? WHERE id = ?");
            preparedStatement.setString(1, user.getEmail());
            preparedStatement.setString(2, user.getIme());
            preparedStatement.setString(3, user.getPrezime());
            preparedStatement.setString(4,user.getRole());
            preparedStatement.setInt(5, user.getId());
            preparedStatement.executeUpdate();


        }catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            this.closeStatement(preparedStatement);

            this.closeConnection(connection);
        }

    }

    @Override
    public boolean promeniStatus(int id, boolean status) {
        User user =null;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM korisnici WHERE id = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            if (rs.next()) {
                user = new User(rs.getInt("id"),rs.getString("email"),rs.getString("ime"),rs.getString("prezime"),rs.getString("tip"),rs.getBoolean("status"), rs.getString("sifra"));
            }

           if(user!=null && !user.getRole().equals("admin")){
               Connection connection =null;
               PreparedStatement preparedStatement = null;
               ResultSet resultSet = null;
               try {
                   connection = this.getConnection();
                   preparedStatement = connection.prepareStatement("UPDATE korisnici SET status=?  WHERE id = ?");
                   preparedStatement.setBoolean(1, status);
                   preparedStatement.setInt(2, id);
                   preparedStatement.executeUpdate();

               }catch (SQLException e) {
                   throw new RuntimeException(e);
               }finally {
                   if (rs != null) {
                       try {
                           rs.close();
                       } catch (SQLException e) {
                           e.printStackTrace();
                       }
                   }
                   this.closeStatement(preparedStatement);

                   this.closeConnection(connection);
               }
               return true;
           }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            this.closeStatement(stmt);
            this.closeConnection(conn);
        }
        return false;
    }


    @Override
    public long counUsers() {

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        long count =0;
        try {
            conn = this.getConnection();
            stmt = conn.createStatement();

            rs = stmt.executeQuery("select count(*) from korisnici");
            if(rs.next())
                count = rs.getLong(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            this.closeStatement(stmt);
            this.closeResultSet(rs);
            this.closeConnection(conn);
        }
        return count;
    }




}
