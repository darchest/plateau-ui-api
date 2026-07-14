package org.darchest.plateau.uiapi.component

import org.darchest.plateau.uiapi.data.FieldRef
import org.darchest.plateau.uiapi.data.Store
import org.darchest.plateau.uiapi.data.UiEvent

class WhereClause(
    val field: String,
    val op: String,
    val value: FieldRef,
)

class Column(
    val name: String,
    val type: String,
) : Component() {
    override fun label(value: String): Column {
        labelText = value
        return this
    }
}

class Table : Container() {
    var store: Store? = null
    val tableColumns: MutableList<Column> = mutableListOf()
    val updateTriggers: MutableList<UiEvent> = mutableListOf()
    val filters: MutableList<WhereClause> = mutableListOf()
}
