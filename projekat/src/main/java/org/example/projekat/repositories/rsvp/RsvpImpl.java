package org.example.projekat.repositories.rsvp;

import org.example.projekat.repositories.MySqlAbstractRep;

import java.sql.*;

public class RsvpImpl extends MySqlAbstractRep implements RsvpRep {
    @Override
    public void prijava(int id, String email) {
        Connection conn=null;
        PreparedStatement ps = null;
        ResultSet rs =null;
        try {
            conn = this.getConnection();
            ps= conn.prepareStatement("insert into rsvp (korisnik_email,dogadjaj_id) values (?, ?)");
            ps.setString(1,email);
            ps.setInt(2,id);
            ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }

    }


    @Override
    public long countPrijave(int id) {

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        long count =0;
        try {
            conn = this.getConnection();
            stmt = conn.prepareStatement("select count(*) from rsvp where dogadjaj_id =?");
            stmt.setInt(1,id);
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
