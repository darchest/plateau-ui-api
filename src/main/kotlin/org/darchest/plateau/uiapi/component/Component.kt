package org.darchest.plateau.uiapi.component

import com.google.gson.JsonArray
import com.google.gson.JsonObject
import java.util.concurrent.atomic.AtomicInteger

open class LayoutProps {
    var width: String? = null
    var flex: Int? = null
    var colSpan: Int? = null
}

abstract class Component {
    var id: String? = null
    val layout: LayoutProps = LayoutProps()
    var labelText: String? = null
    var ui: String? = null

    open fun width(value: String): Component {
        layout.width = value
        return this
    }

    open fun flex(value: Int): Component {
        layout.flex = value
        return this
    }

    open fun colSpan(value: Int): Component {
        layout.colSpan = value
        return this
    }

    open fun label(value: String): Component {
        labelText = value
        return this
    }

    open fun ui(value: String): Component {
        ui = value
        return this
    }

    open fun ensureId(): String {
        val existing = id
        if (existing != null) return existing
        val assigned = nextId()
        id = assigned
        return assigned
    }

    open fun getAsJson(): JsonObject {
        val json = JsonObject()
        id?.let { json.addProperty("id", it) }
        labelText?.let { json.addProperty("label", it) }
        ui?.let { json.addProperty("ui", it) }
        layout.width?.let { json.addProperty("width", it) }
        layout.flex?.let { json.addProperty("flex", it) }
        layout.colSpan?.let { json.addProperty("colSpan", it) }
        return json
    }

    companion object {
        private val idCounter = AtomicInteger(0)

        fun nextId(): String = "c${idCounter.incrementAndGet()}"

        fun resetIdCounter() {
            idCounter.set(0)
        }
    }
}

abstract class Container : Component() {
    val children: MutableList<Component> = mutableListOf()

    fun addChild(child: Component) {
        child.ensureId()
        children.add(child)
    }

    override fun getAsJson(): JsonObject {
        val json = super.getAsJson()
        val childrenJson = JsonArray()
        children.forEach { childrenJson.add(it.getAsJson()) }
        json.add("children", childrenJson)
        return json
    }
}
