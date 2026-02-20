/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import java.util.ArrayList;
import java.util.List;
import model.Profesor;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Zvanje;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import model.Angazovanje;
import model.Predmet;

/**
 *
 * @author milos
 */
public class DBBroker {

    public List<Profesor> vratiProfesore() {
        List<Profesor>lista=new ArrayList<>();
       
        try {
            String upit="SELECT * FROM profesor";
            Statement st=Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs=st.executeQuery(upit);
            while(rs.next()){
                int id=rs.getInt(1);
                String ime=rs.getString(2);
                String prezime=rs.getString(3);
                String zvanje=rs.getString(4);
                String email=rs.getString(5);
                Profesor p=new Profesor(id, ime, prezime, Zvanje.valueOf(zvanje), email);
                lista.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public int dodajProfesora(Profesor profesor) {
        int id=profesor.getId();
        try {
            String upit="INSERT INTO profesor(ime,prezime,zvanje,email) VALUES (?,?,?,?)";
            PreparedStatement ps=Konekcija.getInstance().getConnection().prepareStatement(upit,PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, profesor.getIme());
            ps.setString(2, profesor.getPrezime());
            ps.setString(4, profesor.getEmail());
            ps.setString(3, profesor.getZvanje()+"");
            ps.executeUpdate();
            
            ResultSet rs=ps.getGeneratedKeys();
            if(rs.next()){
                id=rs.getInt(1);
            }
            
            Konekcija.getInstance().getConnection().commit();
            
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return id;
    }

    public int dodajPredmet(Predmet predmet) {
        int sifra=predmet.getSifra();
        try {
            
            String upit="INSERT INTO predmet (naziv,kod,esp) VALUES (?,?,?)";
            PreparedStatement ps=Konekcija.getInstance().getConnection().prepareStatement(upit, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, predmet.getNaziv());
            ps.setString(2, predmet.getKod());
            ps.setString(3, String.valueOf(predmet.getEspb()));
            ps.executeUpdate();
            
            ResultSet rs=ps.getGeneratedKeys();
            if(rs.next()){
                sifra=rs.getInt(1);
                
            }
            Konekcija.getInstance().getConnection().commit();
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return sifra;
    }

    public List<Predmet> vratiPredmete() {
        List<Predmet>lista=new ArrayList<>();
        try {
            String upit="select * from Predmet";
            Statement st=Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs=st.executeQuery(upit);
            while(rs.next()){
                int sifra=rs.getInt(1);
                String naziv=rs.getString(2);
                String kod=rs.getString(3);
                int espb=rs.getInt(4);
                Predmet p=new Predmet(sifra, naziv, kod, espb);
                lista.add(p);
                
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public List<Angazovanje> vratiAngazovanja(Profesor profesor) {
        List<Angazovanje>lista=new ArrayList<>();
        try {
            String upit="SELECT * FROM angazovanje JOIN Profesor p ON profesorId=p.id JOIN Predmet pr ON predmetId=pr.id WHERE profesorId=?";
            PreparedStatement ps=Konekcija.getInstance().getConnection().prepareStatement(upit);
            ps.setInt(1, profesor.getId());
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                int id=rs.getInt(1);
                java.sql.Date datumSql=rs.getDate(2);
                java.util.Date datum=new java.util.Date(datumSql.getTime());
                Profesor prof=new Profesor(rs.getInt(3), rs.getString("p.ime"), rs.getString("p.prezime"), Zvanje.valueOf(rs.getString("p.zvanje")), "p.email");
                Predmet pred=new Predmet(rs.getInt(4), rs.getString("pr.naziv"), rs.getString("pr.kod"), rs.getInt("pr.esp"));
                String email=rs.getString(5);
                Angazovanje a=new Angazovanje(id, datum, prof, pred, email);
                lista.add(a);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public boolean sacuvajPromene(List<Angazovanje> lista) {
        try {
            String upit1="delete from angazovanje";
            Statement st=Konekcija.getInstance().getConnection().createStatement();
            st.executeUpdate(upit1);
            
            String upit2="INSERT INTO angazovanje (datum,profesorId,predmetId,email) VALUES (?,?,?,?)";
            PreparedStatement ps=Konekcija.getInstance().getConnection().prepareStatement(upit2);
            for(Angazovanje a:lista){
                SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
                java.sql.Date sqlDate=java.sql.Date.valueOf(sdf.format(a.getDatum()));
                ps.setDate(1, sqlDate);
                ps.setInt(2, a.getProfesor().getId());
                ps.setInt(3, a.getPredmet().getSifra());
                ps.setString(4, a.getEmail());
                ps.addBatch();
            }
            ps.executeBatch();
            Konekcija.getInstance().getConnection().commit();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
}
