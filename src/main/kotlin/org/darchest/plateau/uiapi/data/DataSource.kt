package org.darchest.plateau.uiapi.data

import com.google.gson.JsonObject

interface DataSource {
    fun getAsJson(): JsonObject
}

class Store(
    val path: String,
) : DataSource {
    override fun getAsJson(): JsonObject {
        val json = JsonObject()
        json.addProperty("kind", "store")
        json.addProperty("path", path)
        return json
    }
}

class RecordRef(
    var ownerId: String? = null,
) : DataSource {
    fun refs(field: String): FieldRef = FieldRef(this, field)

    override fun getAsJson(): JsonObject {
        val json = JsonObject()
        json.addProperty("kind", "record")
        ownerId?.let { json.addProperty("ownerId", it) }
        return json
    }
}

class FieldRef(
    val record: RecordRef,
    val field: String,
) {
    fun getAsJson(): JsonObject {
        val json = JsonObject()
        json.addProperty("kind", "fieldRef")
        record.ownerId?.let { json.addProperty("ownerId", it) }
        json.addProperty("field", field)
        return json
    }
}

class UiEvent(
    val name: String,
    var ownerId: String? = null,
) {
    fun getAsJson(): JsonObject {
        val json = JsonObject()
        json.addProperty("name", name)
        ownerId?.let { json.addProperty("ownerId", it) }
        return json
    }
}
