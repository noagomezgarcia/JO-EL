import java.util.Scanner

/*En el Poker Texas Hold’em, al final de la partida jugues amb 7 cartes (les dues a la teva ma i les 5 del flop).
Un cop fet això es calcula quina jugada tens. Les escales i les escales Reials són de les millors jugades possibles.
Una escala és quan tens 5 cartes consecutives dintre de les 7.
Una escala reial és quan tens just 10, Jack, Reina, Rei, i As

Entrada
La primera línia indica els casos de prova a considerar Cada cas de prova és una linia amb 7 nombres del 1 al 13, indicant les teves dues cartes a la ma i les 5 del flop.
És irrelevant quina és quina. Jack és 11, Reina és 12, i Rei és 13. L’as és 1.

Sortida
Per a cada cas hauràs de dir si tens una escala, escala reial, o no tens res.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Array del tamany indicat abans
        val arr = Array(size = 7) { sc.nextInt() }
        //Ordenem l'array amb .sort per poder accedir als números més petits i més grans
        arr.sort()
        //Variable per eliminar duplicats per evitar errors amb valors repetits
        val cartes = arr.distinct()
        //Variable de resultat que per defecte serà no
        var resultat : String = "NO"

        //Condicional per comprovar primer si és una escala reial
        if (listOf(1, 10, 11, 12, 13).all { it in cartes }) {
            resultat = "ESCALA REIAL"
        } else {
            //Variable booleana per saber si hi ha una escala
            var teEscala = false

            //Bucle per buscar una seqüència de 5 cartes consecutives
            for (i in 0..cartes.size - 5) {
                if (cartes[i + 1] == cartes[i] + 1 &&
                    cartes[i + 2] == cartes[i + 1] + 1 &&
                    cartes[i + 3] == cartes[i + 2] + 1 &&
                    cartes[i + 4] == cartes[i + 3] + 1) {
                    teEscala = true
                }
            }

            //Condicional per si s’ha trobat una escala, actualitzem el resultat
            if (teEscala) {
                resultat = "ESCALA"
            }
        }

        //Imprimeix per pantalla el resultat
        println(resultat)
    }

    sc.close()
}