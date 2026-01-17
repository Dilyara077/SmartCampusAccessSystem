package smartcampus

class AccessManager(private val policy: AccessPolicy) {

    private val permissions = mutableListOf<AccessPermission>()

    fun grantAccess(person: Person, facility: Facility) {
        permissions.add(AccessPermission(person.id, facility.id))
    }

    fun revokeAccess(person: Person, facility: Facility) {
        permissions.removeIf {
            it.personId == person.id && it.facilityId == facility.id
        }
    }

    fun checkAccess(person: Person, facility: Facility): Boolean {
        return permissions.any {
            it.personId == person.id && it.facilityId == facility.id
        } && policy.canAccess(person, facility)
    }
}
