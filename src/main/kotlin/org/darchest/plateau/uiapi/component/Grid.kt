package org.darchest.plateau.uiapi.component

import com.google.gson.JsonObject
import org.darchest.plateau.uiapi.data.RecordRef

class Grid(
    val columns: Int,
    val rows: Int,
) : Container() {
    var source: RecordRef? = null

    override fun getAsJson(): JsonObject {
        val json = super.getAsJson()
        json.addProperty("type", "grid")
        json.addProperty("columnCount", columns)
        json.addProperty("rowCount", rows)
        source?.let { json.add("source", it.getAsJson()) }
        return json
    }
}
