import java.util.Scanner

/*Ja saps escriure arrays d'enters. Ara escriurem arrays de Strings.

Entrada
El problema serà de múltiples línies. La primera tindrà un nombre, K que et dirà el tamany de l'array que has de crear després vindran K línies,
tantes com el tamany de l'array, amb una String cadascuna L'última serà N, una posició de l'array a on has d'accedir. Es garanteix que N < K.

Sortida
Tornaràs K+1 linies. Primer serà l'array sencer escrit, amb salt de línea entre cada string.
La segona serà el contingut de l'array a la posició N (recorda que la primera posició es 0).*/

fun main() {

    //Valor per introduïr el tamany de l'array
    val sc: Scanner = Scanner(System.`in`)
    val tamany: Int = sc.nextInt()
    sc.nextLine()

    //Array del tamany indicat abans
    val arr = Array(size = tamany) { sc.nextLine() }
    //Valor per introduïr la posició que volem comprovar
    val posicio: Int = sc.nextInt()

    //Imprimim per pantalla l'array línia per línia
    for (linia in arr) {
        println(linia)
    }

    //Imprimim per pantalla l'array i la linia en la posició indicada
    println(arr[posicio])

    sc.close()

}