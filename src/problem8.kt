package androide

fun main(){
    val numbers = intArrayOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2)
    getDistinctNumbers (numbers)
}
fun getDistinctNumbers(numbers: IntArray) {
    val distinct = ArrayList<Int>()

    for (num in numbers) {
        var found = false

        for (d in distinct) {
            if (d == num) {
                found = true
            }
        }

        if (!found) {
            distinct.add(num)
        }
    }

    println(distinct.size)

    for (i in distinct.indices) {
        if (i > 0) {
            print(" ")
        }
        print(distinct[i])
    }
    println()
}