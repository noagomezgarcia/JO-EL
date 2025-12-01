import java.util.Scanner

/*Agapito Di Sousa és un estudiant de 2n de batxillerat que acaba de començar matrius i ja l’hi han posat deures.
Ha de resoldre unes quantes sumes però li fa molt de pal. Fes un programa per ajudar-li a resoldre-les automàticament.

Entrada
Cada cas conté un nombre K, entre 2 i 8 que determina les línies que té cada cas.
Després vindran dos matrius, de k*k nombres.

Sortida
El programa haurà de donar la matriu resultat de la suma de la matriu A amb la matriu B.*/

fun main() {

    //Valor per introduïr la mida de la matriu quadrada
    val sc: Scanner = Scanner(System.`in`)
    val mida: Int = sc.nextInt()

    //Valor per crear la matriu A buida
    val matriuA = MutableList(mida) { MutableList(mida) { 0 } }

    //Bucle per llegir els valors de la matriu A
    for (fila in 0 until mida) {
        for (columna in 0 until mida) {
            matriuA[fila][columna] = sc.nextInt()
        }
    }

    //Valor per crear la matriu B buida
    val matriuB = MutableList(mida) { MutableList(mida) { 0 } }

    //Bucle per llegir els valors de la matriu B
    for (fila in 0 until mida) {
        for (columna in 0 until mida) {
            matriuB[fila][columna] = sc.nextInt()
        }
    }

    //Valor per crear la matriu resultant buida
    val matriuResultant = MutableList(mida) { MutableList(mida) { 0 } }

    //Bucle per sumar els valors de la matriu A i la matriu B
    for (fila in 0 until mida) {
        for (columna in 0 until mida) {
            matriuResultant[fila][columna] = matriuA[fila][columna] + matriuB[fila][columna]
        }
    }

    //Bucle per imprimir la matriu resultant per pantalla
    for (fila in 0 until mida) {
        for (columna in 0 until mida) {
            print("${matriuResultant[fila][columna]} ")
        }
        println()
    }

    sc.close()
}
