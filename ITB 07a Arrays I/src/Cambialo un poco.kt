import java.util.Scanner

/*A vegades et vols copiar d'algú i et diu la famosa frase "Te dejo copiar pero cambialo un poco para que el profesor no se de cuenta"

Entrada
La primera línia indica els casos de prova a considerar Cada cas conté tres linies. La primera té un nombre K, que diu el nombre de valors que hi ha. La segona,
K nombres separats per espai. La tercera tindrà dos nombres, P1 i P2.

Sortida
Torna la llista de nombres que t'han passat, exactament igual, en una sola línia, canviant tots els nombres P1 que apareguin per P2*/

fun main(){

    //Valors per introduïr el nombre de casos
    val sc : Scanner = Scanner(System.`in`)
    val casos : Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr el tamany de l'array
        val tamany: Int = sc.nextInt()
        //Array del tamany indicat abans
        val arr = Array(size = tamany) { sc.nextInt() }
        //Valor per introduir p1 i p2
        val p1 : Int = sc.nextInt()
        val p2 : Int = sc.nextInt()

        //Bucle que canvia les posicions on hi és p1 a p2
        for (i in 0 until tamany)
            if (arr[i] == p1) {
                arr[i] = p2
            }

        //Imprimeix per pantalla el resultat
        println(arr.joinToString(" "))
    }

    sc.close()

}