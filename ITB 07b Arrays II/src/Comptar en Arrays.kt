import java.util.Scanner

/*Bambino té en propietat bastants numeros i a vegades vol saber quants en té de cada tipus.
La propietat intel·lectual dels números és un tema espinós i segurament és l'última frontera de l'esclavatge que ens queda per superar, però no la tindrem en compte de moment.

Entrada
La primera línia indica els casos de prova a considerar. Cada cas conté tres linies. La primera té un nombre K.
La segona conté K nombres del 0 al 100. La tercera conté un nombre P.

Sortida
Per cada cas de prova es vol retornar quantes vegades ha aparegut el nombre P dintre de la anterior llista de K nombres.*/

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
        val p : Int = sc.nextInt()

        //Variable per guardar els cops que surt P dins l'array, que inicialment serà a 0
        var vegadesQueSurtP : Int = 0

        //Bucle que comprova si el número és P i condicional que si ho és llavors incrementa les vegades que surt
        for (i in arr) {
            if (i == p) {
                vegadesQueSurtP++
            }
        }

        //Imprimeix per pantalla les vegades que surt P
        println(vegadesQueSurtP)
    }

    sc.close()

}