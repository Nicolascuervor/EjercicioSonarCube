package ejerciciosonar;

import javax.swing.*;
import java.util.logging.Logger;
import java.util.logging.Level;


public class AlgoritmoCorregido {
    // Se declara una variable que guardara la respuesta del usuario

    int ladoCuadrado = Integer.parseInt(JOptionPane.showInputDialog(null, "Por favor ingrese en cm el lado del cuadrado"));


    //Después se crea la funcion que calculara el área del cuadrado con base en la variable obtenida en ladoCuadrado
    Logger logger = Logger.getLogger(getClass().getName());

    public void calcularAreaCuadrado(int ladoCuadrado) {
        if(ladoCuadrado >= 1){
            int area = ladoCuadrado * ladoCuadrado * ladoCuadrado * ladoCuadrado;

            logger.log(Level.FINE, "El area del cuadrado es: {0}cm²", area);
        }
        else{
            logger.info("No puedes escribir valores negativos ");
        }


    }

}
