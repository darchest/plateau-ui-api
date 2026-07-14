package org.darchest.plateau.uiapi.component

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
}
