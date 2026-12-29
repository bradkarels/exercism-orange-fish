object Pangram {

    fun isPangram(input: String): Boolean {
        val alphabet: MutableSet<Char> = mutableSetOf('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z')
        for (c in input.lowercase().toCharArray()) {
            if (c.isLetter()) alphabet.remove(c)
            if (alphabet.isEmpty()) return true
        }
        return false
    }
}
