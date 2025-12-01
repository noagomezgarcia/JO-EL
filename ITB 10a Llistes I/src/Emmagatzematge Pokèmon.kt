import java.util.Scanner

/*Alecs té dues aficions. Queixar-se i col·leccionar Pokèmon. No obstant, la seva col·lecció es tan gran que s’ha quedat sense espai al Banc Pokèmon. Per això, farà una neteja de tots els seus Pokèmon. Vol quedar-se amb només un Pokèmon de cada tipus (és a dir, no en vol de repetits), però vol quedar-se amb el que sigui de més nivell. Els Pokèmon tenen dues dades per a identificar-se. El seu nom a la Pokèdex, un nombre que va del 1 al 700, i el seu nivell, que va del 1 al 100. L’objectiu es comparar els Pokèmon i quedar-se amb el de més nivell, per tal de que no quedin de repetits

Entrada
L’entrada comença amb dos nombres, A i B, indicant A el nombre de casos i B el tamany del Banc Pokèmon. Cada cas de prova consta de dues linies, amb tants digits com el tamany del banc. La primera linea tindrà una llista amb tots els Pokèmon al banc. La segona serà del nivell dels Pokèmon de la primera llista. Les dues llistes tindràn el mateix tamany. No hi hauràn dos Pokèmon amb el mateix nombre de Pokèdex que tinguin el mateix nivell. Tots els Pokèmon tenen un nombre i nivell vàlids. Per tant, cada cas tindrà B*2 nombres.

Sortida
El programa haurà de donar una linea de sortida, amb tots els Pokèmon (mostrant el seu nombre a la Pokèdex) que s’han quedat al banc, separats per un espai, amb un espai al final. És molt important que els Pokèmon han d’estar en el ordre en que estaven a l’entrada, sent eliminats els de nivell més baix’.*/

fun main() {

    //Valors per introduïr el nombre de casos
    val sc = Scanner(System.`in`)
    val casos = sc.nextInt()
    //Valor per introduír el tamany del banc
    val tamanyBanc = sc.nextInt()
    sc.nextLine() //Natejem el salt de linia

    //Bucle per repetir el nombre de casos
    repeat(casos) {
        //Valor per crear la llista dels pokemons
        val llistaPokemons = MutableList(tamanyBanc) { sc.nextInt() }
        //Valor per crear la llista amb els nivells dels pokemons
        val llistaNivells = MutableList(tamanyBanc) { sc.nextInt() }

        //Llistes per guardar els pokémons seleccionats i els seus nivells, inicialment buides
        val pokemonsSeleccionats = mutableListOf<Int>()
        val nivellsSeleccionats = mutableListOf<Int>()

        //Bucle per comprovar cada Pokémon
        for (posicioActual in 0 until tamanyBanc) {
            val pokemonActual = llistaPokemons[posicioActual]
            val nivellActual = llistaNivells[posicioActual]

            //Condicional per comprovar si el pokemon ja s'ha afegit abans
            if (pokemonsSeleccionats.contains(pokemonActual)) {
                //Mirem la posició on estava guardat
                val posicioExist = pokemonsSeleccionats.indexOf(pokemonActual)
                val nivellExist = nivellsSeleccionats[posicioExist]

                //Condicional per que si el pokemon actual té un nivell més alt, el substituïm
                if (nivellActual > nivellExist) {
                    //Eliminem el vell i afegim el nou al final (ordre d’entrada)
                    pokemonsSeleccionats.removeAt(posicioExist)
                    nivellsSeleccionats.removeAt(posicioExist)
                    pokemonsSeleccionats.add(pokemonActual)
                    nivellsSeleccionats.add(nivellActual)
                }
            } else { //Si no hi era l’afegim a la llista de seleccionats per primer cop
                pokemonsSeleccionats.add(pokemonActual)
                nivellsSeleccionats.add(nivellActual)
            }
        }

        //Imprimim els pokemons finals mantenint l’ordre original
        for (pokemon in pokemonsSeleccionats) {
            print("$pokemon ")
        }
        println() //Salt de linia
    }
    sc.close()
}