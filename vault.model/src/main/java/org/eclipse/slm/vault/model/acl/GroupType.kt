package org.eclipse.slm.vault.model.acl

enum class GroupType(private val value: String) {
    INTERNAL("internal"),
    EXTERNAL("external");

    override fun toString(): String {
        return value
    }
}