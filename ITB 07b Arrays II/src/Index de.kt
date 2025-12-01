import java.util.Scanner

/*Rubén té un harem de folis. (No jutgeu). Cada foli el té en una carpeta numerada a partir del 0.
Li agradaria tenir un sistema per a poder accedir ràpidament a la seva carpeta en cas de necessitar Urgentment el foli.

Entrada
La primera línia indica els casos de prova a considerar Cada cas conté tres linies. La primera té un nombre K.
La segona conté K nombres del 0 al 100. La tercera conté un nombre FOLI.

Sortida
S'ha de tornar la posició del foli que és igual a FOLI. En cas d'haver folis repetits, torna la posició del primer.
Considera que les posicions comencen per 0. Si el foli no està, torna -1.*/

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

        //Variable per guardar el nombre FOLI
        val foli : Int = sc.nextInt()

        //Variable per guardar la posició, que inicialmen serà -1 per imprimir-la en cas que el foli no hi sigui
        var posicio : Int = -1
        //Variable per veure si trobem el foli dins l'array, que inicialment serà false
        var trobat : Boolean = false

        //Bucle que llegeix les posicions de l'array
        for (i in 0 until tamany) {

            //Bucle que comproba si trobat és diferent de true i l'index del array és igual a foli,
            //llavors actualitza la posició i trobat.
            if (trobat != true && arr[i] == foli) {
                posicio = i
                trobat = true
            }
        }

        //Imprimeix per pantalla la posició del foli
        println(posicio)

    }

    sc.close()

}