package org.example.projekat.repositories.kategorija;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.Kategorija;
import org.example.projekat.entities.User;
import org.example.projekat.repositories.MySqlAbstractRep;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KategorijaRepositoryImpl extends MySqlAbstractRep implements KategorijaRepository {
    @Override
    public List<Kategorija> gelAllKategorije(int size, int pocetak) {
        List<Kategorija> kategorije = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM kategirije limit ? offset ?");
            stmt.setInt(1,size);
            stmt.setInt(2,pocetak);
            rs = stmt.executeQuery();


            while (rs.next()) {
                kategorije.add(new Kategorija(rs.getString("naziv"),rs.getString("opis")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            this.closeStatement(stmt);
            this.closeResultSet(rs);
            this.closeConnection(conn);
        }
        return kategorije;
    }

    @Override
    public Kategorija getKategorija(String naziv) {
        Kategorija kategorija =null;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM kategirije WHERE naziv = ?");
            stmt.setString(1, naziv);
            rs = stmt.executeQuery();
            if (rs.next()) {
                kategorija = new Kategorija(rs.getString("naziv"),rs.getString("opis"));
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
        return kategorija;
    }

    @Override
    public Kategorija addKategorija(Kategorija kategorija) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("insert into kategirije (naziv,opis) values (?, ?)");
            preparedStatement.setString(1, kategorija.getNazivKategorije());
            preparedStatement.setString(2, kategorija.getOpis());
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
        return kategorija;
    }

    @Override
    public void updateKategorija(Kategorija kategorija, String naziv) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("UPDATE kategirije SET naziv = ?, opis= ? WHERE naziv = ?");
            preparedStatement.setString(1, kategorija.getNazivKategorije());
            preparedStatement.setString(2, kategorija.getOpis());
            preparedStatement.setString(3, naziv);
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
    public boolean deleteKategorija(String naziv) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = this.getConnection();

            preparedStatement = connection.prepareStatement("DELETE FROM kategirije where naziv = ?");
            preparedStatement.setString(1, naziv);
            preparedStatement.executeUpdate();

            preparedStatement.close();
            connection.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }

    }

    @Override
    public List<Dogadjaj> getDogadjajiZaKategoriju(String naziv, int size, int pocetak) {
        List<Dogadjaj> dogadjaji = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("select * from dogadjaji where kategorija_id = ? limit ? offset ?");
            preparedStatement.setString(1,naziv);
            preparedStatement.setInt(2,size);
            preparedStatement.setInt(3,pocetak);
            rs = preparedStatement.executeQuery();
            while (rs.next()){
                Dogadjaj d = new Dogadjaj();
                d.setId(rs.getInt("id"));
                d.setTitle(rs.getString("title"));
                d.setContent(rs.getString("content"));
                d.setVremeKreiranja(rs.getTimestamp("vreme_kreiranja").toLocalDateTime());
                dogadjaji.add(d);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            this.closeResultSet(rs);
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
        return dogadjaji;
    }

    @Override
    public long countKategorije() {

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        long count =0;
        try {
            conn = this.getConnection();
            stmt = conn.createStatement();

            rs = stmt.executeQuery("select count(*) from kategirije");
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

    @Override
    public long countDogadjajZaKategoriju(String naziv) {
        long ukupno = 0;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("select count(*) from dogadjaji where kategorija_id = ?");
            preparedStatement.setString(1,naziv);
            rs = preparedStatement.executeQuery();
            if (rs.next()){
                ukupno = rs.getLong(1);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            this.closeResultSet(rs);
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
        return ukupno;
    }

}
