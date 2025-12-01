import java.util.Scanner

/*Havien passat més de 35 anys des que va acabar l’antiga EGB (Educació General Bàsica), però no importava.
Semblava que fos ahir. L’alumnat del Colegio Nacional Prim es tornava a reunir per saber de la seva vida.
Era una d’aquelles coses que val la pena viure. Per mantenir l’esperit i il·lusió entre tots aquells nens i nenes que rondaven la cinquantena,
Celia, una de les alumnes més actives, va fer una proposta que a tothom li va semblar be: compraria un número de la loteria de la Grossa i el jugaríem entre tots.
Be, aquesta era la idea, i la van fer, però no tothom tenia interès en participar o be ho volien fer en quantitats diferents.
Van buscar un número especial per ells i Celia va comprar tota la quantitat possible d’aquest número. Després, va obrir una llista de peticions,
on cada company podia demanar un import que després li abonaria. No estava clar si podria satisfer totes les peticions o si al final seria ella qui s’hauria de quedar el sobrant no assignat.

Entrada
La primera línia indica els casos de prova a considerar Cada cas de prova consta de dues línies.
La segona línia indica l’import que Celia va comprar del número a jugar, i serà un número enter entre 0 i 999999.

La tercera línia conté totes les peticions dels companys. Seran números enters entre 0 i 999999. Quan es detecta un 0 vol dir que ja no hi ha cap sol·licitud més per aquell cas de prova. Com a màxim tindrà 100 sol·licituds

Sortida
Celia no té en compte l’ordre d’arribada de les sol·licituds. La seva intenció és satisfer quantes més sol·licituds, millor.
Això sí, una sol·licitud no es pot quedar a mitjes ... o s’accepta completament, o es rebutja. Per cada cas de prova, caldrà respondre:
Una sola línia amb un valor que indicarà el número de sol·licituds acceptades (el zero no compta.)*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc: Scanner = Scanner(System.`in`)
    val casos: Int = sc.nextInt()

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Variable per declarar l'import
        val import : Int = sc.nextInt()
        //Array amb un tamany máxim de 100 solicituds
        val solicituts = IntArray(100)
        //Variable amb la quantitat de solicituds, que inicialment serà 0
        var quantitatSolicituts : Int = 0
        //Variable amb la petició
        var peticio : Int = sc.nextInt()

        //Bucle que per que mentre la posició sigui diferent a 0
        while (peticio != 0) {
            solicituts[quantitatSolicituts] = peticio
            quantitatSolicituts++
            peticio = sc.nextInt()
        }

        //Variable per ordenar les sol·licituds de menor a major per maximitzar el nombre d'acceptades
        val solicitutsOrdenades = solicituts.sliceArray(0 until quantitatSolicituts).sortedArray()

        //Variables per actualitzar les peticions acceptades i la quantitat utilitzada
        var acceptades : Int = 0
        var utilitzat : Int = 0

        //Bucle que comprova les sol·licituds ordenades
        for (i in solicitutsOrdenades.indices) {
            if (utilitzat + solicitutsOrdenades[i] <= import) {
                utilitzat += solicitutsOrdenades[i]
                acceptades++
            }
        }

        //Imprimeix per pantalla el nombre de sol·licituds acceptades
        println(acceptades)
    }

    sc.close()

}