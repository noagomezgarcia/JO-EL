import java.util.Scanner

/*Donada una matriu i la seva mida, donarem la matriu transposada. La matriu transposada es aquella a on les files es converteixen en columnes i les columnes en files

Entrada
Per cada cas, primer es dirà les dimensions f i c, seguides per f files de c nombres

Sortida
per cada cas haureu de tornar la matriu transposada, que evidentment serà de c files i f columnes, amb els nombres separats per un espai.

Poseu una lina buida entre matrius. (les linies buides no hi son a les entrades, només es perque ho vegueu mes clar l’exemple)*/

fun main() {

    //Valors per introduïr el tamany de la matriu
    val sc: Scanner = Scanner(System.`in`)
    val files: Int = sc.nextInt()
    val columnes: Int = sc.nextInt()

    //Valor per crear la matriu buida
    val matriu = MutableList(files) { MutableList(columnes) { "" } }

    //Bucle per llegir els valors de la matriu
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {
            matriu[fila][columna] = sc.next()
        }
    }

    //Bucle per imprimir la matriu transposada
    for (fila in 0 until columnes) {
        for (columna in 0 until files) {
            print("${matriu[columna][fila]}")
            if (columna != files - 1) print(" ") //Evitem espai extra al final
        }
        println() //Saltem de línia després de cada fila
    }
    println() //Línia buida per separar matrius

    sc.close()
}
