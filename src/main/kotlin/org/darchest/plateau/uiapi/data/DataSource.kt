package org.darchest.plateau.uiapi.data

interface DataSource

class Store(
    val path: String,
) : DataSource

class RecordRef(
    val ownerId: String? = null,
) : DataSource {
    fun refs(field: String): FieldRef = FieldRef(this, field)
}

class FieldRef(
    val record: RecordRef,
    val field: String,
)

class UiEvent(
    val name: String,
    val ownerId: String? = null,
)
