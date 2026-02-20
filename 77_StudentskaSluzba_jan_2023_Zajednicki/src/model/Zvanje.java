/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author milos
 */
public enum Zvanje implements Serializable{
    DOCENT,VANREDNI_PROF,REDOVNI_PROF;
    int brojProf;

    public int getBrojProf() {
        return brojProf;
    }

    public void setBrojProf(int brojProf) {
        this.brojProf = brojProf;
    }
    
}
