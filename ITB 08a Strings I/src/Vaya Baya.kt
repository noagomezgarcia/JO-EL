import java.util.Scanner

/*Mai he entés la necessitat de la b alta i la v baixa. Sonen igual. No serveixen per res. Només confonen. Anem a fer una revolució.

Entrada
El problema comença amb un nombre N que diu quants casos té. Cada cas es una línea amb una frase.

Sortida
Per cada cas torna la mateixa frase intercanviant totes les "b" per "v" i "v" per "b".*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()
    sc.nextLine() //Netejaem el salt de línia

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr la frase
        val frase : String = sc.nextLine()
        //Variable per guardar la nova frase amb les lletres canviades
        var novaFrase = ""

        //Bucle per recorrer cada caracter en la frase
        for (caracter in frase) {

            //Condicional per canviar les b a v i al inrevés
            if (caracter == 'v') {
                novaFrase += 'b'
            } else if (caracter == 'b') {
                novaFrase += 'v'
            } else if (caracter == 'V') {
                novaFrase += 'B'
            } else if (caracter == 'B') {
                novaFrase += 'V'
            } else {
                novaFrase += caracter
            }
        }

        //Imprimeix per pantalla la nova frase amb les b i v canviades
        println(novaFrase)

    }

    sc.close()

}