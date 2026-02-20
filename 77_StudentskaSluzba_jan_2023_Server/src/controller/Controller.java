/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import baza.DBBroker;
import baza.Konekcija;
import java.util.ArrayList;
import java.util.List;
import model.Angazovanje;
import model.Korisnik;
import model.Predmet;
import model.Profesor;
import model.Zvanje;

/**
 *
 * @author milos
 */
public class Controller {
    private List<Korisnik>korisnici=new ArrayList<>();
    private DBBroker dbb;
    private static Controller instance;

    public static Controller getInstance() {
        if(instance==null){
            instance=new Controller();
        }
        return instance;
    }

    private Controller() {
        dbb=new DBBroker();
        Korisnik k1=new Korisnik(1, "Pera1", "Peric1", "p1", "1");
        Korisnik k2=new Korisnik(1, "Pera2", "Peric2", "p2", "2");
        Korisnik k3=new Korisnik(1, "Pera3", "Peric3", "p3", "3");
        Korisnik k4=new Korisnik(1, "Pera4", "Peric4", "p4", "4");
        Korisnik k5=new Korisnik(1, "Pera5", "Peric5", "p5", "5");
        korisnici.add(k1);
        korisnici.add(k2);
        korisnici.add(k3);
        korisnici.add(k4);
        korisnici.add(k5);
    }

    public Korisnik login(Korisnik korisnik) {
        for(Korisnik k: korisnici){
            if(k.getEmail().equals(korisnik.getEmail())&&k.getLozinka().equals(korisnik.getLozinka())){
                korisnik.setIme(k.getIme());
                korisnik.setId(k.getId());
                korisnik.setPrezime(k.getPrezime());
            }
        }
        return korisnik;
    }

    public List<Profesor> vratiProfesore() {
        return dbb.vratiProfesore();
    }

    public int dodajProfesora(Profesor profesor) {
        return dbb.dodajProfesora(profesor);
    }

    public int dodajPredmet(Predmet predmet) {
        return dbb.dodajPredmet(predmet);
    }

    public List<Predmet> vratiPredmete() {
        return dbb.vratiPredmete();
    }

    public List<Angazovanje> vratiAngazovanja(Profesor profesor) {
        return dbb.vratiAngazovanja(profesor);
    }

    public boolean sacuvajPromene(List<Angazovanje> lista) {
        return dbb.sacuvajPromene(lista);
    }

    
    }
    

    

    

    

    
    

