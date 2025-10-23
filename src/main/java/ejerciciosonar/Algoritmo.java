package ejerciciosonar;

import javax.swing.*;

public class Algoritmo {
    // Se declara una variable que guardara la respuesta del usuario

    int ladoCuadrado = Integer.parseInt(JOptionPane.showInputDialog(null, "Por favor ingrese en cm el lado del cuadrado"));

    //Después se crea la funcion que calculara el área del cuadrado con base en la variable obtenida en ladoCuadrado


    public void calcularAreaCuadrado(int lado){
        if(lado >= 1){
            int area = lado * lado * lado * lado;

            System.out.println("El area del cuadrado es: " + area + "cm");
        }
        else {
            System.out.println("No puedes escribir valores negativos ");
        }

    }

}
