package androide
fun main(){
    val numbers= listOf<Int>(1, 9, 0, 5, 4, 2)
    getSecondSmallest(numbers)
}
fun getSecondSmallest(numbers:List<Int>){
    var smallnumbers=numbers[0]
    var secondnambers= Int.MIN_VALUE
    for (number in numbers) {
        if (number < smallnumbers) {
            secondnambers = smallnumbers
        }else if(number<secondnambers && number != smallnumbers){
            smallnumbers = number
        }

    }
    println("small is numbers:$smallnumbers")
}