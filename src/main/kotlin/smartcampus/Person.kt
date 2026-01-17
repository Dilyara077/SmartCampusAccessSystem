package smartcampus

abstract class Person(
    val id: String,
    val name: String,
    val role: String
) {
    abstract fun getDescription(): String
}
