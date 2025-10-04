fun main() {
    //#3
    var level = 0
    println("Добро пожаловать в Подземелье!")
    while (level < 5) {
        println("\n Вы на уровне $level.")
        println("Выберите действие: 1 - Вперед, 2 - Осмотреться, 0 - Сдаться")
        val input = readln()
        when (input) {
            "1" -> {
                level++
                println("Вы переходите на уровень $level")
            }

            "2" -> {
                println("Вы осматриваетесь. Тут ничего интересного.")
                continue
            }

            "0" -> {
                println("Вы сдались. Игра окончена.")
                break
            }

            else -> {
                println("Нееврный ввод. Попробуйте снова.")
                continue
            }
        }
        if (level == 5)
            println("Поздравляем! Вы выбрались из подземелья!")
    }
    //#4
    var number: Int
    do {
        print("Введите число больше 10: ")
        number = readln().toInt()
    } while (number <= 10)
    println("Спасибо! Вы ввели $number")
    var password: String?
    do {
        print("Введите пароль: ")
        password = readln()
    } while (password != "qwerty")
    println("Доступ разрешен!")
    //#5
    for (i in 1..5){
        println("Шаг $i")
    }
    val fruits = listOf("apple", "banana", "cherry")
    for (fruit in fruits) {
        println("Фрукт: $fruit")
    }
    //#6
    val sentence = "Kotlin is awesome"
    val words = sentence.split(" ")
    println(words)
    val data = "apple,banana,orange"
    val fruit1 = data.split(",")
    for (fruit in fruit1) {
        println(fruit)
    }
    val messy = "word1,word2;word3|word4"
    val parts = messy.split(",", ";", "|")
    println(parts)
    val fullname = "Иванов Иван"
    val part = fullname.split(" ")
    val lastName = part[0]
    val firstName = part[1]
    println("Фамилия: $lastName, Имя: $firstName")
    print("Введите числа через пробел: ")
    val input = readln()
    val numb = input.split(" ")
    var sum = 0
    for (number in numb){
        sum+=number.toInt()
    }
    println("Сумма чисел: $sum")
}