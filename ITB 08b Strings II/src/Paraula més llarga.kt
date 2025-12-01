import java.util.Scanner

/*Donada una frase, calcula el nombre de lletres que formen la paraula més llarga.

Entrada
El primer nombre indica els casos de prova. Cada cas de prova consistirà en una frase. El text seran caràcters estàndar de l'alfabet anglès, sense accents.
El separador entre paraules serà sempre un espai en blanc. Nota: les lletres poden ser majúscules i minúscules.

Sortida
Per cada cas de prova es mostrarà un nombre que indica el total de lletres que conté la paraula més llarga.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()
    sc.nextLine() //Netejem el salt de línia

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr la frase
        val frase = sc.nextLine().trim().split(" ")
        //Variable per guardar la paraula més llarga, que inicialment no és cap
        var paraulaMesLlarga : String = ""

        //Bucle per comprovar cada paraula
        for (paraula in frase) {

            //Condicional que actualitza la paraula més llarga en cas que ho sigui
            if (paraula.length > paraulaMesLlarga.length){
                paraulaMesLlarga = paraula
            }
        }

        //Imprimeix la llargada de la parula més llarga
        println(paraulaMesLlarga.length)

    }

    sc.close()

}