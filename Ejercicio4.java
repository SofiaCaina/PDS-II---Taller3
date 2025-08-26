import java.util.Scanner;

public class Ejercicio4 {

    //Variables:
    static String cad;
    //Inicialización Scanner estático:
    static Scanner sc = new Scanner (System.in);

    /*Método que recibe una cadena y cuente cuántas vocales y cuántas consonantes tiene.
    Muestra ambos resultados: */
    public static void Contar (){

        System.out.println("Ingresa tu texto para contar cuántas vocales y consonantes contiene: ");
        cad = sc.nextLine();

        
        int vocales = 0;
        int consonantes = 0;

        //For que recorre todo el String:
        for (int i = 0; i < cad.length(); i++) {
            char c = cad.charAt(i);

            // Verificar si es una letra
            if (Character.isLetter(c)) {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vocales++;
                } else {
                    consonantes++;
                }
            }
        }

        //Mostar las cantidades:
        System.out.println("Número de vocales: " + vocales);
        System.out.println("Número de consonantes: " + consonantes);
    }

    //Main:
    public static void main(String[] args) {

        //Llamar método y correrlo:
        Contar();
    }
}

