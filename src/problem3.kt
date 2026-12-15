package androide

fun main(){
    val numbers= intArrayOf(8, 0, 1, 5)
    containsValue(numbers,1)
}
fun containsValue(numbers: IntArray,value: Int): Unit{
    for(number in numbers){
        if(value==number){
            print("yes")
            return
        }
    }
    print("no")
}