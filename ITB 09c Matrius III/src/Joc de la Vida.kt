import java.util.Scanner

/*El Joc de la Vida és un autòmata cel·lular dissenyat pel matemàtic britànic John Horton Conway al 1970

És un joc de zero jugadors, el que vol dir que la seva evolució està determinada pel seu estat inicial i no necessita cap entrada de dades posterior.
El tauler de joc és espai bidimensional rectangular, dividit en caselles (cèl·lules).
Cada casella te fins a 8 caselles veïnes, les que estan al seu voltant. Les cèl·lules tenen dos estats: vives o mortes.
Es tracta d’anar evolucionant el tauler de joc en base a unes regles, que marcaran si les caselles estan vives o mortes.
L’estat d’una casella evoluciona, d’una generació per la següent, sempre en funció de l’estat inicial de la matriu.

Regles:
- Una casella morta amb exactament 2 ó 3 caselles veïnes “neix”.
- Una casella viva amb 2 ó 3 caselles veïnes segueix viva, altrament mor o roman morta.
*/

fun main() {

    //Valors per introduïr el tamany de la matriu
    val sc = Scanner(System.`in`)
    val files: Int = sc.nextInt()
    val columnes: Int = sc.nextInt()

    //Matriu inicial amb l’estat actual del tauler (0 = morta 1 = viva)
    val matriu = MutableList(files) { MutableList(columnes) { 0 } }

    //Bucle per llegir els valors de la matriu
    for (fila in 0 until files) {
        val linia = sc.next()
        for (columna in 0 until columnes) {
            matriu[fila][columna] = linia[columna].toString().toInt()
        }
    }

    //Nova matriu on guardarem l’estat de la següent generació
    val novaMatriu = MutableList(files) { MutableList(columnes) { 0 } }

    //Bucle per recórrer cada casella de la matriu
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {

            //Comptador per calcular quantes cèl·lules veïnes estan vives
            var veinsVius = 0

            //Bucle per comprovar totes les posicions veïnes (fins a 8)
            for (df in -1..1) { //df = desplaçament fila (-1, 0, 1)
                for (dc in -1..1) { //dc = desplaçament columna (-1, 0, 1)

                    //Saltem la casella actual, o sigui la pròpia
                    if (df == 0 && dc == 0) continue

                    val novaFila = fila + df
                    val novaColumna = columna + dc

                    //Condicionals que comproven que la casella veïna estigui dins dels límits de la matriu
                    if (novaFila in 0 until files && novaColumna in 0 until columnes) {
                        if (matriu[novaFila][novaColumna] == 1) {
                            veinsVius++
                        }
                    }
                }
            }

            //Condicionals per aplicar les regles del joc
            if (matriu[fila][columna] == 1) {
                //Si està viva, només segueix viva amb 2 o 3 veïns vius
                if (veinsVius == 2 || veinsVius == 3) {
                    novaMatriu[fila][columna] = 1
                } else {
                    novaMatriu[fila][columna] = 0 //Mor per soledat o superpoblació
                }
            } else {
                //Si està morta, neix si té exactament 2 o 3 veïns vius
                if (veinsVius == 2 || veinsVius == 3) {
                    novaMatriu[fila][columna] = 1
                } else {
                    novaMatriu[fila][columna] = 0 //Segueix morta
                }
            }
        }
    }

    //Imprimeix la nova generació
    for (fila in 0 until files) {
        for (columna in 0 until columnes) {
            print(novaMatriu[fila][columna])
        }
        println() //Salt de linia
    }

    sc.close()
}
