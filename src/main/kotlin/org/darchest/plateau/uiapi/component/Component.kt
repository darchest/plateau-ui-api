package org.darchest.plateau.uiapi.component

open class LayoutProps {
    var width: String? = null
    var flex: Int? = null
    var colSpan: Int? = null
}

abstract class Component {
    var id: String? = null
    val layout: LayoutProps = LayoutProps()
    var labelText: String? = null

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
}

abstract class Container : Component() {
    val children: MutableList<Component> = mutableListOf()

    fun addChild(child: Component) {
        children.add(child)
    }
}
