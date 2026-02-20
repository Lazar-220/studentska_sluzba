/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import forme.ServerskaForma;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author milos
 */
public class OsveziTabelu2 extends Thread {
    ServerskaForma sf;
    boolean kraj=false;

    public OsveziTabelu2(ServerskaForma sf) {
        this.sf = sf;
    }

    
    @Override
    public void run() {
        while(!kraj){
            try {
                sf.popuniTabelu1();
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                Logger.getLogger(OsveziTabelu2.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    public void zaustavi(){
        kraj=true;
    }
}
