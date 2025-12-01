import java.util.Scanner

/*Sempre tens un amic pesat que et diu "Te'n recordes de...". Jo no perquè soc una aplicació web, però Marc me n'ha parlat.
Clar que Marc potser tampoc té amics si li parla a una aplicació web.

Entrada
La primera línia indica els casos de prova a considerar Cada cas conté tres linies. La primera té un nombre K.
La segona conté K nombres del 0 al 100. La tercera conté un nombre P<K.

Sortida
Per cada cas de prova es vol retornar el nombre que ocupava la posició P en la llista de nombres. Considereu que la primera posició és 0.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc : Scanner = Scanner(System.`in`)
    val casos : Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr el tamany de l'array
        val tamany: Int = sc.nextInt()
        //Array del tamany indicat abans
        val arr = Array(size = tamany) { sc.nextInt() }
        //Valor per introduir P
        val posicio : Int = sc.nextInt()

        //Imprimeix per pantalla el resultat
            println(arr[posicio])

    }

    sc.close()

}