import java.util.Scanner

/*Travolta està buscant a la seva dreta i la seva esquerra. Què està buscant? No ho sabem, però és a l'esquerra i a la dreta

Entrada
El cas de prova comença amb tres nombres, f i c, que tenen les files i les columnes de la matriu, i t, el nombre el qual esta buscant Travolta. Després, f∗c
 nombres.

Sortida
Si hi ha algun nombre que tingui el nombre t
 tant a la seva dreta com a la seva esquerra, es tornarà aquest nombre. En cas contrari es tornarà "NO".*/

fun main() {

    //Valors per introduïr el tamany de la matriu
    val sc: Scanner = Scanner(System.`in`)
    val files: Int = sc.nextInt()
    val columnes: Int = sc.nextInt()

    //Valor per crear la matriu buida
    val matriu = MutableList(files) { MutableList(columnes) { "" } }

    //Valor per introduír el nombre que está buscant
    val numBuscat: Int = sc.nextInt()

    //Bucle per llegir els valors de la matriu
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {
            matriu[fila][columna] = sc.next()
        }
    }

    //Variable per guardar el resultat que per defecte serà NO
    var resultat = "NO"

    //Bucle per buscar si un nombre té el numBuscat a la dreta i esquerra
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {

            //Condicional que comprova que no ens sortim dels límits de la matriu
            if (columna - 1 >= 0 && columna + 1 < columnes) {

                //Condicional que comprova si el número buscat està tant a l’esquerra com a la dreta
                if (matriu[fila][columna - 1] == numBuscat.toString() && matriu[fila][columna + 1] == numBuscat.toString()) { //-1 es el num de la esquerra i +1 el de la dreta
                    resultat = matriu[fila][columna]
                }
            }
        }
    }

    //Imprimeix el resultat per pantalla
    println(resultat)
    sc.close()
}
