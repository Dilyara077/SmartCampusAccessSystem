package smartcampus

class SimpleAccessPolicy : AccessPolicy {

    override fun canAccess(person: Person, facility: Facility): Boolean {
        return when (person) {
            is Lecturer -> true
            is Staff -> true
            is Student -> facility !is Laboratory
            else -> false
        }
    }
}
