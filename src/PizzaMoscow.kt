class PizzaMoscow(
    neapolitanPizzaPrice: Double,
    romanPizzaPrice: Double,
    sicilianPizzaPrice: Double,
    tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice,
    romanPizzaPrice,
    sicilianPizzaPrice,
    tyroleanPizzaPrice
), CheckPhoto {

    override var checkPhotoCount = 0
    override var discountCount = 0
    override var totalDiscount = 0.0
    private var checkOffers = 0
    private var checksShown = 0

    override fun showCheckPhoto() {
        checkOffers++
        println("У вас есть фотография чека?")
        println("1. Да\n2. Нет")
        when (readln()) {
            "1" -> {
                println("Вам будет скидка 50 рублей с покупки")
                checkPhotoCount++
                discountCount++
                totalDiscount += 50.0
                checksShown++
            }
            "2" -> {}
        }
    }

    override fun getCheckPhotoStatistics(): String {
        val totalOffers = checkOffers
        val acceptPercentage = if (totalOffers > 0) checksShown * 100.0 / totalOffers else 0.0
        val declinePercentage = if (totalOffers > 0) (totalOffers - checksShown) * 100.0 / totalOffers else 0.0

        return """
            Статистика по чекам:
            Всего предложений: $totalOffers
            Предъявлено чеков: $checksShown (${"%.1f".format(acceptPercentage)}%)
            Не предъявлено: ${totalOffers - checksShown} (${"%.1f".format(declinePercentage)}%)
            Всего скидок: $discountCount
            Общая сумма скидок: $totalDiscount руб.
        """.trimIndent()
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Москве")
        showCheckPhoto()
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Москве")
        showCheckPhoto()
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Москве")
        showCheckPhoto()
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Москве")
        showCheckPhoto()
    }

    override fun showStatistics() {
        val pizzaRevenue = calculatePizzaRevenue()
        val totalRevenue = pizzaRevenue - totalDiscount

        println("""
            === СТАТИСТИКА ПИЦЦЕРИИ МОСКВА ===
            Продано пицц:
            - Неаполитанская: $neapolitanPizzaCount
            - Римская: $romanPizzaCount
            - Сицилийская: $sicilianPizzaCount
            - Тирольская: $tyroleanPizzaCount
            Выручка за пиццы: ${"%.2f".format(pizzaRevenue)} руб.
            ${getCheckPhotoStatistics()}
            ОБЩАЯ ВЫРУЧКА (со скидками): ${"%.2f".format(totalRevenue)} руб.
        """.trimIndent())
    }
}