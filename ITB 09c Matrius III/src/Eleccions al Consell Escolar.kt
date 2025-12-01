import java.util.Scanner

/*L’excelent programador, superb professor i millor persona Gregorio deixa el consell escolar, i vol amanyar les votacions per a que no li torni a tocar. Fes un software per a ajudar a marcar vots en les eleccions al consell escolar del Institut

Entrada
Cada cas sera un sol nombre del tamany de la casella de vots

Sortida
Per cada cas s’haurà de tornar una matriu quadrada del tamany marcat, amb les vores i les dues diagonals amb X. La resta de caselles sera .*/

fun main() {

    //Valors per introduír el tamany de la casella de vots
    val sc : Scanner = Scanner(System.`in`)
    val tamany : Int = sc.nextInt()
    //Valor per crear la matriu buida
    val matriu = MutableList(tamany) { MutableList(tamany) { 0 } }

    //Bucle per comprobar si s'ha de posar X o .
    for (fila in 0 until tamany) {
        for (columna in 0 until tamany) {

            //Condicional per a totes les condicions per possar una X
            if (fila == 0 || //vorera superior
                fila == tamany - 1 || //vorera inferior
                columna == tamany - 1 || //vorera dreta
                columna == 0 || //vorera esquerra
                fila == columna || //diagonal \
                fila + columna == tamany - 1) { // diagonal /
                print("X")
            } else {
                print(".")
            }
        }
        println() //Salt de línia després de cada fila
    }
    sc.close()
}
