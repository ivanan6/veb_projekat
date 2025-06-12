package org.example.projekat.repositories.tag;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.Tag;
import org.example.projekat.repositories.MySqlAbstractRep;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TagRepositoryImpl extends MySqlAbstractRep implements TagRepository {
    @Override
    public Tag createTag(Tag tag) {

        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            String[] genCol = {"id"};
            preparedStatement = connection.prepareStatement("insert into tags (naziv) values (?)",genCol);
            preparedStatement.setString(1, tag.getNaziv());
            preparedStatement.executeUpdate();
            resultSet = preparedStatement.getGeneratedKeys();
            if(resultSet.next()) {
                tag.setId(resultSet.getInt(1));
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
        return tag;
    }

    @Override
    public Tag getTag(String naziv) {
        Tag tag =null;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM tags WHERE naziv = ?");
            stmt.setString(1, naziv);
            rs = stmt.executeQuery();
            if (rs.next()) {
                tag = new Tag(rs.getInt("tag_id"),rs.getString("naziv"));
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
        return tag;
    }

    @Override
    public List<String> getNazivTagovi(List<Integer> ids) {
        if (ids.isEmpty()) {
            return new ArrayList<>();
        }
        List<String> tagovi = new ArrayList<>();
        Connection con = null;
        PreparedStatement preparedStatement= null;
        ResultSet resultSet=null;
        try {

            con = this.getConnection();

            String z = ids.stream().map(id -> "?").collect(Collectors.joining(", "));
            preparedStatement = con.prepareStatement("SELECT naziv FROM tags WHERE tag_id in (" + z+")");
            for (int i = 0; i < ids.size(); i++) {
                preparedStatement.setInt(i + 1, ids.get(i));
            }

            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                tagovi.add(resultSet.getString("naziv"));
            }
        } catch (SQLException e) {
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
            this.closeConnection(con);
        }
        return tagovi;
    }


}
