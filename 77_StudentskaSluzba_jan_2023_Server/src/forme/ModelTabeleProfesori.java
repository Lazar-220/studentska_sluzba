/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Profesor;

/**
 *
 * @author milos
 */
public class ModelTabeleProfesori extends AbstractTableModel {

    List<Profesor>lista;
    private static String[]kolone={"Ime","Prezime","Zvanje","Broj predmeta"};

    public ModelTabeleProfesori(List<Profesor> lista) {
        this.lista = lista;
    }

    public List<Profesor> getLista() {
        return lista;
    }

    public void setLista(List<Profesor> lista) {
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
        Profesor p=lista.get(rowIndex);
        switch(columnIndex){
            case 0:
                return p.getIme();
            case 1:
                return p.getPrezime();
            case 2:
                return p.getZvanje();
            case 3:
                return p.getBrojPredmeta();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
}
