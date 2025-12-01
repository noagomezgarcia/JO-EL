import java.util.Scanner

/*Vicente vivia en un poble perdut a les muntanyes. No tenien ni aigua a casa, i l’havien de buscar a un pou, a qualsevol hora del dia.
La veritat és que passava moltes estones al dia caminant entre casa seva i el pou, i a vegades se li feia de nit.
El trajecte era avorrit, però Vicente, que era molt imaginatiu, sempre buscava algun entreteniment.
Un dia de lluna plena, va pensar com podria anar el pou a la lluna, encara que sigui fent volant la imaginació, i ... certament va trobar la manera.

Entrada
La primera línia indica els casos de prova a considerar Cada cas de prova comença amb una línia amb un nombre K, seguit per un nombre K de línies.
Cada línia contindrà una única paraula (sense espais ni accents, tot en majúscules).

Sortida
Vicente vol saber si la seqüència de paraules de cada cas de prova compleix el següent:

 - Totes les paraules tenen la mateixa longitud
 - Dues paraules consecutives són sempre iguals tret d’una única lletra que canvia (pot ser qualsevol lletra).
 Si es compleixen aquestes dues condicions, respondrà CORRECTE Cas contrari respondrà INCORRECTE*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr el número de paraules
        val numParaules : Int = sc.nextInt()
        sc.nextLine() //Netejem el salt de línia

        //Variable per guardar la longitud de la paraula que inicialment serà 0
        //El 0 indica "encara no inicialitzat" (cap longitud assignada)
        var longitudParaula : Int = 0
        //Variable per indicar si el cas és correcte o no
        var correcte : Boolean = true
        //Llista buida inicialment amb la llista de paraules
        val llistaParaules = mutableListOf<String>()

        //Bucle per repetir el nombre de paraules
        repeat(numParaules) {
            //Valor per introduïr la paraula
            val paraula = sc.nextLine()
            //Afegim la paraula a la llista de paraules
            llistaParaules.add(paraula)

            //Condicional que inicialitza la longitud amb la primera paraula
            if (longitudParaula == 0) {
                longitudParaula = paraula.length
            }

            //Condicional que comprova si totes les paraules tenen la mateixa llargada
            //Si alguna no coincideix, marquem correcte = false
            if (longitudParaula != paraula.length) {
                correcte = false
            }
        }

        //Condicional per comprovar la diferència d'una sola lletra entre paraules consecutives
        if (correcte) {
            //Variable que indica si totes són correctes, que inicialment serà a true
            var totesCorrectes = true

            //Bucle per recórrer totes les paraules excepte l'última
            //Utilitzem "index" per ser més descriptiu que un simple "i"
            //Fem fins a size - 1 per no sortir-nos de la llista quan mirem index+1
            for (index in 0 until llistaParaules.size - 1) {
                //Agafem dues paraules consecutives
                val p1 = llistaParaules[index]
                val p2 = llistaParaules[index + 1] //1 per fer la posició 2
                //Comptador per les diferències de lletres
                var diffs = 0

                //Bucle per comparar cada lletra de les dues paraules
                //Utilitzem "pos" per indicar la posició dins de la paraula
                for (pos in p1.indices) {
                    if (p1[pos] != p2[pos]) {
                        diffs++
                    }
                }

                //Si la diferència no és exactament d'una lletra (és a dir, diffs != 1), marquem com a incorrecte
                if (diffs != 1) { //El 1 aquí significa una lletra diferent
                    totesCorrectes = false
                }
            }

            //Condicional que si alguna comparació ha fallat, posa correcte a false
            if (!totesCorrectes) {
                correcte = false
            }
        }

        //Imprimeix per pantalla el resultat segons si és correcte o incorrecte
        if (correcte) println("CORRECTE") else println("INCORRECTE")
    }

    sc.close()
}
