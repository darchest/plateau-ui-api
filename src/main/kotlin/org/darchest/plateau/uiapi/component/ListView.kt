package org.darchest.plateau.uiapi.component

import com.google.gson.JsonObject
import org.darchest.plateau.uiapi.data.RecordRef
import org.darchest.plateau.uiapi.data.Store
import org.darchest.plateau.uiapi.data.UiEvent

class ListEvents(
    ownerId: String? = null,
) {
    val selectedRecordChanged: UiEvent = UiEvent("selectedRecordChanged", ownerId)

    fun bindOwner(ownerId: String) {
        selectedRecordChanged.ownerId = ownerId
    }
}

class ListView(
    val store: Store,
) : Container() {
    val selectedRecord: RecordRef = RecordRef()
    val events: ListEvents = ListEvents()

    override fun ensureId(): String {
        val assigned = super.ensureId()
        selectedRecord.ownerId = assigned
        events.bindOwner(assigned)
        return assigned
    }

    override fun getAsJson(): JsonObject {
        val json = super.getAsJson()
        json.addProperty("type", "list")
        json.add("store", store.getAsJson())
        json.add("selectedRecord", selectedRecord.getAsJson())
        return json
    }
}
