package org.darchest.plateau.uiapi.component

import org.darchest.plateau.uiapi.data.RecordRef
import org.darchest.plateau.uiapi.data.Store
import org.darchest.plateau.uiapi.data.UiEvent

class ListEvents(
    ownerId: String? = null,
) {
    val selectedRecordChanged: UiEvent = UiEvent("selectedRecordChanged", ownerId)
}

class ListView(
    val store: Store,
) : Container() {
    val selectedRecord: RecordRef = RecordRef()
    val events: ListEvents = ListEvents()
}
