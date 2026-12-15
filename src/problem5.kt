package  androide
fun main() {
    val scores = intArrayOf(40, 55, 70, 58)
    assignGrades(scores)
}
fun assignGrades(scores: IntArray) {
    var best = scores[0]

    for (score in scores) {
        if (score > best) {
            best = score
        }
    }

    for (i in scores.indices) {
        val grade: Char

        if (scores[i] >= best - 10) {
            grade = 'A'
        } else if (scores[i] >= best - 20) {
            grade = 'B'
        } else if (scores[i] >= best - 30) {
            grade = 'C'
        } else if (scores[i] >= best - 40) {
            grade = 'D'
        } else {
            grade = 'F'
        }

        println("Student $i score is ${scores[i]} and grade is $grade")
    }
}
