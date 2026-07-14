package org.darchest.plateau.uiapi.component

import com.google.gson.JsonObject
import org.darchest.plateau.uiapi.data.DataSource

class Field(
    val name: String,
    val type: String,
) : Component() {
    var dataSource: DataSource? = null

    fun source(dataSource: DataSource): Field {
        this.dataSource = dataSource
        return this
    }

    override fun label(value: String): Field {
        labelText = value
        return this
    }

    override fun colSpan(value: Int): Field {
        layout.colSpan = value
        return this
    }

    override fun width(value: String): Field {
        layout.width = value
        return this
    }

    override fun flex(value: Int): Field {
        layout.flex = value
        return this
    }

    override fun ui(value: String): Field {
        ui = value
        return this
    }

    override fun getAsJson(): JsonObject {
        val json = super.getAsJson()
        json.addProperty("type", "field")
        json.addProperty("name", name)
        json.addProperty("fieldType", type)
        dataSource?.let { json.add("source", it.getAsJson()) }
        return json
    }
}
