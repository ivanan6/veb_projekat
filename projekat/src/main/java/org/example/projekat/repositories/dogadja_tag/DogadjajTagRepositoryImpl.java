package org.example.projekat.repositories.dogadja_tag;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.DogadjajTag;
import org.example.projekat.repositories.MySqlAbstractRep;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DogadjajTagRepositoryImpl extends MySqlAbstractRep implements DogadjajTagRepository {
    @Override
    public void createTagDogadjaj(int dogadjaj_id, int tag_id) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("insert into dogadjaj_tag (dogadjaj_id, tag_id) values (?, ?)");
            preparedStatement.setInt(1, dogadjaj_id);
            preparedStatement.setInt(2, tag_id);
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
    public List<Integer> findTagsForDogadjaj(int id) {
        List<Integer> tagovi = new ArrayList<>();
        Connection con = null;
        PreparedStatement preparedStatement= null;
        ResultSet resultSet=null;
        try {

            con = this.getConnection();
            preparedStatement = con.prepareStatement("SELECT tag_id FROM dogadjaj_tag WHERE dogadjaj_id = ?");
            preparedStatement.setInt(1,id);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                tagovi.add(resultSet.getInt("tag_id"));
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

    @Override
    public void obrisiTagoveDogadjaja(int dogadjajId) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = this.getConnection();
            ps = con.prepareStatement("DELETE FROM dogadjaj_tag WHERE dogadjaj_id = ?");
            ps.setInt(1, dogadjajId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            this.closeStatement(ps);
            this.closeConnection(con);
        }
    }

    @Override
    public List<Integer> getDogadjajiFromTag(int id) {
        List<Integer> dogadjaji = new ArrayList<>();
        Connection con = null;
        PreparedStatement preparedStatement= null;
        ResultSet resultSet=null;
        try {

            con = this.getConnection();
            preparedStatement = con.prepareStatement("SELECT dogadjaj_id FROM dogadjaj_tag WHERE tag_id = ?");
            preparedStatement.setInt(1,id);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                dogadjaji.add(resultSet.getInt("dogadjaj_id"));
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
        return dogadjaji;
    }

}
