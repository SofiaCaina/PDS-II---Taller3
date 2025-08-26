public class Ejercicio1 {

    //Variables:
    public static int[] arr1 = {2, 4, 6, 8, 9};

    //Método comprobar:
    /*EL metodo debe comprobar si un arreglo de enteros está en orden ascendente.
    Si todos los números están ordenados de menor a mayor, devuelve true, si no,
    devuelve false. */

    public static boolean comprobar () {

        /*For que inicia el indice del arreglo, condiciona que i sea menor que el
        tamaño del arreglo y pasa a la siguiente posición para comprobar: */
        for (int i = 0; i < arr1.length - 1; i++) {

            //if que compara entre posiciones, que la primera sea mayor a la siguiente, si es así retorna true:
            if (arr1[i] < arr1[i + 1]) {
                return true;
            }
        }
        // si no, retorna false:
        return false;
    }

    //Método Main:
    public static void main(String[] args) {
        //Mostar:
        System.out.println(comprobar());
    }
}
