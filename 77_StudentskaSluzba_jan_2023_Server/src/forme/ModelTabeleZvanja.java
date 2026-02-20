/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Profesor;
import model.Zvanje;

/**
 *
 * @author milos
 */
public class ModelTabeleZvanja extends AbstractTableModel {

    List<Zvanje>lista;
    List<Integer>brojaci;
    private static String[]kolone={"Zvanje","Broj profesora"};

    public ModelTabeleZvanja(List<Zvanje> lista, List<Integer> brojaci) {
        this.lista = lista;
        this.brojaci = brojaci;
    }
    
    
    

    
    

    public List<Zvanje> getLista() {
        return lista;
    }

    public void setLista(List<Zvanje> lista) {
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
        Zvanje z=lista.get(rowIndex);
        int i=brojaci.get(rowIndex);
        switch(columnIndex){
            case 0:
                return z;
            case 1:
                return i;
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
}
