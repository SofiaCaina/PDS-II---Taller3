public class Ejercicio2 {

    //Variables:
    public static int[] arr1 = {2, 4, 6, 8, 9};
    public static int[] arr2 = {9, 8, 6, 4, 2};


    //Método comprobar:
    /*EL metodo debe comparar dos cadenas y verificar si la segunda es la inversa de la primera.
    Si lo es, devuelve true, si no, devuelve false: */

    public static boolean comparar() {

        //For que recorre el arreglo 1 posición pos posición:
        for (int i = 0; i < arr1.length; i++) {

            /* compara las posiciones de la priemra del arr1 y de la última del arr2 si es inversa
            retorna true:*/
            if (arr1[i] == arr2[arr2.length - 1 - i]) {
                return true;
            }
        }

        //De lo contrario retorna false:
        return false;
    }

    //Método Main:
    public static void main(String[] args) {
        //Mostar:
        System.out.println(comparar());
    }
}