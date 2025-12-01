import java.util.Scanner

/*Una matriu identitat és una matriu tots els valors de la qual són zero excepte en la seva diagonal principal que són 1. La matriu cal que sigui quadrada, d'N posicions. N es demana a l'usuari.

Entrada
Cada cas sera un sol nombre consistent en el tamany de la matriu

Sortida
Per a cada cas, escriviu la seva matriu identitat corresponent*/

fun main() {

    //Valors per introduír el tamany de la matriu
    val sc : Scanner = Scanner(System.`in`)
    val tamany : Int = sc.nextInt()
    //Valor per crear la matriu buida
    val matriu = MutableList(tamany) { MutableList(tamany) { 0 } }

    //Bucle per posar 1 a la diagonal
    for (fila in 0 until tamany) {
        matriu[fila][fila] = 1  //Assignem 1 a la posició de la diagonal
    }

    //Bucle per imprimir la matriu final
    for (fila in 0 until tamany) {
        for (columna in 0 until tamany) {
            print("${matriu[fila][columna]} ")
        }
        println() //Salt de línia després de cada fila
    }

    sc.close()
}
