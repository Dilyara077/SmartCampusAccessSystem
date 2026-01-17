package smartcampus

class Student(
    id: String,
    name: String,
    val studentGroup: String
) : Person(id, name, "Student") {

    override fun getDescription(): String {
        return "Student $name from group $studentGroup"
    }
}
