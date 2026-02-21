fun main(){
    val poezdki = mutableListOf<Poezdka>()
    var poezdka:Poezdka=Poezdka()
    println("Введите количетво поездов")
    var w = readln()!!.toInt()
    for(i in 1..w){
        var poezdka:Poezdka=Poezdka()
        println("Данные $i поезда")
        println("Введите номер поезда")
        poezdka.trainNumber = readln()!!.toInt()
        println("Введите пункт назначения")
        poezdka.destination = readln()!!.toString()
        println("Введите дни следования")
        poezdka.days = readln()!!.toInt()
        println("Введите время прибытия")
        poezdka.arrivalTime = readln()!!.toString()
        println("Введите время тоянки")
        poezdka.Time = readln()!!.toInt()
        poezdki.add(poezdka)
    }
    do {
        println("Хотите изменить время стоянки?")
        var a = readln()!!.toString()
        if(a == "да"){
            println("Какого поезда?")
            var q1 = readln()!!.toInt()
            println("На какое время?")
            var q = readln()!!.toInt()
            poezdki[q1].SetTime(q)
        }else{
            break
        }
    } while (true)
    do {
        println("Хотите изменить время пункт назначения?")
        var a = readln()!!.toString()
        if(a == "да") {
            println("Какого поезда?")
            var q1 = readln()!!.toInt()
            println("На какой пункт?")
            var q = readln()!!.toString()
            poezdki[q1].SetDestination(q)
        }else{
            break
        }
    } while (true)
    for(i in 0..poezdki.count()-1){
        println("Поезд $i+1")
        poezdki[i]!!.sell(poezdka.days)
    }
    for(i in 0..poezdki.count()-1){
        println("Поезд $i+1")
        poezdki[i]!!.showInfo()
    }
}