package org.darchest.plateau.uiapi.component

import org.darchest.plateau.uiapi.data.RecordRef

class Grid(
    val columns: Int,
    val rows: Int,
) : Container() {
    var source: RecordRef? = null
}
