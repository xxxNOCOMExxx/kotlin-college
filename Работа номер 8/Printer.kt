// Самостоятельная работа п.3: измененные цвета
private const val RESET = "\u001B[0m"
private const val BLUE = "\u001B[46;30m"   // Промах: голубой фон, черный текст
private const val RED = "\u001B[41;93m"    // Ранен: красный фон, желтый текст
private const val ORANGE = "\u001B[48;5;214;30m" // Убит: оранжевый фон, черный текст

private fun painted(state: CellState): String {
    val style = when (state) {
        CellState.MISS -> BLUE
        CellState.HIT -> RED
        CellState.SUNK -> ORANGE
        else -> ""
    }
    return if (style.isEmpty()) " ${state.symbol} " else "$style ${state.symbol} $RESET"
}

// ДЗ п.2: Вывод двух полей на одной горизонтали
fun printBothFields(player: Player, enemy: Player) {
    println("=== ВАШЕ ПОЛЕ ==================== ПОЛЕ КОМПЬЮТЕРА ===")
    
    // Шапка с цифрами
    val header = "    " + (0 until FIELD_SIZE).joinToString("") { " $it " }
    println("$header        $header")
    
    for (r in 0 until FIELD_SIZE) {
        // Строка левого поля (игрока)
        val leftRow = StringBuilder("$r  ")
        for (c in 0 until FIELD_SIZE) {
            leftRow.append(painted(player.stateAt(Cell(r, c))))
        }
        
        // Строка правого поля (компьютера, скрываем корабли)
        val rightRow = StringBuilder("$r  ")
        for (c in 0 until FIELD_SIZE) {
            val state = enemy.stateAt(Cell(r, c))
            rightRow.append(painted(if (state == CellState.SHIP) CellState.EMPTY else state))
        }
        
        // Печатаем их в одну строку
        println("$leftRow        $rightRow")
    }
}

fun printRules() {
    println("МОРСКОЙ БОЙ — поле ${FIELD_SIZE}x$FIELD_SIZE")
    println("Корабли: $FLEET. Не касается даже углами.")
    println("Выстрел: строка столбец, например 3 5.")
}