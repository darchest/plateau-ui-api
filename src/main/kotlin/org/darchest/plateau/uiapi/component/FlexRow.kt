package org.darchest.plateau.uiapi.component

import com.google.gson.JsonObject

class FlexRow : Container() {
    override fun getAsJson(): JsonObject {
        val json = super.getAsJson()
        json.addProperty("type", "flexRow")
        return json
    }
}
