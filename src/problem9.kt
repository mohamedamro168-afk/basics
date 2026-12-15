package androide
fun main() {
    val numbers = intArrayOf(1, 2, 3, 1, 3, 6)
    countGeneral(numbers)
}

fun countGeneral(numbers: IntArray) {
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

    for (d in distinct) {
        var count = 0

        for (num in numbers) {
            if (num == d) {
                count++
            }
        }

        println("$d occurs $count times")
    }
}