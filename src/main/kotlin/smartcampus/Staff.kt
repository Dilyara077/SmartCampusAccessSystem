package smartcampus

class Staff(
    id: String,
    name: String,
    val position: String
) : Person(id, name, "Staff") {

    override fun getDescription(): String {
        return "Staff member $name, position: $position"
    }
}
