import java.util.Scanner

/*La classe de Segon de DAM-Vi està plena d’otakus. Una de les grans aficions dels otakus es “Shipear” parelles.
És a dir, imaginar que dos alumnes són parella i dir lo macos que estan junts. Per a un major efecte comèdic, sempre agafen a l’alumne més alt i l’alumne més baix.
Es considera que com més diferència d’alçada hi hagi, millor és el shipeig.

Entrada
La primera línia indica els casos de prova a considerar Cada cas de prova és una linea amb diferents nombres.
El primer, N, es el nombre d’alumnes que hi ha una classe, seguides de l’alçada de cada alumnes en centímetres. Les alçades estaran entre 100 i 220.

Sortida
En cada ronda, s’haurà de dir la diferència d’alçada del millor shipeig possible.*/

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

        //Valors amb l'alçada més baixa i més alta, que inicialment seràn els indicats
        var alcadaMesBaixa : Int = Int.MAX_VALUE
        var alcadaMesAlta : Int = Int.MIN_VALUE

        //Bucle que comprova posició per posició
        for (i in 0 until tamany) {

            //Condicional que actualitza els valors segos quines són l'alçada més alta i la més baixa
            if (arr[i] < alcadaMesBaixa) {
                alcadaMesBaixa = arr[i]
            } else if (arr[i] > alcadaMesAlta) {
                alcadaMesAlta = arr[i]
            }
        }

        //Restem la diferència d'alçada
        val diferenciaAlcada = alcadaMesAlta - alcadaMesBaixa

        //Imprimim per pantalla la diferència
        println(diferenciaAlcada)

    }

    sc.close()

}