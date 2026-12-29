object MatchingBrackets {
    const val LBRACKET: Char = '['
    const val RBRACKET: Char = ']'
    const val LBRACE: Char = '{'
    const val RBRACE: Char = '}'
    const val LPAREN: Char = '('
    const val RPAREN: Char = ')'

    fun isValid(input: String): Boolean {
        val stripped: Array<Char> = stripper(input)
        if (stripped.size == 1 || stripped.size % 2 != 0) return false
        var left = 0
        var right = stripped.lastIndex
        while (left < right) {
            val leftChar: Char = stripped[left]
            when (leftChar) {
                LBRACKET -> {
                    if (stripped[left + 1] == RBRACKET) left += 2
                    else if (stripped[right] == RBRACKET) {
                        right--
                        left++
                    } else return false
                }
                LBRACE -> {
                    if (stripped[left + 1] == RBRACE) left += 2
                    else if (stripped[right] == RBRACE) {
                        right--
                        left++
                    } else return false
                }
                LPAREN -> {
                    if (stripped[left + 1] == RPAREN) left += 2
                    else if (stripped[right] == RPAREN) {
                        right--
                        left++
                    } else return false
                }
                else -> return false
            }
        }
        return true
    }

    fun stripper(input: String): Array<Char> {
        val result = mutableListOf<Char>()
        for (c: Char in input) {
            when (c) {
                LBRACKET, RBRACKET, LPAREN, RPAREN, LBRACE, RBRACE -> result.addLast(c)
            }
        }
        return result.toTypedArray()
    }
}
