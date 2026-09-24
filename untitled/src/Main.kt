import kotlin.math.abs

fun main() {
    println("Выберите номер задачи от 1 до 6:")

    when (readlnOrNull()?.trim()) {
        "1" -> task1()
        "2" -> task2()
        "3" -> task3()
        "4" -> task4()
        "5" -> task5()
        "6" -> task6()
        else -> println("Ошибка: необходимо ввести число от 1 до 6.")
    }
}

// Задание 1
fun task1() {
    println("Введите строку:")

    val text = readlnOrNull()
    if (text == null || text.isEmpty()) {
        println("Ошибка: строка не должна быть пустой.")
        return
    }

    val result = StringBuilder()
    var i = 0

    while (i < text.length) {
        val currentChar = text[i]
        var count = 0

        while (i < text.length && text[i] == currentChar) {
            count++
            i++
        }

        result.append(currentChar)

        if (count >= 2) {
            result.append(count)
        }
    }

    println("Результат: $result")
}


fun task2() {
    println("Введите строку:")

    val text = readlnOrNull()

    if (text == null || text.isEmpty()) {
        println("Ошибка: строка не должна быть пустой.")
        return
    }

    val characters = text.groupingBy { it }.eachCount()

    println("Количество различных символов:")

    for ((character, count) in characters.toSortedMap()) {
        println("$character - $count")
    }
}


fun task3() {
    println("Введите натуральное число:")

    val number = readlnOrNull()?.trim()?.toLongOrNull()

    if (number == null || number <= 0) {
        println("Ошибка: необходимо ввести натуральное число больше нуля.")
        return
    }

    println("Двоичная система: ${number.toString(2)}")
}


fun task4() {
    println("Введите два числа и операцию через пробел.")
    println("Формат: ЧИСЛО1 ЧИСЛО2 ОПЕРАЦИЯ")
    println("Доступные операции: +, -, *, /")

    val input = readlnOrNull()?.trim()

    if (input.isNullOrEmpty()) {
        println("Ошибка: ввод не должен быть пустым.")
        return
    }

    val parts = input.split(Regex("\\s+"))

    if (parts.size != 3) {
        println("Ошибка: необходимо ввести ровно два числа и одну операцию.")
        return
    }

    val number1 = parts[0].replace(',', '.').toDoubleOrNull()
    val number2 = parts[1].replace(',', '.').toDoubleOrNull()
    val operation = parts[2]

    if (number1 == null || number2 == null) {
        println("Ошибка: первые два значения должны быть числами.")
        return
    }

    if (operation.length != 1 || operation !in listOf("+", "-", "*", "/")) {
        println("Ошибка: операция должна быть одним символом: +, -, * или /.")
        return
    }

    if (operation == "/" && number2 == 0.0) {
        println("Ошибка: делить на ноль нельзя.")
        return
    }

    val result = when (operation) {
        "+" -> number1 + number2
        "-" -> number1 - number2
        "*" -> number1 * number2
        "/" -> number1 / number2
        else -> return
    }

    println("Результат: $result")
}


fun task5() {
    println("Введите целое число n:")

    val n = readlnOrNull()?.trim()?.toLongOrNull()

    if (n == null) {
        println("Ошибка: n должно быть целым числом.")
        return
    }

    println("Введите целое основание степени x:")

    val x = readlnOrNull()?.trim()?.toLongOrNull()

    if (x == null) {
        println("Ошибка: x должно быть целым числом.")
        return
    }

    var result: Long? = null

    // Любое число в степени 0 равно 1
    if (n == 1L) {
        result = 0L
    } else if (x == 0L) {
        // 0^y равно 0 при y > 0
        if (n == 0L) {
            result = 1L
        }
    } else if (x == 1L) {
        // 1^y всегда равно 1
        result = null
    } else if (x == -1L) {
        if (n == -1L) {
            result = 1L
        }
    } else {
        var power = 1L
        var exponent = 0L

        while (true) {
            if (power == n) {
                result = exponent
                break
            }

            // Проверка переполнения Long
            if (power > Long.MAX_VALUE / abs(x)) {
                break
            }

            power *= x
            exponent++

            if (exponent > 1000) {
                break
            }
        }
    }

    if (result != null) {
        println("Показатель степени y = $result")
    } else {
        println("Целочисленный показатель не существует")
    }
}


fun task6() {
    println("Введите первую цифру от 0 до 9:")

    val first = readlnOrNull()?.trim()?.toIntOrNull()

    if (first == null || first !in 0..9) {
        println("Ошибка: необходимо ввести цифру от 0 до 9.")
        return
    }

    println("Введите вторую цифру от 0 до 9:")

    val second = readlnOrNull()?.trim()?.toIntOrNull()

    if (second == null || second !in 0..9) {
        println("Ошибка: необходимо ввести цифру от 0 до 9.")
        return
    }

    if (first == second) {
        println("Ошибка: цифры должны быть различными.")
        return
    }

    val possibleNumbers = mutableListOf<Int>()

    val number1 = first * 10 + second
    val number2 = second * 10 + first

    if (number1 >= 10 && number1 % 2 != 0) {
        possibleNumbers.add(number1)
    }

    if (number2 >= 10 && number2 % 2 != 0) {
        possibleNumbers.add(number2)
    }

    if (possibleNumbers.isEmpty()) {
        println("Создать нечетное число невозможно")
    } else {
        println("Получившееся нечетное число: ${possibleNumbers.maxOrNull()}")
    }
}
