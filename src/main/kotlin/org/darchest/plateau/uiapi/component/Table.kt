package org.darchest.plateau.uiapi.component

import com.google.gson.JsonArray
import com.google.gson.JsonObject
import org.darchest.plateau.uiapi.data.FieldRef
import org.darchest.plateau.uiapi.data.Store
import org.darchest.plateau.uiapi.data.UiEvent

class WhereClause(
    val field: String,
    val op: String,
    val value: FieldRef,
) {
    fun getAsJson(): JsonObject {
        val json = JsonObject()
        json.addProperty("field", field)
        json.addProperty("op", op)
        json.add("value", value.getAsJson())
        return json
    }
}

class Column(
    val name: String,
    val type: String,
) : Component() {
    override fun label(value: String): Column {
        labelText = value
        return this
    }

    override fun getAsJson(): JsonObject {
        val json = super.getAsJson()
        json.addProperty("type", "column")
        json.addProperty("name", name)
        json.addProperty("fieldType", type)
        return json
    }
}

class Table : Container() {
    var store: Store? = null
    val tableColumns: MutableList<Column> = mutableListOf()
    val updateTriggers: MutableList<UiEvent> = mutableListOf()
    val filters: MutableList<WhereClause> = mutableListOf()

    override fun getAsJson(): JsonObject {
        val json = super.getAsJson()
        json.addProperty("type", "table")
        store?.let { json.add("store", it.getAsJson()) }

        val updateOn = JsonArray()
        updateTriggers.forEach { updateOn.add(it.getAsJson()) }
        json.add("updateOn", updateOn)

        val where = JsonArray()
        filters.forEach { where.add(it.getAsJson()) }
        json.add("where", where)

        return json
    }
}
