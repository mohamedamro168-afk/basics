package androide
fun main(){
val numbers=listOf< Int>(8, 0, 1, 5)
print("Minnumber is array:${getMin(numbers) }")
}
fun getMin (numbers: List<Int>): Int {
return numbers.min()
    }