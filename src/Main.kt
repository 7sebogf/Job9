import kotlin.system.exitProcess

fun main() {
    val pizzaPeter = PizzaPeter(
        neapolitanPizzaPrice = 175.0,
        romanPizzaPrice = 241.5,
        sicilianPizzaPrice = 167.5,
        tyroleanPizzaPrice = 215.0
    )

    val pizzaMoscow = PizzaMoscow(
        neapolitanPizzaPrice = 215.0,
        romanPizzaPrice = 250.5,
        sicilianPizzaPrice = 180.5,
        tyroleanPizzaPrice = 240.0
    )

    val pizzaKazan = PizzaKazan(
        neapolitanPizzaPrice = 190.0,
        romanPizzaPrice = 230.0,
        sicilianPizzaPrice = 170.0,
        tyroleanPizzaPrice = 220.0
    )

    while (true) {
        println("\n=== СЕТЬ ПИЦЦЕРИЙ ===")
        println("1. Сделать заказ")
        println("2. Показать статистику")
        println("3. Выйти")
        print("Выберите действие: ")

        when (readln()) {
            "1" -> makeOrder(pizzaPeter, pizzaMoscow, pizzaKazan)
            "2" -> showStatistics(pizzaPeter, pizzaMoscow, pizzaKazan)
            "3" -> {
                println("До свидания!")
                exitProcess(0)
            }
            else -> println("Неверный выбор")
        }
    }
}

fun makeOrder(pizzaPeter: PizzaPeter, pizzaMoscow: PizzaMoscow, pizzaKazan: PizzaKazan) {
    println("\nДобрый день! Выберите город")
    println("1. Москва\n2. Санкт-Петербург\n3. Казань")

    val city = when (readln()) {
        "1" -> pizzaMoscow
        "2" -> pizzaPeter
        "3" -> pizzaKazan
        else -> {
            println("Ошибка выбора города")
            return
        }
    }

    println("Выберите пиццу:")
    println("1. Неаполитанская\n2. Римская\n3. Сицилийская\n4. Тирольская")

    when (readln()) {
        "1" -> city.neapolitanPizzaSale()
        "2" -> city.romanPizzaSale()
        "3" -> city.sicilianPizzaSale()
        "4" -> city.tyroleanPizzaSale()
        else -> println("Ошибка выбора пиццы")
    }
}

fun showStatistics(pizzaPeter: PizzaPeter, pizzaMoscow: PizzaMoscow, pizzaKazan: PizzaKazan) {
    println("\n=== ОБЩАЯ СТАТИСТИКА ===")
    pizzaMoscow.showStatistics()
    println()
    pizzaPeter.showStatistics()
    println()
    pizzaKazan.showStatistics()
}