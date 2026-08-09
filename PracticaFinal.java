/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicafinal;


public class PracticaFinal {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            PracticaFinalGUI PracticaFinal = new PracticaFinalGUI();
            LoguinGUI login = new LoguinGUI();
            
            
            PracticaFinal.setLocationRelativeTo(null);
            login.setLocationRelativeTo(null);
            login.setVisible(true);
        });
    }
}