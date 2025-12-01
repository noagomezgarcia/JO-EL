import java.util.Scanner

/*El departament d'ensenyament ha dit que hem de baixar la ràtio d'alumnes. Per a aconseguir-ho, farem una loteria i tirarem a un pou amb caimans a aquells que la guanyin.

Entrada
La primera línia indica els casos de prova a considerar Cada cas conté tres linies. La primera té un nombre K
. La segona conté K
 noms d'una sola paraula. La tercera conté un nombre P

Sortida
Per cada cas de prova es vol retornar tota la llista de nombres propocionada, però sense l'alumne que era a la posició P
. Aquest està amb els caimans. Es considera que la primera posició és 0.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc : Scanner = Scanner(System.`in`)
    val casos : Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr el tamany de la llista
        val tamany : Int = sc.nextInt()
        //Valor per crear la llista del tamany indicat
        val llistaNoms : MutableList<String> = mutableListOf()
        //Bucle per afegir a la llista cada nombre
        repeat(tamany) {
            llistaNoms.add(sc.next())
        }
        //Valor per introduïr la posicio
        val posicio : Int = sc.nextInt()

        //Bucle que recorre la llista per imprimir els alumnes que no han caigut al pou
        for (index in llistaNoms.indices) {
            //Condicional per que si l’índex no és el de l’alumne eliminat, l’imprimim
            if (index != posicio) {
                print(llistaNoms[index])
            }
        }
        println()//Salt de linia

    }
    sc.close()
}