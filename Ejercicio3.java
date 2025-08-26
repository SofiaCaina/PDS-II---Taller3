import java.util.Scanner;

public class Ejercicio3 {
    //Variables:
    static String psw;
    //Inicialización Scanner Estático
    static Scanner sc = new Scanner (System.in);

    /*Método que revise si una contraseña es segura. Debe cumplir:
    - Al menos 8 caracteres
    - Una letra mayúscula
    - Una letra minúscula
    - Un número
    - Un carácter especial de este listado (!@#$%^&*) */
    public static void validar (){

        //Pedir al usuario la contraseña y guardar en el scanner estátco:
        System.out.println("Ingresa una contraseña que contenga: Al menos 8 caracteres\r\n" + //
                        "    - Una letra mayúscula\r\n" + //
                        "    - Una letra minúscula\r\n" + //
                        "    - Un número\r\n" + //
                        "    - Un carácter especial de este listado (!@#$%^&*) */");
                        psw = sc.nextLine();

              
        //Comparaciones de cada una de las condiciones propuestas
        boolean carac8 = psw.length() >= 8;
        boolean mayus = psw.matches(".*[A-Z].*");
        boolean minus = psw.matches(".*[a-z].*");
        boolean num = psw.matches(".*[0-9].*");
        boolean caracE = psw.matches(".*[!@#$%^&*].*");

        //If comprueba que todas las condiciones en la variable psw se cumplan al mismo tiempo:
        if (carac8 && mayus && minus && num && caracE) {

            //Le dice al usuario que la contraseña es segura si cumple con los parámetros:
            System.out.println("LA CONTRASEÑA ES SEGURA");
        } else {

            //De lo contrario le indica al usuario que la contraseña es insegura:
            System.out.println("LA CONTRASEÑA NO ES SEGURA (Intenta con una nueva contraseña)");
        }
    }

    //Main:
    public static void main(String[] args) {

        //Llamar método y correrlo:
        validar();
    }
}
