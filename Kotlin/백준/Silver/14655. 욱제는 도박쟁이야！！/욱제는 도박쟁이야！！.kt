import kotlin.math.abs

fun main() {
    val count = readln()
    val nums1 = readln().split(" ").map { abs(it.toInt()) }
    val nums2 = readln().split(" ").map { abs(it.toInt()) }

    println(nums1.sum() + nums2.sum())
}