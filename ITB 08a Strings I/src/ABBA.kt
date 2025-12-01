import java.util.Scanner

/*ABBA va ser un grup suec de música pop que es va crear a Estocolm l'any 1972, però la fama li va arribar l'any 1974 en guanyar el Festival de la Cançó d'Eurovisió d'aquell any amb la seva cançó Waterloo.
Van aprofitar aquell moment per encadenar un èxit darrere un altre fins a convertir-se en la banda amb més vendes de la dècada dels setanta.

El grup va destacar també pel seu atrevit vestuari, extravagant i molt colorit. El nom del grup tampoc deixava indiferent, ja que estava compost per les inicials dels quatre membres del grup:
Agneta, Björn, Benny i Anni-Frid.

Entrada
L'entrada comença amb el nombre de casos a processar. El màxim de casos a processar serà de 100.

Cada cas conté la llista de membres d'un grup musical. Un grup musical té un mínim de dos membres i un màxim de quinze (si fossin més no tocarien a res a l'hora de repartir-se els guanys...)
La llista es compon pel nom de cadascú dels membres separats per comes a excepció de l'últim membre, que en comptes d'una coma té la conjunció "i".

Sortida
Per a cada cas cal indicar la primera lletra del nom de cadascun dels membres en majúscules, sense accents.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()
    sc.nextLine() //Netejaem el salt de línia

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr la paraula
        var linia: String = sc.nextLine().lowercase()

        //Valor per busquem la última i i condicional per substituir-la per una coma
        val posUltimaI = linia.lastIndexOf(" i ")
        if (posUltimaI != -1) { // lastIndexOf(" i ") busca l’última aparició de la paraula " i " a la frase. Si no la troba, retorna -1 que vol dir que no hi és
            linia = linia.substring(0, posUltimaI) + ", " + linia.substring(posUltimaI + 3) //El 3 serveix per saltar els 3 caràcters de " i " al fer el substring
        }

        //Valors per separar tot pels blocs principals amb coma
        val noms = linia.split(",")
        var resultat = ""

        //Bucle per llegir cada nom
        for (nom in noms) {
            val nomNet = nom.trim()

            //Valor per agafar la primera lletra real (que sigui una lletra, no espai)
            var lletra = nomNet[0]

            //Condicional per treure accents i passar a majúscula
            when (lletra) {
                'á', 'à' -> lletra = 'a'
                'é', 'è' -> lletra = 'e'
                'í', 'ï' -> lletra = 'i'
                'ó', 'ò' -> lletra = 'o'
                'ú', 'ü' -> lletra = 'u'
                'ç' -> lletra = 'c'
            }

            resultat += lletra
        }

        //Imprimeix per pantalla les inicials del grup en majúscules
        println(resultat.uppercase())
    }

    sc.close()
}