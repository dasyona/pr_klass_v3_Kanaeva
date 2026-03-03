class Trees(
    val name: String,
    val age: Int,
    val height: Double
) {

    fun calculateVolume(): Double {
        return height * age * 0.8 //примерно наверное
    }
    fun calculateGaz(): Double {
        return when {
            age < 10 -> height * 1.5
            age < 30  -> height * 4.0
            else -> height * 6.8
        }
    }
    fun printInfo() {

        println("""
            информация:
            название: $name
            Возраст: $age
            Высота: ${"%.2f".format(height)} m
            Обьем: ${"%.2f".format(calculateVolume())}
            поглощение газа: ${"%.2f".format(calculateGaz())}
            ----------------------------------------------
        """.trimIndent())
    }
}

fun main() {
    println("Деревья в парке Маяковского")
    println("сколько деревьев добавить?")
    val treeCount = readln()!!.toInt()
    val trees = arrayOfNulls<Trees> (treeCount)

    for (i in 0 until treeCount)
    {
        println("введите данные дерева  ${i+1}")
        print ("Введи название дерева: ")
        val name = readln()

        var age: Int
        do {
            println("введите возраст дерева в годах: ")
            age = readln()!!.toIntOrNull() ?: -1
            if (age <= 0) println("ошибка!")

        } while (age <= 0)

        var height: Double
        do {
            println("введите высоту")
            height = readln()!!.toDoubleOrNull() ?: -1.0
            if (height <= 0) println("ошибка!")
        } while (height <= 0)

        trees[i] = Trees(name,age,height)
    }
    for ((index, tree) in trees.withIndex())
    {
        println("дерево ${index + 1}: ")
        tree?.printInfo()
    }
}
