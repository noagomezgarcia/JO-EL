import java.util.Scanner

/*A Jordina li agraden els animals. Potser li agraden MASSA els animals. Té una col·lecció de disfresses d'animals, que ensenya amb orgull a tothom.
A vegades algú li pregunta si té un animal en concret a la seva col·lecció. La resposta gairebé sempre és sí.

Entrada
La primera línia indica els casos de prova a considerar Cada cas conté múltiples linies. La primera té un nombre K, que diu el nombre de línies que hi ha.
Després venen K−1 línies, cada una amb el nom d'un animal. l'última línea és el nom de l'animal que busquem a la col·lecció.

Sortida
Si l'animal buscat està contingut en la col·lecció de la Jordina, torna "SI". Si no, torna "NO".*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr el tamany de l'array
        val tamany: Int = sc.nextInt()
        sc.nextLine() //Salt de línia
        //Array del tamany indicat abans
        val arr = Array(size = tamany) { sc.nextLine() }
        //Valor per saber quin és l'últim valor que busquem, per això és -1
        val buscar = arr[tamany - 1]
        //Valor per activar si l'animal hi és a la colecció
        var animalALaColleccio: Boolean = false

        //Bucle que comprova si el valor de la posició actual és igual a la de l'animal que volem buscar
        for (i in 0 until tamany - 1) {
            if (arr[i] == buscar) {
                animalALaColleccio = true
            }
        }
        //Imprimeix per pantalla el resultat
        if (animalALaColleccio) {
            println("SI")
        } else {
            println("NO")
        }
    }

    sc.close()
}