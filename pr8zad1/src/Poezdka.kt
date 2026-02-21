class Poezdka {
    var trainNumber: Int = 0
    var destination: String = ""
    var days: Int = 0
    var arrivalTime: String = ""
    var Time: Int = 0

    fun showInfo() {
        println("Номер: $trainNumber\nНазначение: $destination\nДни: $days\nВремя: $arrivalTime\nСтоянка: $Time мин")
    }
    fun SetTime(newTime: Int) {
        if (newTime >= 0) {
            Time = newTime
            println("Время стоянки изменено на $newTime мин")
        } else {
            println("Время не может быть отрицательным!")
        }
    }
    fun SetDestination(newDestination: String) {
        destination = newDestination
        println("Пункт назначения был изменен на $destination")
    }
    fun sell(b: Int) {
        val st = (b*2400)+((b*b)*5760)
        println("Цена за проезд $st")
    }
}