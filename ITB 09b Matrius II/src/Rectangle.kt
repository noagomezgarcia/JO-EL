import java.util.Scanner

/*Molt software gràfic es basa en el que es coneixen com rasters. El cas més senzil de ràster es el que tracta una pantalla com una matriu de pixels i després hi dibuixa.

Entrada
La primera línea tindrà dos nombres, F
 i C
 que et dirà el tamany de la matriu que has de crear La segona tindrá quadre nombres f1,c1
, que sera la fila i la columna del cantó superior esquerra del rectangle, i f2,c2
 amb la fila i columna del cantó inferior dret del rectangle

Sortida
Dibuixa la matriu amb punts "." i el rectangle amb "X".*/

fun main() {

    //Valors per introduïr el tamany de la matriu
    val sc: Scanner = Scanner(System.`in`)
    val files: Int = sc.nextInt()
    val columnes: Int = sc.nextInt()

    //Valor per crear la matriu inicial plena de punts
    val matriu = MutableList(files) { MutableList(columnes) { "." } }

    //Valors per llegir les coordenades del rectangle
    val filaSuperior: Int = sc.nextInt() //Fila del cantó superior esquerra (f1)
    val columnaEsquerra: Int = sc.nextInt() //Columna del cantó superior esquerra (c1)
    val filaInferior: Int = sc.nextInt() //Fila del cantó inferior dret (f2)
    val columnaDreta: Int = sc.nextInt() //Columna del cantó inferior dret (c2)

    //Bucle per dibuixar el rectangle dins la matriu
    for (fila in filaSuperior..filaInferior) {
        for (columna in columnaEsquerra..columnaDreta) {
            matriu[fila][columna] = "X"
        }
    }

    //Bucle per imprimir la matriu resultant amb un espai
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {
            print("${matriu[fila][columna]} ")
    }

        println() //Salta de línia
    }

    sc.close()
}

