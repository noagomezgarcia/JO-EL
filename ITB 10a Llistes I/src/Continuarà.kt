import java.util.Scanner

/*Es vol posar tensió als anuncis de que es farà EL EVENTO es volen posar punts suspensius, perquè els punts suspensius donen tensió. No obstant, el responsable de Marketing, P. Meloni, no sap de signes de puntuació així que els posa al tuntun. Fes un programa que llegeix una frase amb varies paraules i després mitjançant un split la separi en un array de paraules. Un cop fet això concatena punts suspensius “...” a cada paraula si aquesta és més curta que la paraula següent. No afegeixis mai punts a l’última paraula.

Entrada
La primera línia indica els casos de prova a considerar. Per cada cas, hi haurà una sola línia amb una frase formada només per lletres de l'alfabet anglès i espais.

Sortida
Per cada cas de prova caldrà respondre: La mateixa línea amb els punts suspensius corresponents.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()
    sc.nextLine() //Netegem el salt de línia

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per llegir la frase completa
        val frase = sc.nextLine()
        //Valor per separar la frase en paraules amb split
        val paraules = frase.split(" ")

        //Bucle per recorrer cada paraula i comparar-la amb la següent
        for (paraula in paraules.indices) {
            //Condicional per que si no és l’última paraula, la comparem amb la següent
            if (paraula < paraules.size - 1) {
                if (paraules[paraula].length < paraules[paraula + 1].length) {
                    print("${paraules[paraula]}... ")
                } else {
                    print("${paraules[paraula]} ")
                }
            } else {
                //Imrimim l'última paraula que mai porta punts
                print(paraules[paraula])
            }
        }

        println() //Salt de línia
    }

    sc.close()
}