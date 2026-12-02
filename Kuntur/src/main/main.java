package main;

import Interfaces_Inicio.Ventana_Inicio;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf() {}); // Aplica el tema FlatLaf
        } catch (UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }

        Ventana_Inicio ventana = new Ventana_Inicio();
        ventana.setVisible(true);
    }

}
