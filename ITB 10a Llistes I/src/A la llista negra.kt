import java.util.Scanner

/*L'Albert és un noi molt aficionat als videojocs. A vegades, no es pot contenir i acaba jugant quan hi ha classe online. Com que és un noi orgullós, no desactiva la "Game Ativity" al Discord, ja que confia en que ningú es dona compte. El Marc, però, sol fixar-se en el que juguen els seus alumnes, però no l'importa si juguen o no, el que sí que fa és jutjar, com aquesta pàgina et jutja a tú. Si et pilla jugant algo que no accepta durant la classe, et posa a la Shitlist. Fes un programa per simular la ocasional vigilància del Marc per saber quin nivell de Shitlist li cauria a l'Albert a un dia qualsevol.

Entrada
La primera línea serà un nombre que diu quants casos de prova hi ha. Cada cas constarà de tres línies. A la primera, passarem la llista del que fa l'Albert a cada hora de de classe (6 hores, de 15 a 21), ja sigui el joc al que juga, o fer Eclipse. Després, direm un nombre N que representarà el nombre de cops que el Marc s'hi fixa en el que fa, seguit de N nombres, que seran les hores en les que mira (de 15 a 20). Si en algun dels moments de vigilància del Marc, enxampa a l'Albert fent algo que no sigui Eclipse, el jutjarà. Si no està jugant a "HollowKnight", "DarkSouls" o "Zelda" li otorgarà un nivell de Shitlist. Si a més està jugant al "LoL", seran 2 nivells.

Sortida
La sortida serà el nivell de Shitlist de l'Albert, en el format: ["Nivell de Shitlist: "+nivellShitlist].*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc = Scanner(System.`in`)
    val casos = sc.nextInt()
    sc.nextLine() //Nateja la linia

    //Bucle per repetir el nombre de casos
    repeat(casos) {

        //Valor per llegeir el que fa l'Albert a cada hora
        val activitats = sc.nextLine().split(" ")

        //Valor per llegir quants cops el Marc mira
        val copsQueMira = sc.nextInt()

        //Llista d’hores on el Marc mira
        val horesQueMira = mutableListOf<Int>()
        repeat(copsQueMira) {
            horesQueMira.add(sc.nextInt())
        }
        sc.nextLine() //Nateja el salt

        //Variable per guardar el nivell de shitlist
        var nivellShitList = 0

        //Bucle per comprovar què fa l’Albert en cada hora on el Marc mira
        for (hora in horesQueMira) {
            val activitat = activitats[hora - 15]//Cal restar 15 perquè l'índex 0 de la llista correspon a les 15h
            //Condicional per augmentar el nivell de shitlist segons el que estigui fent
            if (activitat != "Eclipse") {
                if (activitat == "LoL") {
                    nivellShitList += 2
                } else if (activitat !in listOf("HollowKnight", "DarkSouls", "Zelda")) {
                    nivellShitList += 1
                }
            }
        }

        //Imprimeix per pantalla el nivell de la llista
        println("Nivell de Shitlist: $nivellShitList")
    }

    sc.close()
}