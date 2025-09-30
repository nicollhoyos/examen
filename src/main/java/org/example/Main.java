package org.example;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String purpura = "\u001b[35m";
        System.out.println(purpura + "examen Juan Jose 😊");

        String correoGuardado = "nicolhoyostrice@gmail.com";
        String contraseñaGuardada = "lorenagomez123";
        String cedula;
        String Plandeejercicio;
        String salir;
        Integer contador = 0;
        while (contador < 3) {
            Scanner leerTeclado = new Scanner(System.in);
            System.out.println("digita tu correo eletronico✔️");
            String correoDigitado = leerTeclado.nextLine();
            System.out.println("Digita tu contraseña 🔒");
            String contraseñaDigitada = leerTeclado.nextLine();



            if (correoGuardado.equals(correoDigitado) && contraseñaGuardada.equals(contraseñaDigitada)) {
                System.out.println("Bienvenido👍");
                System.out.println("Menu de opciones");
                Integer menudeopciones = leerTeclado.nextInt();
                while (menudeopciones != 10) {
                    System.out.println("Digita por favor lo que deseas");
                    menudeopciones = leerTeclado.nextInt();

                    if (menudeopciones == 1) {
                        System.out.println("Digita tu cedula");
                        leerTeclado.nextLine();
                        cedula = leerTeclado.nextLine();

                    } else if (menudeopciones == 2) {
                        System.out.println("Digita tu plan de ejercicio");
                        leerTeclado.nextLine();
                        Plandeejercicio= leerTeclado.nextLine();


                    } else if (menudeopciones == 3) {
                        System.out.println("salir");
                        leerTeclado.nextLine();
                        salir= leerTeclado.nextLine();
                        break;

                    }

                }

            } else {

                System.out.println("Lo sentimos no puedes entrar✖️");
                contador++;

            }
        }
    }
}

