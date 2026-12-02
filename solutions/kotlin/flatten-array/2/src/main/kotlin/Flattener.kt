object Flattener {
    fun flatten(source: Collection<Any?>): List<Any> {
        tailrec fun go(stack: List<Any?>, acc: List<Any>): List<Any> {
            if (stack.isEmpty()) return acc
            val head = stack.first()
            val rest = stack.drop(1)
            return when (head) {
                // Splice the nested list's contents in front of the remaining work
                is List<*> -> go(head + rest, acc)
                // Ignore nulls
                null -> go(rest, acc)
                // Plain element: move it to the accumulator
                else -> go(rest, acc + head)
            }
        }
        return go(source.toList(), emptyList())
    }
}
