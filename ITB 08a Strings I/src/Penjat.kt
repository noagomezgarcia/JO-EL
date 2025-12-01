import java.util.Scanner

/*En Marc, el vostre professor preferit, està intentant de que li digueu la paraula “acumulador” davant del vostre silenci habitual.
Per això, fa un joc del penjat.

Entrada
La primera línia indica els casos de prova a considerar Cada cas de prova té dues línies. La primera es la paraula que s’ha d’endevinar,
que només contindrà caràcters en minúscules, i la segona serà una sèrie d’intents, en que cada intent es un caràcter separat per un espai.
Mai hi haurà caràcters repetits

Sortida
Per a cada cas de prova hauras de mostrar la paraula descoberta. Les lletres sense descobrir encara vindran marcats amb asteriscos.
Després de la paraula es posarà un espai i el nombre d’errors. Es considera un error quan el caràcter no està en la paraula secreta.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()
    sc.nextLine() //Netejaem el salt de línia

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per introduïr la paraula a endivinar
        val paraula: String = sc.nextLine()
        //Valor per introduïr els intents
        val intents = sc.nextLine().trim().split(" ").filter { it.isNotEmpty() }
        //Variables per inicialitzar els errors i el resultat, que anirem actualitzan
        var errors : Int = 0
        var resultat : String = ""

        //Inicialitzem el resultat amb asteriscs per cada lletra de la paraula
        for (i in paraula.indices) {
            resultat += "*"
        }

        //Bucle per comprovar cada intent
        for (lletra in intents) {

            //Condicional per comprovar si la lletra està dins de la paraula
            if (paraula.contains(lletra)) {
                //Variable per anar posant l'estat de la paraula que anem endevinant
                var paraulaEndevinada = ""

                //Bucle per recorrer totes les posicions de la paraula original
                for (i in paraula.indices) {

                    //Condicional que fa que si la lletra que estem mirant actualment coincideix amb la lletra encertada, l'afegim a la paraula endevinada
                    if (paraula[i].toString() == lletra) {
                        paraulaEndevinada += lletra
                        //Si no, mantenim el resultat que ja hi havia abans
                    } else {
                        paraulaEndevinada += resultat[i]
                    }
                }

                //Actualitzem el resultat amb la paraula endevinada
                resultat = paraulaEndevinada

                //Si no hi és la lletra dins la paraula, sumem un error
            } else {
                errors++
            }
        }

        //Imprimeix per pantalla el resultat de la paraula i els errors
        println("$resultat $errors")
    }

    sc.close()

}
