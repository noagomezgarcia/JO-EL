import java.util.Scanner

/*El tres en raya pero con gatos.

Entrada
La primera línia indica els casos de prova a considerar. Cada cas tindrà dues línies, la primera tindrà el nombre de files (F) i la segona el nombre de columnes (C), seguit de una matriu F*C amb una serie de nombres que seràn 1 (gat) o 0 (res). (Els gats utilitzats en una ratlla no poden utilitzar-se per formar una altre).

Sortida
Per a cada cas hauràs de donar la quantitat de línies que es poden formar amb els gats de la matriu, en format de un nombre únic.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc = Scanner(System.`in`)
    val casos = sc.nextInt()

    //Bucle que recorre cada cas
    repeat(casos) {

        //Valors per introduïr el tamany de la matriu
        val files: Int = sc.nextInt()
        val columnes: Int = sc.nextInt()

        //Valor per crear la matriu buida
        val matriu = MutableList(files) { MutableList(columnes) { 0 } }

        //Bucle per llegir els valors de la matriu
        for (fila in 0 until files) {
            for (columna in 0 until columnes) {
                matriu[fila][columna] = sc.nextInt()
            }
        }

        //Comptador de ratlles que inicialment serà a 0
        var intNumRatlles: Int = 0

        //Bucle per buscar tres en ratlla
        for (fila in matriu.indices)
            for (columna in matriu[0].indices) {

                //Condicional que busca en vertical
                if (fila <= (matriu.lastIndex - 2) //-2 perquè volem mirar 3 files des de la fila actual
                    && matriu[fila][columna] == 1
                    && matriu[fila + 1][columna] == 1 //+1 perquè és la següent fila
                    && matriu[fila + 2][columna] == 1 //+2 perquè és la fila després de la següent
                ) {
                    intNumRatlles++
                    matriu[fila][columna] = 0
                    matriu[fila + 1][columna] = 0
                    matriu[fila + 2][columna] = 0
                }

                //Condicional que busca en horitzontal
                if (columna <= (matriu[0].lastIndex - 2) //-2 perquè volem mirar 3 columnes des de la columna actual
                    && matriu[fila][columna] == 1
                    && matriu[fila][columna + 1] == 1 //+1 perquè és la columna següent
                    && matriu[fila][columna + 2] == 1 //+2 perquè és la columna després de la següent
                ) {
                    intNumRatlles++  //Incrementem el comptador de ratlles trobades, perquè hem trobat una línia horitzontal completa
                    matriu[fila][columna] = 0  //Marquem la primera cel·la de la línia com a utilitzada, ja no es podrà tornar a comptar
                    matriu[fila][columna + 1] = 0  //Marquem la segona cel·la de la línia com a utilitzada (mateixa fila, columna següent)
                    matriu[fila][columna + 2] = 0  //Marquem la tercera cel·la de la línia com a utilitzada (mateixa fila, dues columnes a la dreta)
                }


                //Condicional que busca en diagonal
                if (fila <= (matriu.lastIndex - 2) //-2 perquè tres files necessàries per la diagonal
                    && columna <= (matriu[0].lastIndex - 2) //-2 perquè tres columnes necessàries per la diagonal
                    && matriu[fila][columna] == 1
                    && matriu[fila + 1][columna + 1] == 1 //+1 fila i columna per la diagonal
                    && matriu[fila + 2][columna + 2] == 1 //+2 fila i columna per completar la diagonal
                ) {
                    intNumRatlles++  //Incrementem el comptador de ratlles trobades, perquè hem trobat una diagonal completa
                    matriu[fila][columna] = 0  //Marquem la primera cel·la de la diagonal com a utilitzada, ja no es podrà tornar a comptar
                    matriu[fila + 1][columna + 1] = 0  //Marquem la segona cel·la de la diagonal com a utilitzada (+1 fila i +1 columna)
                    matriu[fila + 2][columna + 2] = 0  //Marquem la tercera cel·la de la diagonal com a utilitzada (+2 files i +2 columnes)
                }
            }
        //Imprimeix per pantalla el resultat
        println(intNumRatlles)
    }
    sc.close()
}
