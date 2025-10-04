import kotlin.random.Random
fun main() {
    //#7
    print("Введите первое число, знак операции и второе число через пробел: ")
    val input = readln().split(" ")
    val symbol = input[1]
    val firstNumber = input[0].toDouble()
    val secondNumber = input[2].toDouble()
    var result = 0.0
    when (symbol){
        "/" -> result = firstNumber / secondNumber
        "*" -> result = firstNumber * secondNumber
        "+" -> result = firstNumber + secondNumber
        "-" -> result = firstNumber - secondNumber
        else -> println("Некорректный ввод")
    }
    println("$firstNumber $symbol $secondNumber = $result")
    //#8
    println(Random.nextInt())
    println(Random.nextLong())
    println(Random.nextFloat())
    println(Random.nextDouble())
    Random.nextInt(100)
    Random.nextInt(1,100)
    Random.nextLong(100)
    Random.nextLong(1,100)
    Random.nextDouble(5.0)
    Random.nextDouble(0.0,5.0)
    val target = Random.nextInt(1,100)
    println("Угадай число от 1 до 100")
    while (true){
        print("Введи число: ")
        val input1 = readln().toInt()
        when {
            input1 < target -> println("Загадачное число больше.")
            input1 > target -> println("Загадачное число меньше.")
            else -> {
                println("Поздравляю! Ты угадал число: $target")
                break
            }
        }
    }
    val dice1 = Random.nextInt(1,7)
    val dice2 = Random.nextInt(1,7)
    val sum = dice1 + dice2
    println("Первый кубик: $dice1")
    println("Второй кубик: $dice2")
    println("Сумма: $sum")
    val n1 = Random.nextDouble(0.0,10.0)
    val n2 = Random.nextDouble(0.0,10.0)
    val n3 = Random.nextDouble(0.0,10.0)
    println("Числа: $n1, $n2, $n3")
    println("Среднее: ${(n1+n2+n3)/3}")
}