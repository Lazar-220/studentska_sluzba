/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Angazovanje;
import model.Korisnik;
import model.Predmet;
import model.Profesor;
import model.Zvanje;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author milos
 */
public class ObradaKlijentskihZahteva extends Thread{
    private Socket s;

    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
    }

    @Override
    public void run() {
        while(true){
            KlijentskiZahtev kz=primiZahtev();
            ServerskiOdgovor so=new ServerskiOdgovor();
            switch(kz.getOperacija()){
                case operacije.Operacije.LOGIN:
                    Korisnik k=controller.Controller.getInstance().login((Korisnik)kz.getParam());
                    so.setOdgovor((Korisnik)k);
                    
                    break;
                case operacije.Operacije.dodajProfesora:
                    int id=controller.Controller.getInstance().dodajProfesora((Profesor)kz.getParam());
                    so.setOdgovor((int)id);
                    break;
                case operacije.Operacije.dodajPredmet:
                    int idPredmeta=controller.Controller.getInstance().dodajPredmet((Predmet)kz.getParam());
                    so.setOdgovor((int)idPredmeta);
                    break;
                case operacije.Operacije.vratiListuProfesora:
                    List<Profesor>profesori=controller.Controller.getInstance().vratiProfesore();
                    so.setOdgovor(( List<Profesor>)profesori);
                    break;
                case operacije.Operacije.vratiListuPredmeta:
                    List<Predmet>predmeti=controller.Controller.getInstance().vratiPredmete();
                    so.setOdgovor((List<Predmet>)predmeti);
                    break;
                case operacije.Operacije.vratiAngazovanja:
                    List<Angazovanje>lista=controller.Controller.getInstance().vratiAngazovanja((Profesor)kz.getParam());
                    so.setOdgovor((List<Angazovanje>)lista);
                    break;
                case operacije.Operacije.sacuvajPromene:
                    boolean uspeh=controller.Controller.getInstance().sacuvajPromene((List<Angazovanje>)kz.getParam());
                    so.setOdgovor(uspeh);
                    break;
                default:
                    System.out.println("greska, ne postoji operacija");
                    
            }
            posaljiOdgovor(so);
        }
    }

    public KlijentskiZahtev primiZahtev() {
        try {
            ObjectInputStream ois=new ObjectInputStream(s.getInputStream());
            return (KlijentskiZahtev) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public void posaljiOdgovor(ServerskiOdgovor so) {
        try {
            ObjectOutputStream oos=new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(so);
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
