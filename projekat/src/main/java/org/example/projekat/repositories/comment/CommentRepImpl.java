package org.example.projekat.repositories.comment;

import org.example.projekat.entities.Komentar;
import org.example.projekat.repositories.MySqlAbstractRep;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommentRepImpl extends MySqlAbstractRep implements CommentRep {
    @Override
    public List<Komentar> getComments(Integer id,int size,int pocetak) {
        List<Komentar> komentari = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("SELECT * from komentari where dogadjaj_id=? order by datum_kreiranja desc limit ? offset ?");
            stmt.setInt(1,id);
            stmt.setInt(2,size);
            stmt.setInt(3,pocetak);
            rs = stmt.executeQuery();

            while (rs.next()) {
                komentari.add(new Komentar(rs.getInt("id"),rs.getString("autor"),rs.getString("content"),rs.getInt("dogadjaj_id"), rs.getInt("like_count"), rs.getInt("dislike_count")));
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
        return komentari;
    }

    @Override
    public Komentar addKomentar(Integer id, Komentar comment) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = this.getConnection();
            String[] genCol = {"id"};
            stmt = conn.prepareStatement("INSERT INTO komentari (autor,content,dogadjaj_id) VALUES (?,?,?)",genCol);
            stmt.setString(1, comment.getName());
            stmt.setString(2, comment.getContent());
            stmt.setInt(3, id);

            stmt.executeUpdate();
            rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                comment.setId(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            this.closeStatement(stmt);
            this.closeResultSet(rs);
            this.closeConnection(conn);
        }
        return comment;
    }

    @Override
    public void dodajDislike(int id) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("UPDATE komentari SET dislike_count = dislike_count + 1  WHERE id = ?");
            preparedStatement.setInt(1, id);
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
    }

    @Override
    public void dodajLike(int id) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("UPDATE komentari SET like_count = like_count + 1  WHERE id = ?");
            preparedStatement.setInt(1, id);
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
        };
    }

    @Override
    public Komentar getComment(int id) {
        Komentar komentar =null;
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * from komentari WHERE id = ?");
            preparedStatement.setInt(1, id);
            rs = preparedStatement.executeQuery();
            if(rs.next()){
                komentar= new Komentar(rs.getInt("id"),rs.getString("autor"),rs.getString("content"),rs.getInt("dogadjaj_id"), rs.getInt("like_count"), rs.getInt("dislike_count"));

            }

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
        return komentar;
    }


    @Override
    public long countComments(Integer id) {
        long ukupno =0;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("select count(*) from komentari where dogadjaj_id=? ");
            stmt.setInt(1,id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                ukupno = rs.getLong(1);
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
        return ukupno;
    }



}
