import java.util.Scanner

/*A Bambino li agraden els videojocs.

Estava jugant al Bloodborne i va veure que tenia 2 lletres iguals seguides, en aquest cas oo. Després va veure que això passa amb molts altres jocs, com aSSaSSins crEEd.
Per tant Bambino ha creat la nova regla de que un array es Bloodborne-like si té dos elements seguits iguals. Donat un array, pots dir si compleix la nova regla que ha trobat Bambino?

Entrada
El problema comença amb un nombre N que diu els casos de prova que hi ha. Cada cas son dues línies. en la primera surt K, el tamany de l'array Després venen K nombres.

Sortida
Si l'array té dos elements seguits, dirà SI. En cas contrari, dirà NO.*/

fun main() {

    //Valors per introduïr el nombre de casos
        val sc : Scanner = Scanner(System.`in`)
        val casos : Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
        repeat(casos) {
            //Valor per introduïr el tamany de l'array
            val tamany : Int = sc.nextInt()
            //Array del tamany indicat abans
            val arr = Array(size = tamany) { sc.nextInt() }

            //Variable que canviarem a true si hi ha algún element igual
            var iguals : Boolean = false

            //Bucle que llegeix si hi ha alguna posició igual i si hi ha canvia iguals a true
            for (i in 1 until tamany) {
                if (arr[i] == arr[i - 1]) {
                    iguals = true
                }
            }

            //Condicional que imprimeix per pantalla el resultat depenen de si iguals és true o false
            if (iguals) println("SI") else println("NO")

        }

    sc.close()

}
