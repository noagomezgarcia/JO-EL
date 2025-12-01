import java.util.Scanner

/*T'has fixat que si no fos perque en aquest número poso el multiplicand al final es podria fer sense arrays?
Això es perque vull que ho facis amb arrays. Em paguen per això.

Entrada
La primera línia indica els casos de prova a considerar Cada cas conté tres linies. La primera té un nombre K.
La segona conté K nombres del 0 al 100. La tercera conté un nombre P.

Sortida
Per cada cas de prova es vol retornar tota la llista de nombres propocionada, multiplicats per P.*/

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
        //Valor per introduir P
        val multiplicarPer : Int = sc.nextInt()

        //Bucle que multiplica cada número de l'array per el nombre indicat i ho imprimeix per pantalla
        for (i in arr) {
            print("${i*multiplicarPer} ")
        }
    }

    sc.close()

}