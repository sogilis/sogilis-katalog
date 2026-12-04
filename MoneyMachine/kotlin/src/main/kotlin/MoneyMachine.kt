class MoneyMachine {

    enum class Product(val price: Double) {
        COCA(1.00),
        CHIPS(0.50),
        BONBON(0.70)
    }

    var total = 0.0
    val validCoins = listOf(0.1, 0.2, 0.5, 1.0, 2.0)
    var selected: Product? = null

    fun add(coin: Double) {
        if (validCoins.contains(coin)) {
            total += coin
        }
    }

    fun select(product: Product) {
        selected = product
    }

    fun display(): String {
        val selected = this.selected
        return when {
            selected != null -> {
                this.selected = null
                String.format("PRICE %.2f €", selected.price)
            }

            total == 0.0 -> "INSERT COINS"
            else -> "$total €"
        }
    }
}