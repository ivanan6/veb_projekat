package org.example.projekat.repositories.dogadjaj;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.Kategorija;
import org.example.projekat.repositories.MySqlAbstractRep;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DogadjajRepositoryImpl extends MySqlAbstractRep implements DogadjRepository {
    @Override
    public int brojDogadjajaZaKAtegoriju(String naziv) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            ps = conn.prepareStatement(
        "SELECT COUNT(*) FROM DOGADJAJI WHERE KATEGORIJA_ID = ?");
            ps.setString(1, naziv);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;

        }finally {
            this.closeResultSet(rs);
            this.closeStatement(ps);
            this.closeConnection(conn);
        }
        return -1;
    }

    @Override
    public List<Dogadjaj> getDogadjaji(int size, int pocetak) {
        List<Dogadjaj> dogadjaji = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            ps = conn.prepareStatement(
                    "SELECT id, title, author, vreme_kreiranja FROM dogadjaji order by datum_odrzavanja desc limit ? offset ?");
            ps.setInt(1, size);
            ps.setInt(2, pocetak);
            rs = ps.executeQuery();
            while(rs.next()) {
                Dogadjaj d = new Dogadjaj(rs.getInt("id"),rs.getString("title"),rs.getString("author"),rs.getTimestamp("vreme_kreiranja").toLocalDateTime());
                dogadjaji.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }finally {
            this.closeResultSet(rs);
            this.closeStatement(ps);
            this.closeConnection(conn);
        }
        return dogadjaji;
    }


    @Override
    public Dogadjaj createDogadjaj(Dogadjaj dogadjaj) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            String[] genCol = {"id"};
            preparedStatement = connection.prepareStatement("insert into dogadjaji (title,content,datum_odrzavanja,lokacija,author ,kategorija_id,max_kapacitet) values (?, ?, ?, ?, ?, ?, ?)", genCol);
            preparedStatement.setString(1, dogadjaj.getTitle());
            preparedStatement.setString(2, dogadjaj.getContent());
            preparedStatement.setTimestamp(3, Timestamp.valueOf(dogadjaj.getDatumOdrzavanja()));
            preparedStatement.setString(4, dogadjaj.getLokacija());
            preparedStatement.setString(5, dogadjaj.getAuthor());
            preparedStatement.setString(6, dogadjaj.getKategorija());
            if (dogadjaj.getMaxKapacitet() != null) {
                preparedStatement.setInt(7, dogadjaj.getMaxKapacitet());
            } else {
                preparedStatement.setNull(7, Types.INTEGER);
            }
            preparedStatement.executeUpdate();
            resultSet = preparedStatement.getGeneratedKeys();
            if(resultSet.next()) {
                dogadjaj.setId(resultSet.getInt(1));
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
        return dogadjaj;
    }

    @Override
    public Dogadjaj findDogadjaj(int id) {
        Dogadjaj dogadjaj =null;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM dogadjaji WHERE id = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            if (rs.next()) {
                if(rs.getString("max_kapacitet")!=null)
                    dogadjaj = new Dogadjaj(rs.getInt("id"),rs.getString("title"), rs.getString("content"),rs.getTimestamp("datum_odrzavanja").toLocalDateTime(),rs.getString("lokacija"),rs.getString("kategorija_id"),rs.getInt("max_kapacitet"),rs.getString("author"),rs.getInt("like_count"), rs.getInt("dislike_count"),rs.getInt("broj_posetioca"));
                else
                    dogadjaj = new Dogadjaj(rs.getInt("id"),rs.getString("title"), rs.getString("content"),rs.getTimestamp("datum_odrzavanja").toLocalDateTime(),rs.getString("lokacija"),rs.getString("kategorija_id"),rs.getString("author"),rs.getInt("like_count"), rs.getInt("dislike_count"),rs.getInt("broj_posetioca"));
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
        return dogadjaj;
    }

    @Override
    public Dogadjaj updateDogadjaj(Dogadjaj dogadjaj) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("UPDATE dogadjaji SET title= ?, content=?, datum_odrzavanja=?,lokacija=?,kategorija_id =?,max_kapacitet=? WHERE id = ?");
            preparedStatement.setString(1, dogadjaj.getTitle());
            preparedStatement.setString(2, dogadjaj.getContent());
            preparedStatement.setTimestamp(3, Timestamp.valueOf(dogadjaj.getDatumOdrzavanja()));
            preparedStatement.setString(4, dogadjaj.getLokacija());
            preparedStatement.setString(5, dogadjaj.getKategorija());
            if (dogadjaj.getMaxKapacitet() != null) {
                preparedStatement.setInt(6, dogadjaj.getMaxKapacitet());
            } else {
                preparedStatement.setNull(6, Types.INTEGER);
            }
            preparedStatement.setInt(7, dogadjaj.getId());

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
        return dogadjaj;
    }

    @Override
    public void deleteDogadjaj(int id) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = this.getConnection();

            preparedStatement = connection.prepareStatement("DELETE FROM dogadjaji where id = ?");
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();

            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }

    }

    @Override
    public List<Dogadjaj> findDogadjaji(String query, int size, int pocetak) {
        List<Dogadjaj> dogadjaji = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            ps = conn.prepareStatement(
                    "SELECT * FROM dogadjaji WHERE title like ? or content like ? order by datum_odrzavanja desc limit ? offset ?");
            ps.setString(1, "%"+query +"%");
            ps.setString(2, "%"+query +"%");
            ps.setInt(3, size);
            ps.setInt(4, pocetak);
            rs = ps.executeQuery();
            while(rs.next()) {
                Dogadjaj d = new Dogadjaj(rs.getInt("id"),rs.getString("title"),rs.getString("author"),rs.getTimestamp("vreme_kreiranja").toLocalDateTime());
                dogadjaji.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            this.closeStatement(ps);
            this.closeConnection(conn);
        }
        return dogadjaji;
    }


    @Override
    public List<Dogadjaj> getDogadjajiNajnoviji() {
        List<Dogadjaj> dogadjaji = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            ps = conn.prepareStatement(
                    "SELECT id, title, content, vreme_kreiranja, kategorija_id FROM dogadjaji order by vreme_kreiranja desc limit 10");
            rs = ps.executeQuery();
            while(rs.next()) {
                Dogadjaj d = new Dogadjaj(rs.getInt("id"),rs.getString("title"),rs.getTimestamp("vreme_kreiranja").toLocalDateTime(),rs.getString("kategorija_id"));
                dogadjaji.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }finally {
            this.closeResultSet(rs);
            this.closeStatement(ps);
            this.closeConnection(conn);
        }
        return dogadjaji;
    }


    @Override
    public List<Dogadjaj> getDogadjajiNajposeceniji() {
        List<Dogadjaj> dogadjaji = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            ps = conn.prepareStatement(
                    "SELECT d.id, d.title, d.content, COUNT(p.id) AS broj_poseta_30_dana\n" +
                            "FROM dogadjaji d\n" +
                            "JOIN dogadjaj_poseta p ON d.id = p.dogadjaj_id\n" +
                            "WHERE p.vreme_posete >= CURRENT_DATE - INTERVAL 30 DAY \n" +
                            "GROUP BY d.id, d.title, d.content\n" +
                            "ORDER BY broj_poseta_30_dana DESC\n" +
                            "LIMIT 10;\n");
            rs = ps.executeQuery();
            while(rs.next()) {
                Dogadjaj d = new Dogadjaj(rs.getInt("id"),rs.getString("title"),rs.getString("content"));
                dogadjaji.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            this.closeStatement(ps);
            this.closeConnection(conn);
        }
        return dogadjaji;
    }
    @Override
    public void povecajBrojPoseta(int id){
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("UPDATE dogadjaji SET broj_posetioca=broj_posetioca+1  WHERE id = ?");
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


    @Override
    public void dodajDislike(int id) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("UPDATE dogadjaji SET dislike_count = dislike_count + 1  WHERE id = ?");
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

    @Override
    public void dodajLike(int id) {
        Connection connection =null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.getConnection();
            preparedStatement = connection.prepareStatement("UPDATE dogadjaji SET like_count = like_count + 1  WHERE id = ?");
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

    @Override
    public List<Dogadjaj> getMaxReakcija() {
        List<Dogadjaj> dogadjaji = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            ps = conn.prepareStatement(
                    "SELECT *,(like_count + dislike_count) as rez FROM dogadjaji order by rez desc limit 3");
            rs = ps.executeQuery();
            while(rs.next()) {
                Dogadjaj d = new Dogadjaj();
                d.setId(rs.getInt("id"));
                d.setTitle(rs.getString("title"));
                dogadjaji.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }finally {
            this.closeResultSet(rs);
            this.closeStatement(ps);
            this.closeConnection(conn);
        }
        return dogadjaji;
    }

    @Override
    public List<Dogadjaj> getDogadjajiZaTag(List<Integer> ids) {
        if (ids.isEmpty()) {
            return new ArrayList<>();
        }
        List<Dogadjaj> dogadjaji = new ArrayList<>();
        Connection con = null;
        PreparedStatement preparedStatement= null;
        ResultSet resultSet=null;
        try {

            con = this.getConnection();

            String z = ids.stream().map(id -> "?").collect(Collectors.joining(", "));
            preparedStatement = con.prepareStatement("SELECT * FROM dogadjaji WHERE id in (" + z+")");
            for (int i = 0; i < ids.size(); i++) {
                preparedStatement.setInt(i + 1, ids.get(i));
            }

            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Dogadjaj d = new Dogadjaj(resultSet.getInt("id"),resultSet.getString("title"),resultSet.getString("content"));
                dogadjaji.add(d);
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

    @Override
    public List<Dogadjaj> getSrodniDogadjaji(int dogadjajId) {
        List<Dogadjaj> slicni = new ArrayList<>();
        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            connection = this.getConnection();
            ps = connection.prepareStatement(
                    "select distinct * from dogadjaji d " +
                            "join dogadjaj_tag dt on d.id = dt.dogadjaj_id " +
                            "where dt.tag_id in (" +
                            "select tag_id from dogadjaj_tag where dogadjaj_id =?) " +
                            "and d.id <> ? " +
                            "limit 3"
            );

            ps.setInt(1, dogadjajId);
            ps.setInt(2, dogadjajId);

            rs = ps.executeQuery();

            while (rs.next()) {
                Dogadjaj d = new Dogadjaj(rs.getInt("id"),rs.getString("title"),rs.getString("content"));

                slicni.add(d);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            closeStatement(ps);
            closeConnection(connection);
        }

        return slicni;
    }

    @Override
    public long countDogadjaj() {

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        long count =0;
        try {
            conn = this.getConnection();
            stmt = conn.createStatement();

            rs = stmt.executeQuery("select count(*) from dogadjaji");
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
    public long countDogadjajSearch(String kveri) {

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        long count =0;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("select count(*) from dogadjaji where title like ? or content like ?");
            stmt.setString(1,"%" + kveri + "%");
            stmt.setString(2,"%" + kveri + "%");
            rs = stmt.executeQuery();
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
