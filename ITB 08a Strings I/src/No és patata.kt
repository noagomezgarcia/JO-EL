import java.util.Scanner

/*La Patata s’ha proclamat guanyadora en el certamen internacional de “què dir a les fotos”, i milions de fans de les patates han enviat patates als organitzadors.
No obstant, no tot el que han enviat son patates. Fes un software que ajuda a identificar-ho

Entrada
La primera línia indica els casos de prova a considerar Cada cas compta amb 1 linea.

Sortida
Per cada cas de prova caldrà respondre: “Es Patata” si el que ha entrat es una patata i “No es Patata” si no ho és S'ha d'escriure exactament així, compte amb les majúscules.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()
    sc.nextLine() //Netejaem el salt de línia

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr la paraula
        val paraula : String = sc.nextLine().lowercase()

        //Condicional per veure si la paraula és patata i imprimir el resultat adecuat
        if (paraula == "patata") {
            println("Es Patata")
        } else {
            println("No es Patata")
        }
    }

    sc.close()

}