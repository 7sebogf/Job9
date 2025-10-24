class PizzaPeter(
    neapolitanPizzaPrice: Double,
    romanPizzaPrice: Double,
    sicilianPizzaPrice: Double,
    tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice,
    romanPizzaPrice,
    sicilianPizzaPrice,
    tyroleanPizzaPrice
), Drink {

    override var coffeeCount = 0
    override var coffeeRevenue = 0.0
    private var coffeeOffers = 0
    private var coffeeAccepted = 0
    private var coffeeByPizza = mutableMapOf(
        "Неаполитанская" to 0,
        "Римская" to 0,
        "Сицилийская" to 0,
        "Тирольская" to 0
    )

    override fun drinkSale() {
        coffeeOffers++
        println("Вы будете кофе?")
        println("1. Да\n2. Нет")
        when (readln()) {
            "1" -> {
                println("С вас 200 рублей")
                coffeeCount++
                coffeeRevenue += 200.0
                coffeeAccepted++
            }
            "2" -> {}
        }
    }

    override fun getCoffeeStatistics(): String {
        val totalOffers = coffeeOffers
        val acceptPercentage = if (totalOffers > 0) coffeeAccepted * 100.0 / totalOffers else 0.0
        val declinePercentage = if (totalOffers > 0) (totalOffers - coffeeAccepted) * 100.0 / totalOffers else 0.0

        val coffeeByPizzaStats = StringBuilder()
        val totalCoffee = coffeeByPizza.values.sum()
        coffeeByPizza.forEach { (pizza, count) ->
            val percentage = if (totalCoffee > 0) count * 100.0 / totalCoffee else 0.0
            coffeeByPizzaStats.appendLine("   - $pizza: $count (${"%.1f".format(percentage)}%)")
        }

        return """
            Статистика по кофе:
            Всего предложений кофе: $totalOffers
            Принято: $coffeeAccepted (${"%.1f".format(acceptPercentage)}%)
            Отклонено: ${totalOffers - coffeeAccepted} (${"%.1f".format(declinePercentage)}%)
            Кофе к пиццам:
            ${coffeeByPizzaStats}
            Общая выручка за кофе: $coffeeRevenue руб.
        """.trimIndent()
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Санкт-Петербурге")
        drinkSale()
        if (coffeeCount > coffeeByPizza.values.sum()) {
            coffeeByPizza["Неаполитанская"] = coffeeByPizza.getOrDefault("Неаполитанская", 0) + 1
        }
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Санкт-Петербурге")
        drinkSale()
        if (coffeeCount > coffeeByPizza.values.sum()) {
            coffeeByPizza["Римская"] = coffeeByPizza.getOrDefault("Римская", 0) + 1
        }
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Санкт-Петербурге")
        drinkSale()
        if (coffeeCount > coffeeByPizza.values.sum()) {
            coffeeByPizza["Сицилийская"] = coffeeByPizza.getOrDefault("Сицилийская", 0) + 1
        }
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Санкт-Петербурге")
        drinkSale()
        if (coffeeCount > coffeeByPizza.values.sum()) {
            coffeeByPizza["Тирольская"] = coffeeByPizza.getOrDefault("Тирольская", 0) + 1
        }
    }

    override fun showStatistics() {
        val pizzaRevenue = calculatePizzaRevenue()
        val totalRevenue = pizzaRevenue + coffeeRevenue

        println("""
            === СТАТИСТИКА ПИЦЦЕРИИ САНКТ-ПЕТЕРБУРГ ===
            Продано пицц:
            - Неаполитанская: $neapolitanPizzaCount
            - Римская: $romanPizzaCount
            - Сицилийская: $sicilianPizzaCount
            - Тирольская: $tyroleanPizzaCount
            Выручка за пиццы: ${"%.2f".format(pizzaRevenue)} руб.
            ${getCoffeeStatistics()}
            ОБЩАЯ ВЫРУЧКА: ${"%.2f".format(totalRevenue)} руб.
        """.trimIndent())
    }
}