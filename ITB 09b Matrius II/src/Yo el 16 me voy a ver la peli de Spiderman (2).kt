import java.util.Scanner

/*Arnau va el 16 a veure la peli de Spiderman. Això significa que es perdrà una hora de classe abans i una hora de classe després.
Qui va a veure una peli EN MEITAT DEL SEU HORARI ESCOLAR?

Entrada
El cas de prova comença amb dos nombres, f i c, que tenen les files i les columnes de la matriu.
Després, f*c Strings que detallen el contingut de la matriu. Hi haurà una i només una string que dirà SPIDERMAN.

Sortida
La sortida són dues línies. S'ha de dir la classe que està immediatament a sobre de SPIDERMAN, i la que està immediatament a sota de SPIDERMAN,
que són les classes que es perdrà. Si SPIDERMAN no té una classe a sobre o a sota es dirà respectivament NO.*/

fun main() {

    //Valors per introduïr el tamany de la matriu
    val sc: Scanner = Scanner(System.`in`)
    val files: Int = sc.nextInt()
    val columnes: Int = sc.nextInt()

    //Valor per crear la matriu buida
    val matriu = MutableList(files) { MutableList(columnes) { "" } }

    //Bucle per llegir els valors de la matriu
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {
            matriu[fila][columna] = sc.next()
        }
    }

    //Variables per guardar la posició de SPIDERMAN. El -1 indica que encara no s'ha trobat spiderman
    var filaSpiderman = -1
    var columnaSpiderman = -1

    //Bucle que busca la posició exacta on es troba SPIDERMAN
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {
            //Condicional que comprova si la casella actual conté SPIDERMAN
            if (matriu[fila][columna] == "SPIDERMAN") {
                filaSpiderman = fila
                columnaSpiderman = columna
            }
        }
    }

    //Condicional que comprova si hi ha fila a sobre i imprimeix el resultat
    if (filaSpiderman > 0) {
        println(matriu[filaSpiderman - 1][columnaSpiderman])
    } else {
        println("NO")
    }

    sc.close()
}
