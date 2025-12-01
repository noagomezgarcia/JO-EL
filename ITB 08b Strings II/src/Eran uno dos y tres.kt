import java.util.Scanner

/*Eran uno dos i tres, los famosos mosqueperros. El malvado Cardenal Richelieu ha colado gatos
(entre otras cosas indeseables) en los cuerpos de elite de los mosqueperros.
Pasa revista a las tropas y separa los mosqueperros y todo lo demás.

Entrada:
La primera línia indica els casos de prova a considerar. Cada cas de prova té dues línies.
La primera és un nombre N que indica quantes tropes hi ha.
Després vindrà una segona línia amb N tropes, separades per comes.

Sortida:
Per a cada cas hauràs de donar dues llistes en format estàndard de llista.
La primera tindrà totes aquelles tropes que continguin "Mosqueperro".
La segona totes aquelles que no. L'ordre de les llistes ha de respectar l'ordre de les tropes.*/

fun main() {

    //Valor per introduïr el nombre de casos
    val sc = Scanner(System.`in`)
    val casos = sc.nextInt()
    sc.nextLine() //Netejem el salt de línia

    //Bucle que repeteix el procés per cada cas
    repeat(casos) {

        //Valor per introduïr el nombre de tropes
        val numTropes = sc.nextInt()
        sc.nextLine() //Netejem el salt de línia

        //Valor per introduïr la línia amb les tropes separades per comes
        val tropesEntrada = sc.nextLine()

        //Dividim la línia per comes per obtenir cada tropa
        val llistaTropes = tropesEntrada.split(", ")

        //Llistes buides per guardar les tropes segons el tipus
        val llistaMosqueperros = mutableListOf<String>()
        val llistaAltres = mutableListOf<String>()

        //Bucle que recorre cada tropa
        for (tropa in llistaTropes) {

            //Booleà per comprovar si conté la paraula "Mosqueperro"
            var conteMosqueperro = false

            //Bucle que recorre cada paraula dins de la tropa
            for (paraula in tropa.split(" ")) {
                //Condicional que comprova si la paraula és exactament "Mosqueperro"
                if (paraula == "Mosqueperro") {
                    conteMosqueperro = true
                }
            }

            //Condicional que afegeix la tropa a la llista corresponent
            if (conteMosqueperro) {
                llistaMosqueperros.add(tropa)
            } else {
                llistaAltres.add(tropa)
            }
        }

        //Imprimeix les dues llistes
        println(llistaMosqueperros)
        println(llistaAltres)
    }

    sc.close()
}



