import java.util.Scanner

/*La setmana que ve es Black Friday, així que en cert centre comercial van a pujar els preus massivament per a poder dir que en el black friday han fet grans rebaixes. Ajuda a redistribuïr el seu magatzem

Entrada
Cada cas de prova comença amb és una linea amb diferents nombres els dos primers son les files i columnes, seguits de files*columnes nombres amb els preus de cada producte. Per últim, es demanarà l’augment de preu (multiplicació) que se li aplicarà a cada producte.

Sortida
Per cada cas s’haurà de donar la matriu amb els nous preus, que seran els preus antics multiplicats per l'augment.*/

fun main() {

    //Valors per introduïr el tamany de la matriu
    val sc: Scanner = Scanner(System.`in`)
    val files: Int = sc.nextInt()
    val columnes: Int = sc.nextInt()

    //Valor per crear la matriu inicial buida de preus
    val matriu = MutableList(files) { MutableList(columnes) { 0 } }

    //Bucle que llegeix els preus de cada producte
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {
            matriu[fila][columna] = sc.nextInt()
        }
    }

    //Valor per llegir l’augment de preu
    val augment: Int = sc.nextInt()

    //Bucle que aplica l’augment a cada preu de la matriu
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {
            matriu[fila][columna] *= augment
        }
    }

    //Bucle que imprimeix la matriu amb els nous preus
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {
            print("${matriu[fila][columna]} ")
        }
        println() //Salt de línia al final de cada fila
    }

    sc.close()
}