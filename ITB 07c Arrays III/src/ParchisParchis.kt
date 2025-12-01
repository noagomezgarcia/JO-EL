import java.util.Scanner
/*A Bambino li agrada jugar al Parchís, i el grup de música Parchis. Li agrada especialment jugar al Parchís mentre escolta Parchís. A aquest concepte li diu ParchísParchís.

En el Parchis, quan arribes a “casa” (la zona del teu color a on només poden entrar les teves fitxes), has d’arribar a l'última casella amb un nombre exacte de jugades, si no “rebotes” en la casella de meta i tornes enrera. La següent tirada tornes a anar endavant

Entrada
La primera línia indica els casos de prova a considerar Cada cas de prova és una linea amb 4 nombres. El primer es la posició inicial, del 0 al 7. els 3 següents son 3 tirades de daus del 1 al 6

Sortida
Per a cada cas hauràs de dir la posició final després de les 3 tirades de daus, tenint en compte de que si algún cop arrives a l’última casella (8) ja has guanyat i la resta de tirades son irrelevants*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Variable per entrar la posició inicial
        val posicioInicial = sc.nextInt()
        //Array del tamany indicat
        val arr = Array(size = 3) { sc.nextInt() }
        //Variable que anirem actualitzan conforme la posició canvï
        var posicioActual = posicioInicial

        //Bucle que actualitza la posició actual a cada tirada
        for (tirada in arr) {
            //Condicional per només moure’s si no ha arribat a la meta (casella 8) i actualitzar la posició actual
            if (posicioActual < 8) {
                posicioActual += tirada
                //Condicional per rebotar enrere si traiem més d'un 8
                if (posicioActual > 8) {
                    posicioActual = 8 - (posicioActual - 8)
                }
            }
        }
        //Imprimeix per pantalla el resultat
        println(posicioActual)
    }

    sc.close()

}