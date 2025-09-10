package android.util

// replace android.util.Log
object Log {
    fun d(tag: String, message: String): Int {
        println("$tag: $message")
        return 0
    }
}