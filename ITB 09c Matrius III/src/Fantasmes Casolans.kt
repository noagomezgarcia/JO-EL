import java.util.Scanner

/*Un es podria pensar que els fantasmes de pacman només volen sortir de la seva àrea al centre del taulell per a menjar-se a pacman. Res més allunyat de la veritat, els fantasmes són casolans i tan sols volen estar caminant dintre de la casa comuna. No obstant, a vegades al estar tots a casa es bloquejen entre ells, i un fantasma bloquejat pot dur a conseqüències funestes...

Entrada
La primera línia indica els casos de prova a considerar. Cada cas de prova consta de dues línies.

La primera té tres nombres, l’altura i amplada de la casa, f,c, que sempre seràn com a mínim 3, i el nombre de fantasmes que hi ha k, que sempre serà 1 o més.
La segona linea tindrà la posició dels k fantasmes, expressades en coordenades x, y. Per tant, la longitud de la segona linea sera k*2 (cada fantasma tindra una x i una y). El primer fantasma de la línia serà el fantasma blau, que serà el que controlarem.
Pensa que la línia de fora de la casa es una pared, així que una casa de 4x4 ([0..3][0..3]) tindrà només 4 caselles habitables (que seran: (1,1), (1,2), (2,1), (2,2)) . Les coordenades dels fantasmes sempre estaran dintre de la casa (mai a la paret), i mai hi haurà dos fantasmes a la mateixa casella.

Sortida
Per cada cas de prova caldrà respondre:

Si el fantasma blau no es pot moure (té bloquejades les sortides amunt, avall, esquerra i dreta, per una paret o un altre fantasma) s’escriura “OH NO”
Si el fantasma blau es pot moure (com a mínim no te bloquejada la sortida amunt, avall, esquerra o dreta) s’escriura “THIS IS FINE”*/

fun main() {

    val sc = Scanner(System.`in`)

    //Llegim nombre de casos
    val casos = sc.nextInt()

    repeat(casos) {

        //Llegim dimensions de la casa i nombre de fantasmes
        val files = sc.nextInt()
        val columnes = sc.nextInt()
        val k = sc.nextInt()

        //Creem la matriu de la casa (0 = lliure, 1 = ocupada per fantasma)
        val casa = MutableList(files) { MutableList(columnes) { 0 } }

        //Bucle per omplir les parets exteriors
        for (filaActual in 0 until files) {
            casa[filaActual][0] = 1 // 1 representa paret
            casa[filaActual][columnes - 1] = 1 // columnes-1 = última columna
        }

        //Bucle per omplir les parets superior i inferiors
        for (columnaActual in 0 until columnes) {
            casa[0][columnaActual] = 1 // 1 = paret superior
            casa[files - 1][columnaActual] = 1 // files-1 = última fila
        }

        //Valors per lleguir la posició del fantasma blau i el marquem
        val filaFantasmaBlau = sc.nextInt()
        val columnaFantasmaBlau = sc.nextInt()
        casa[filaFantasmaBlau][columnaFantasmaBlau] = 2 // 2 = fantasma blau

        //Valors per llegir les posicions dels altres fantasmes
        for (indexFantasma in 1 until k) {
            val filaFantasma = sc.nextInt()
            val columnaFantasma = sc.nextInt()
            casa[filaFantasma][columnaFantasma] = 2 // 2 = fantasma qualsevol
        }

        //Comprovem si les 4 caselles al voltant del fantasma blau estan bloquejades (0 = casella lliure, 1 = paret, 2 = fantasma)
        val bloquejatAmunt = casa[filaFantasmaBlau - 1][columnaFantasmaBlau] != 0
        val bloquejatAvall = casa[filaFantasmaBlau + 1][columnaFantasmaBlau] != 0
        val bloquejatEsquerra = casa[filaFantasmaBlau][columnaFantasmaBlau - 1] != 0
        val bloquejatDreta = casa[filaFantasmaBlau][columnaFantasmaBlau + 1] != 0

        //Condicioanl per imprimir per pantalla el resultat
        if (bloquejatAmunt && bloquejatAvall && bloquejatEsquerra && bloquejatDreta) {
            println("OH NO")
        } else {
            println("THIS IS FINE")
        }
    }
    sc.close()
}
