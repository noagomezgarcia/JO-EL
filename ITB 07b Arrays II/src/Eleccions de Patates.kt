import java.util.Scanner

/*Al congrés de la patata s’ha arribat a la ronda final de votacions entre “Lluís” i “patata”.
Lamentablement, entre totes les eminencies científiques ninguna sap quan un número es més gran que l’altre. SALVA LA DEMOCRÀCIA.

Entrada
La primera línia indica els casos de prova a considerar Cada cas compta amb 1 linea amb diversos números.
El primer nombre és el nombre d’opcions que es voten, k. Després hi haurà k nombres, que seràn els vots que ha aconseguit cada opció.
Es garantitza que mai hi haurà un empat entre guanyadors.

Sortida
Per cada cas de prova caldrà respondre: El nombre corresponent a l’opció guanyadora.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc : Scanner = Scanner(System.`in`)
    val casos : Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr el tamany de l'array
        val tamany : Int = sc.nextInt()
        //Array del tamany indicat abans
        val arr = Array(size = tamany) { sc.nextInt() }

        //Variable per guardar el guanyador, que nicialment no serà ningú
        var guanyador = 0

        // Cerquem quin té més vots
        for (i in 0 until tamany) {
            if (arr[i] > arr[guanyador]) {
                guanyador = i
            }
        }

        //Imprimeix el guanyador, que com és dins de l'array ( el index comença a 0) però nosaltres volem
        // el que volem és el número d'opció del guanyador en comptes del seu index, afegim 1 posició.
        println(guanyador + 1)

    }

    sc.close()

}