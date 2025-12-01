import java.util.Scanner

/*En el joc d’Scrabble es disposa d’un taulell de 15x15 caselles on cada jugador forma paraules encadenades fins que no resten fitxes per col.locar.
Les paraules es formen amb lletres (cada lletra en una fitxa). A cada joc hi ha un nombre determinat de lletres, les més habituals estan repetides vàries vegades,
però hi ha lletres que es troben una o dos vegades únicament. En aquesta ocasió considerem es juga a les 26 lletres de l’alfabet anglès (de l’A a la Z).

Entrada
L’entrada conté una primera línia amb el número de casos de prova a tractar. A continuació, per cada cas de prova trobareu una línia amb 26 números enters separats per un espai en blanc,
què corresponen al nombre total de lletres de cada tipus. El primer nombre indica el nombre d’A’s, el segon, el nombre de B’s, …, fins al últim, que indica el nombre de Z’s.

Desprès entraran una sèrie de paraules, cadascuna en una línia. L’última, serà un ‘.’, que no s’ha de processar.

Sortida
Per cada cas de prova mostrar en nombre total, i les paraules que s’han pogut formar, fent servir les fitxes inicials. El resultat cal mostrar-ho en la sola línia,
separant els valors per un espai en blanc. Cal respectar l’ordre d’entrada.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()
    sc.nextLine() //Netejem el salt de línia

    //Bucle per repetir el nombre de casos
    repeat(casos) {

        //Llegim els 26 números corresponents al nombre de fitxes de cada lletra
        val quantitats = sc.nextLine().split(" ").map { it.toInt() }.toMutableList()

        //Llista buida per guardar les paraules que s’han pogut formar
        val paraulesFormades = mutableListOf<String>()

        //Variable per controlar si hem arribat al punt
        var puntTrobat = false

        //Bucle que continuarà fins que es trobi el punt
        while (!puntTrobat) {
            //Valor per introduïr la paraula
            val paraula = sc.nextLine()

            //Condicional que comprova si hem arribat al final del cas (punt)
            if (paraula == ".") {
                puntTrobat = true
            } else {
                //Convertim la paraula a majúscules per comparar amb l’alfabet
                val p = paraula.uppercase()

                //Fem una còpia temporal de les fitxes actuals per comprovar si podem formar la paraula
                val fitxesTemp = quantitats.toMutableList()
                var esPotFormar = true

                //Bucle per comprovar si hi ha suficients fitxes per cada lletra de la paraula
                for (lletra in p) {
                    //Calculem la posició dins de l’alfabet
                    val index = lletra - 'A'
                    //Restem una fitxa del tipus de lletra corresponent
                    fitxesTemp[index]--
                    //Condicional per comprovar si ens hem quedat sense fitxes d’aquesta lletra
                    if (fitxesTemp[index] < 0) {
                        esPotFormar = false
                    }
                }

                //Condicional que comprova si s’ha pogut formar la paraula
                if (esPotFormar) {
                    //Afegeix la paraula a la llista de paraules formades
                    paraulesFormades.add(p)
                    //Bucle per actualitzar la llista de fitxes amb la versió temporal
                    for (posicio in fitxesTemp.indices) {
                        quantitats[posicio] = fitxesTemp[posicio]
                    }
                }
            }
        }

        //Condicional per imprimir el resultat
        if (paraulesFormades.isEmpty()) {
            println("0")
        } else {
            //Imprimeix el nombre de paraules i després totes les paraules formades separades per espais
            println("${paraulesFormades.size} ${paraulesFormades.joinToString(" ")}")
        }
    }

    sc.close()
}

