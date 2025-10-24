class PizzaKazan(
    neapolitanPizzaPrice: Double,
    romanPizzaPrice: Double,
    sicilianPizzaPrice: Double,
    tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice,
    romanPizzaPrice,
    sicilianPizzaPrice,
    tyroleanPizzaPrice
), Drink, CheckPhoto, Sauce {

    override var coffeeCount = 0
    override var coffeeRevenue = 0.0
    override var checkPhotoCount = 0
    override var discountCount = 0
    override var totalDiscount = 0.0
    override var sauceCount = 0
    override var sauceRevenue = 0.0

    private var coffeeOffers = 0
    private var coffeeAccepted = 0
    private var checkOffers = 0
    private var checksShown = 0
    private var sauceOffers = 0
    private var sauceAccepted = 0

    override fun drinkSale() {
        coffeeOffers++
        println("Вы будете кофе?")
        println("1. Да\n2. Нет")
        when (readln()) {
            "1" -> {
                println("С вас 150 рублей")
                coffeeCount++
                coffeeRevenue += 150.0
                coffeeAccepted++
            }
            "2" -> {}
        }
    }

    override fun showCheckPhoto() {
        checkOffers++
        println("У вас есть фотография чека?")
        println("1. Да\n2. Нет")
        when (readln()) {
            "1" -> {
                println("Вам будет скидка 30 рублей")
                checkPhotoCount++
                discountCount++
                totalDiscount += 30.0
                checksShown++
            }
            "2" -> {}
        }
    }

    override fun offerSauce() {
        sauceOffers++
        println("Добавить соус за 80 рублей?")
        println("1. Да\n2. Нет")
        when (readln()) {
            "1" -> {
                sauceCount++
                sauceRevenue += 80.0
                sauceAccepted++
                println("Соус добавлен!")
            }
            "2" -> {}
        }
    }

    override fun getCoffeeStatistics(): String {
        val totalOffers = coffeeOffers
        val acceptPercentage = if (totalOffers > 0) coffeeAccepted * 100.0 / totalOffers else 0.0

        return """
            Статистика по кофе:
            Всего предложений: $totalOffers
            Принято: $coffeeAccepted (${"%.1f".format(acceptPercentage)}%)
            Выручка за кофе: $coffeeRevenue руб.
        """.trimIndent()
    }

    override fun getCheckPhotoStatistics(): String {
        val totalOffers = checkOffers
        val acceptPercentage = if (totalOffers > 0) checksShown * 100.0 / totalOffers else 0.0

        return """
            Статистика по чекам:
            Всего предложений: $totalOffers
            Предъявлено чеков: $checksShown (${"%.1f".format(acceptPercentage)}%)
            Сумма скидок: $totalDiscount руб.
        """.trimIndent()
    }

    override fun getSauceStatistics(): String {
        val totalOffers = sauceOffers
        val acceptPercentage = if (totalOffers > 0) sauceAccepted * 100.0 / totalOffers else 0.0

        return """
            Статистика по соусам:
            Всего предложений: $totalOffers
            Продано соусов: $sauceCount (${"%.1f".format(acceptPercentage)}%)
            Выручка за соусы: $sauceRevenue руб.
        """.trimIndent()
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Казани!")
        showCheckPhoto()
        drinkSale()
        offerSauce()
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Казани!")
        showCheckPhoto()
        drinkSale()
        offerSauce()
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Казани!")
        showCheckPhoto()
        drinkSale()
        offerSauce()
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Казани!")
        showCheckPhoto()
        drinkSale()
        offerSauce()
    }

    override fun showStatistics() {
        val pizzaRevenue = calculatePizzaRevenue()
        val additionalRevenue = coffeeRevenue + sauceRevenue
        val totalRevenue = pizzaRevenue + additionalRevenue - totalDiscount

        println("""
            === СТАТИСТИКА ПИЦЦЕРИИ КАЗАНЬ ===
            Продано пицц:
            - Неаполитанская: $neapolitanPizzaCount
            - Римская: $romanPizzaCount
            - Сицилийская: $sicilianPizzaCount
            - Тирольская: $tyroleanPizzaCount
            Выручка за пиццы: ${"%.2f".format(pizzaRevenue)} руб.
            ${getCoffeeStatistics()}
            ${getCheckPhotoStatistics()}
            ${getSauceStatistics()}
            Дополнительная выручка: ${"%.2f".format(additionalRevenue)} руб.
            Скидки: ${"%.2f".format(totalDiscount)} руб.
            ОБЩАЯ ВЫРУЧКА: ${"%.2f".format(totalRevenue)} руб.
        """.trimIndent())
    }
}