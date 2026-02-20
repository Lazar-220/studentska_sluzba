/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Angazovanje;

/**
 *
 * @author milos
 */
public class ModelTabeleAngazovanje extends AbstractTableModel {

    private List<Angazovanje>lista;
    private static String[]kolone={"datum","predmet","email"};

    public ModelTabeleAngazovanje(List<Angazovanje> lista) {
        this.lista = lista;
    }

    public List<Angazovanje> getLista() {
        return lista;
    }

    public void setLista(List<Angazovanje> lista) {
        this.lista = lista;
    }
    
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Angazovanje a=lista.get(rowIndex);
        SimpleDateFormat sdf=new SimpleDateFormat("dd.MM.yyyy.");
        switch(columnIndex){
            case 0:
                return sdf.format(a.getDatum());
            case 1:
                return a.getPredmet();
            case 2:
                return a.getEmail();
            default: 
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    void dodajAngazovanje(Angazovanje a) {
        lista.add(a);
        fireTableDataChanged();
    }

    void obrisiAngazovanje(int selektovaniRed) {
        lista.remove(selektovaniRed);
        fireTableDataChanged();
    }

    void osveziTabelu() {
        fireTableDataChanged();
    }

    void azurirajAngazovanje(Angazovanje izabrano) {
        for(Angazovanje a: lista){
            if(a.getPredmet().equals(izabrano.getPredmet())&&a.getProfesor().equals(izabrano.getProfesor())){
                a.setDatum(izabrano.getDatum());
                fireTableDataChanged();
                return;
            }
        }
    }
    
}
