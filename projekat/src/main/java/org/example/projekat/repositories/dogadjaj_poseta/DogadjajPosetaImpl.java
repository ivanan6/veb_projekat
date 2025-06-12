package org.example.projekat.repositories.dogadjaj_poseta;

import org.example.projekat.repositories.MySqlAbstractRep;

import java.sql.*;

public class DogadjajPosetaImpl extends MySqlAbstractRep implements DogadjajPoseta {
    @Override
    public void insertogadjajPoseta(int id) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("insert into dogadjaj_poseta (dogadjaj_id,vreme_posete) values (?, NOW())");
            preparedStatement.setInt(1, id);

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
}
