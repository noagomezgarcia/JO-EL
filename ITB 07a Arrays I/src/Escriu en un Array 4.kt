import java.util.Scanner

/*Un cop la meva opinió sobre els arrays ha quedat clara, anem a canviar una mica. Modificarem l'array abans d'escriure'l.
Això significa que primer hauràs de fer un bucle per llegir l'array, i després un altre bucle per modificar-ho. No pots fer-ho només amb un sol bucle. Sad.

Entrada
El problema serà de tres línies. La primera tindrà un nombre, K que et dirà el tamany de l'array que has de crear La segona son K nombres,
separats per espais que et dirà el contingut de l'array que has de llegir.
La tercera serà N, un valor a sumar a tots els elements de l'array.

Sortida
Tornaràs l'array sencer escrit, amb espais entre cada caràcter, després d'haver sumat N a cada posició.*/

fun main() {

    //Valors per introduïr el tamany del array
    val sc : Scanner = Scanner(System.`in`)
    val tamany : Int = sc.nextInt()

    //Valor per definir un array del tamany introduït, però amb valors nulls
    val arr = arrayOfNulls<Int>(tamany)

    //Bucle per llegir l'array nombre per nombre
    for (i in 0 until tamany) {
        arr[i] = sc.nextInt()
    }

    //Valor per llegir el valor del número que volem sumar
    val n : Int = sc.nextInt()

    //Bucle per sumar al array el número introduït a cada nombre
    for (i in 0 until tamany) {
        arr[i] = arr[i]!! + n  //!! és per poder canviar el valor encara que inicialment l'hagím possat com a null
    }

    //Imprimim l'array amb cada nombre sumat
    for (i in 0 until tamany) {
        print("${arr[i]} ")
    }

    sc.close()

}