import java.util.Scanner

/*Diu la llegenda que Euler de petit va poder sumar molt fàcilment tots els números del 0 al 100 perquè va donar-se compte que 0+100 = 100, 1+99 = 100, 2+98 = 100, etc. D’aquí neix la fórmula d’Euler.
nota: Euler té 32109382190381290 fórmules diferents i totes es diuen fórmula d'Euler.

Entrada
La primera línia indica els casos de prova a considerar. Cada cas de prova compta amb un nombre N, que sempre ha de ser parell, i després N nombres enters.

Sortida
Per a cada cas, en una línia, digues la suma dels nombres oposats per grandària. És a dir, la suma del més petit amb el més gran, la suma del segon més petit amb el segón més gran,
la suma del tercer més petit amb el tercer més gran, etc., fins que els hagis dit tots. Hauràs de dir sempre N/2 nombres.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr el tamany de l'array
        val tamany: Int = sc.nextInt()
        //Array del tamany indicat abans
        val arr = Array(size = tamany) { sc.nextInt() }

        //Amb la funció .sort ordenem l'array
        arr.sort()

        //Bucle que llegeix posició per posició
        for (i in 0 until tamany) {
            val suma = arr[i] + arr[tamany - 1 - i]
            print("$suma ")
        }

        //Print per fer salt de linia quan acaba el cas
        println()

    }

    sc.close()

}