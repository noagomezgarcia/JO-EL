import java.util.Scanner

/*Francesco Virgolini, el cotxe més veloç de tutti l'Italia, ha avançat a un altre cotxe en la copa del mon.

Entrada
La primera línia indica els casos de prova a considerar Cada cas compta amb un nombre variable de línies. La primera líniea té un enter, K
, que indica quants cotxes hi ha a la cursa, i després vindràn K
 línies, cadascuna amb el nom d'un cotxe. Es garanteix que un dels cotxes es dira "Francesco Virgolini", i mai serà el primer.

Sortida
Per cada cas de prova es vol retornar la llista amb Francesco Virgolini havent adelantat una posició, en format estàndard de llista.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc : Scanner = Scanner(System.`in`)
    val casos : Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr el nombre de cotxes
        val numCotxes : Int = sc.nextInt()
        sc.nextLine() //Salt de linia

        //Variable per inicialitzar la llista dels cotxes
        var llistaCotxes : MutableList<String> = mutableListOf()

        //Bucle per afegir a la llista cada cotxe
        repeat(numCotxes) {
            llistaCotxes.add(sc.nextLine())
        }

        //Valor per buscar la posició actual de Francesco
        val posFrancesco = llistaCotxes.indexOf("Francesco Virgolini")

        //Condicional per avançar una posició
        if (posFrancesco > 0) { //Si no està al primer lloc
            //Intercanviem Francesco amb el cotxe que té davant, per això utilitzem -1
            val cotxeDavant = llistaCotxes[posFrancesco - 1]
            llistaCotxes[posFrancesco - 1] = "Francesco Virgolini"
            llistaCotxes[posFrancesco] = cotxeDavant
        }

        //Imprimeix la llista actualitzada
        println(llistaCotxes)
    }

    sc.close()
}
