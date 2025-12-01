import java.util.Scanner

/*El Cap d'estudis m'ha cridat l'atenció per les sabates que duc, que estan totalment trencades.
He intentat convèncer-lo de que les sabates trencades son l'evolució lògica dels texans estripats i que per tant vaig a la moda,
pero m'ha dit que em compri unes noves sabates. Jo calço un 42, pero realment un 41 o un 43 ja em van bé.

Entrada
El problema comença amb un nombre N que diu quants casos té. Cada cas son 3 línies. La primera té un nombre K amb el tamany de l'array de sabates.
Després K nombres amb la mida de totes les sabates. Tots entre 8 i 60. per últim un nombre M amb la meva mida.

Sortida
Si hi ha unes sabates a l'array que vagin aproximadament bé. es respondrà "SI", sinó, "NO". Es considera aproximadament bé quan és igual a M, un menys, o un més.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc : Scanner = Scanner(System.`in`)
    val casos : Int = sc.nextInt()

    //Bucle que repeteix el nombre de casos
    repeat(casos) {
        //Valor per introduïr el tamany de l'array
        val tamany : Int = sc.nextInt()
        //Array del tamny indicat
        val arr = Array(size = tamany) {sc.nextInt()}
        //Valor per introduïr la mida
        val mida : Int = sc.nextInt()
        //Boolean que s'activara si a l'array trobem un número igual que la mida
        var midaAlArray : Boolean = false

        //Bucle que comprova si algun nombre de l'array és igual al de la mida, -1M o +1M i si n'hi ha, posa midaAlArray a true
        for (i in 0 until tamany) {
            if (arr[i] == mida || arr[i] == mida - 1 || arr[i] == mida + 1) {
                midaAlArray = true
            }
        }

        //Condicional que fa que si la mida es troba al array imprimeixi si i no en cas contrari
        if (midaAlArray == true) {
            println("SI")
        } else println("NO")

    }

    sc.close()
}
