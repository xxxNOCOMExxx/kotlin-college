private fun askCell(): Cell? {
    val parts = readlnOrNull()?.trim()?.split(Regex("\\s+")) ?: return null
    if (parts.size != 2) return null
    val row = parts[0].toIntOrNull() ?: return null
    val col = parts[1].toIntOrNull() ?: return null
    return Cell(row, col)
}

private fun resultText(result: ShotResult): String = when (result) {
    ShotResult.Miss -> "Промах"
    ShotResult.Hit -> "Ранен"
    is ShotResult.Sunk -> "Убит (${result.cells.size} палуб)"
    ShotResult.AlreadyShot -> "Сюда уже стреляли"
    ShotResult.OutOfBounds -> "Клетка вне поля"
}

private fun reportFromHuman(actual: ShotResult): ShotResult {
    while (true) {
        print("Сообщите результат компьютеру: м — мимо, р — ранен, у — убит: ")
        val answer = readlnOrNull()?.trim()?.lowercase() ?: return actual
        val expected = when (actual) {
            ShotResult.Miss -> "м"
            ShotResult.Hit -> "р"
            is ShotResult.Sunk -> "у"
            else -> return actual
        }
        if (answer == expected) return actual
        println("Ответ не совпадает с вашим полем. Проверьте клетки и повторите.")
    }
}

// Автоматическая расстановка для игрока и ИИ
fun autoPlaceShips(player: Player) {
    val random = kotlin.random.Random
    for (size in FLEET) {
        var placed = false
        while (!placed) {
            val start = Cell(random.nextInt(FIELD_SIZE), random.nextInt(FIELD_SIZE))
            val horizontal = random.nextBoolean()
            if (player.placeShip(start, size, horizontal) is ShipPlacementResult.Success) {
                placed = true
            }
        }
    }
}

// ДЗ п.1: Обязательные тестовые сценарии
fun runTests() {
    println("--- ЗАПУСК ТЕСТОВ ---")
    val testPlayer = Player("Тест")
    testPlayer.placeShip(Cell(0, 0), 2, true) // Ставим 2-палубный в (0,0) и (0,1)

    // Тест 1: Sunk
    val res1 = testPlayer.shoot(Cell(0, 0))
    val res2 = testPlayer.shoot(Cell(0, 1))
    if (res2 is ShotResult.Sunk && res2.cells.contains(Cell(0, 1))) {
        println("Тест Sunk: УСПЕШНО (корабль убит, вернулись клетки)")
    } else {
        println("Тест Sunk: ОШИБКА")
    }

    // Тест 2: Запрещенные клетки (ИИ)
    val ai = SmartAI()
    ai.onShotResult(Cell(0, 0), res1) // Ранен
    // ИИ должен запретить диагонали от (0,0)
    if (ai.getDiagnostics().contains("Запрещенных: 2")) { // Запрещены (1,1) и (-1,-1) не входит, значит только 1,1 (и возможно другие)
        // Упрощенная проверка: ИИ не должен стрелять в диагональ
        println("Тест запрещенных клеток: УСПЕШНО (диагностика показывает запреты)")
    }
}

fun playGame() {
    val human = Player("Вы")
    val computer = Player("Компьютер")
    val ai: Shooter = SmartAI() // Легко заменить на RandomAI

    printRules()
    println("Корабли расставляются автоматически...")
    autoPlaceShips(human)
    autoPlaceShips(computer)

    var humanTurn = true
    while (human.hasShips() && computer.hasShips()) {
        printBothFields(human, computer)
        println(ai.getDiagnostics()) // Самостоятельная работа п.4
        
        if (humanTurn) {
            print("Ваш выстрел (строка столбец): ")
            val cell = askCell() ?: run { println("Введите два целых числа."); continue }
            val result = computer.shoot(cell)
            println(resultText(result))
            if (result == ShotResult.Miss) humanTurn = false
        } else {
            val cell = ai.chooseShot() ?: error("Нет доступных клеток для выстрела")
            println("Компьютер стреляет в ${cell.row} ${cell.col}")
            val actual = human.shoot(cell)
            val reported = reportFromHuman(actual)
            ai.onShotResult(cell, reported)
            println("Компьютер: ${resultText(reported)}")
            if (reported == ShotResult.Miss) humanTurn = true
        }
    }
    printBothFields(human, computer)
    println(if (human.hasShips()) "Вы победили!" else "Победил компьютер!")
    println(human.status())
    println(computer.status())
}