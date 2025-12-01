import java.util.Scanner

/*Aquest estiu caminant pel barri de La Rosaleda, a Màlaga, es va fer l’hora de dinar ... i vet aquí que vaig trobar un lloc on venien pollastres rostits ...

No m’agrada fer publicitat, però era “el asador rosaleda” ... i de seguida vaig veure una cosa curiosa al seu nom ... si el partíem per la meitat, les lletres de cada meitat eren les mateixes!!!, incloent-hi els espais.

Entrada
L’entrada comença amb un valor enter que indicarà el número de casos de prova.

Per cada cas de prova, vindrà una línia amb una frase que no estarà buida i completament en minúscules

Sortida
Per cada cas de prova s’indicarà en una línia:

SI ... si la frase compleix que partida per la meitat, la primera meitat i la segona tenen els mateixos caràcters i en la mateixa quantitat.

NO ... cas contrari.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()
    sc.nextLine() //Netejem el salt de línia

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr la frase
        val frase : String = sc.nextLine()

        //Variable que guarda la meitat de la longitud
        val meitat = frase.length / 2 //Dividim entre 2 per separar en dues parts iguals

        //Variables per guardar les dues parts de la frase
        val primeraPart: String
        val segonaPart: String

        //Condicional que comprova si la llargada és parella o imparella
        if (frase.length % 2 == 0) {
            //Si és parella es divideix exactament per la meitat
            primeraPart = frase.substring(0, meitat)
            segonaPart = frase.substring(meitat)
        } else {
            //Si és imparella s’ignora la lletra central i es compara la resta (per això els nombres)
            primeraPart = frase.substring(0, meitat)
            segonaPart = frase.substring(meitat + 1)
        }

        //Condicional que comprova si les dues meitats contenen les mateixes lletres en la mateixa quantitat i imprimeix el resultat
        if (primeraPart.toList().sorted() == segonaPart.toList().sorted()) {
            println("SI")
        } else {
            println("NO")
        }
    }

    sc.close()
}
