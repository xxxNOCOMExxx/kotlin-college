enum class CellState(val symbol: Char) {
    EMPTY('.'), SHIP('#'), HIT('X'), MISS('o'), SUNK('X');
    fun toChar(): Char = symbol
}