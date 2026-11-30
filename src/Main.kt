
class Box<T>(val value: T)

fun main() {

    val stringBox = Box<String>("10")
    val integerBox = Box<Int>(20)
    val floatBox = Box<Float>(30.5f)

    runCatching {
        stringBox.value.toFloat() +
                integerBox.value.toFloat() +
                floatBox.value
    }.onSuccess {
        println("Сумма всех чисел: $it")
    }.onFailure {
        println("Ошибка при вычислении суммы: ${it.message}")
    }
}
