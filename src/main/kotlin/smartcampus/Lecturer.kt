package smartcampus

class Lecturer(
    id: String,
    name: String,
    val department: String
) : Person(id, name, "Lecturer") {

    override fun getDescription(): String {
        return "Lecturer $name from $department department"
    }
}
