// 1. Метод замены элементов
fun <T> swapElements(array: Array<T>, index1: Int, index2: Int) {
    val temp = array[index1]
    array[index1] = array[index2]
    array[index2] = temp
}

// 2. Класс Box
class Box<T, U, V>(val item1: T, val item2: U, val item3: V)

// 3. Проверка строки
fun checkStringForNumbers(input: String) {
    if (input.any { it.isDigit() }) {
        throw IllegalArgumentException("Строка не должна содержать число!")
    }
    println("Строка корректна: $input")
}

fun main() {
    // Тест 1
    println("=== Тест замены элементов ===")
    val array = arrayOf("A", "B", "C", "D")
    println("До: ${array.joinToString()}")
    swapElements(array, 0, 3)
    println("После: ${array.joinToString()}")

    // Тест 2
    println("\n=== Тест коробок ===")
    val box1 = Box("Text", 10, 5.5f)
    val box2 = Box("Hello", 20, 3.2f)
    val box3 = Box("World", 15, 7.8f)

    var sum = 0.0
    listOf(box1, box2, box3).forEach { box ->
        sum += (box.item2 as? Number)?.toDouble() ?: 0.0
        sum += (box.item3 as? Number)?.toDouble() ?: 0.0
    }
    println("Сумма всех чисел: $sum")

    // Тест 3
    println("\n=== Тест проверки строки ===")
    try {
        print("Введите строку: ")
        val input = readLine() ?: ""
        checkStringForNumbers(input)
    } catch (e: IllegalArgumentException) {
        println(e.message)
    }
}