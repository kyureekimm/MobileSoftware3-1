package ddwu.mobile.week11.foodrecyclerviewtestlab

data class WeatherDto(val no: String, val dong: String, val location: String, var weather: String) {
    override fun toString() = "$dong ($location) ($weather)"

}