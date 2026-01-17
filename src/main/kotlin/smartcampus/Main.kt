package smartcampus

fun main() {

    val student = Student("S1", "Aruzhan", "ITM-2401")
    val lecturer = Lecturer("L1", "Dr. Smith", "Computer Science")

    val lab = Laboratory("LAB1", "AI Lab")
    val room = Room("R1", "Lecture Room")

    val accessManager = AccessManager(SimpleAccessPolicy())

    accessManager.grantAccess(student, room)
    accessManager.grantAccess(lecturer, lab)

    println(accessManager.checkAccess(student, room)) // true
    println(accessManager.checkAccess(student, lab))  // false
    println(accessManager.checkAccess(lecturer, lab)) // true
}
