import java.util.Scanner

/*Entrada
El problema serà de tres línies. La primera tindrà un nombre, K que et dirà el tamany de l'array que has de crear La segona son K
nombres, separats per espais que et dirà el contingut de l'array que has de llegir. La tercera serà N, una posició de l'array a on has d'accedir.
Es garanteix que N<K.

Sortida
Tornaràs dues linies. La primera serà l'array sencer escrit, amb espais entre cada caràcter.
La segona serà el contingut de l'array a la posició N (recorda que la primera posició és 0).*/

fun main() {

    //Valor per introduïr el tamany de l'array
    val sc: Scanner = Scanner(System.`in`)
    val tamany: Int = sc.nextInt()
    //Array del tamany indicat abans
    val arr = Array(size = tamany) { sc.nextInt() }
    //Valor per introduïr la posició que volem comprovar
    val posicio: Int = sc.nextInt()

    //Imprimim per pantalla l'array i el nombre en la posició indicada
    println(arr.joinToString(" "))
    println(arr.get(posicio))

    sc.close()

}