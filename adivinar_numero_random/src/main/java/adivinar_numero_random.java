
import java.util.Random;
import javax.swing.JOptionPane;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author brian
 */
public class adivinar_numero_random {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Random rand = new Random();
        int aleatorio = rand.nextInt(5) + 1;
        int num = Integer.parseInt(JOptionPane.showInputDialog("¿Qué número estoy pensando? (entre 1 y 5). Digita 0 para salir"));

        while (num != aleatorio && num != 0) {
            // En cada fallo se genera un número nuevo
            aleatorio = rand.nextInt(5) + 1;
            num = Integer.parseInt(JOptionPane.showInputDialog("Te equivocaste. ¿Qué número estoy pensando ahora? (entre 1 y 5). Digita 0 para salir"));
        }

        if (num != 0) {
            JOptionPane.showMessageDialog(null, "¡Bien jugado!");
        } else {
            JOptionPane.showMessageDialog(null, "El número era " + aleatorio);
        }
    }
}
