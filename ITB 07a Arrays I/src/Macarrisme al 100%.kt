import java.util.Locale
import java.util.Scanner

/*Generalment els programes d'ordinador donen els % fent servir un número entre 0 i 1. Però això és difícil d'entendre per als humans. És molt més comprensible 72% que 0.72

Entrada
El problema comença amb un número N
que diu el tamany de l'array que cal fer servir. Després hi ha una línea amb N
valors, tots ells entre 0 i 1, amb no més de 2 decimals. Els valors es poden llegir amb un nextDouble().

Sortida
Es tornarà l'array sencer, a on cada número s'ha transformat en la seva representació en %, afegint el caràcter de % al final.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`).useLocale(Locale.ENGLISH)
    val tamany: Int = sc.nextInt()

    //Valor per definir un array del tamany introduït, però amb valors nulls
    val arr = Array(tamany){sc.nextDouble()}

    //Bucle per llegir l'array nombre a nombre, fer el seu 100% i imprimir-ho
    for (i in 0 until tamany) {
        arr[i] = (arr[i] * 100)
        print("${arr[i]}% ")
    }

    sc.close()
}