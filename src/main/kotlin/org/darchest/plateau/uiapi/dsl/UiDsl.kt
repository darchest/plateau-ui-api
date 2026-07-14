package org.darchest.plateau.uiapi.dsl

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import org.darchest.plateau.uiapi.component.Column
import org.darchest.plateau.uiapi.component.Component
import org.darchest.plateau.uiapi.component.Container
import org.darchest.plateau.uiapi.component.Field
import org.darchest.plateau.uiapi.component.FlexRow
import org.darchest.plateau.uiapi.component.Grid
import org.darchest.plateau.uiapi.component.ListView
import org.darchest.plateau.uiapi.component.Table
import org.darchest.plateau.uiapi.component.WhereClause
import org.darchest.plateau.uiapi.data.FieldRef
import org.darchest.plateau.uiapi.data.RecordRef
import org.darchest.plateau.uiapi.data.Store
import org.darchest.plateau.uiapi.data.UiEvent

@DslMarker
annotation class UiDsl

class UiMeta(
    val roots: List<Component>,
    val stores: List<Store>,
) {
    fun getAsJson(): JsonObject {
        val json = JsonObject()

        val storesJson = JsonArray()
        stores.forEach { storesJson.add(it.getAsJson()) }
        json.add("stores", storesJson)

        val rootsJson = JsonArray()
        roots.forEach { rootsJson.add(it.getAsJson()) }
        json.add("roots", rootsJson)

        return json
    }

    fun toJson(prettyPrint: Boolean = false): String {
        val gson = if (prettyPrint) {
            GsonBuilder().setPrettyPrinting().create()
        } else {
            Gson()
        }
        return gson.toJson(getAsJson())
    }
}

@UiDsl
class UiBuilderScope {
    private val roots = mutableListOf<Component>()
    private val stores = mutableListOf<Store>()

    fun useStore(path: String): Store {
        val store = Store(path)
        stores.add(store)
        return store
    }

    fun flexRow(block: FlexRowScope.() -> Unit): FlexRow {
        val row = FlexRow()
        row.ensureId()
        FlexRowScope(row).block()
        roots.add(row)
        return row
    }

    internal fun build(): UiMeta = UiMeta(roots.toList(), stores.toList())
}

@UiDsl
open class ContainerScope(
    protected val container: Container,
) {
    protected fun <T : Component> add(child: T): T {
        container.addChild(child)
        return child
    }
}

@UiDsl
class FlexRowScope(
    private val row: FlexRow,
) : ContainerScope(row) {
    fun list(store: Store, block: ListScope.() -> Unit): ListView {
        val listView = ListView(store)
        ListScope(listView).block()
        return add(listView)
    }

    fun grid(columns: Int, rows: Int): GridBuilder =
        GridBuilder(columns, rows, row)
}

@UiDsl
class ListScope(
    private val listView: ListView,
) : ContainerScope(listView) {
    fun field(name: String, type: String, ui: String? = null): Field {
        val field = Field(name, type)
        if (ui != null) field.ui(ui)
        return add(field)
    }

    fun width(value: String) {
        listView.width(value)
    }

    fun ui(value: String) {
        listView.ui(value)
    }
}

class GridBuilder(
    private val columns: Int,
    private val rows: Int,
    private val parent: Container,
) {
    fun source(record: RecordRef, block: GridScope.() -> Unit): Grid {
        val grid = Grid(columns, rows).also { it.source = record }
        GridScope(grid).block()
        parent.addChild(grid)
        return grid
    }
}

@UiDsl
class GridScope(
    private val grid: Grid,
) : ContainerScope(grid) {
    fun flex(value: Int) {
        grid.flex(value)
    }

    fun field(name: String, type: String, ui: String? = null): Field {
        val field = Field(name, type)
        if (ui != null) field.ui(ui)
        return add(field)
    }

    fun table(): TableBuilder = TableBuilder(grid)
}

class TableBuilder(
    private val parent: Container,
) {
    fun source(store: Store, block: TableScope.() -> Unit): Table {
        val table = Table().also { it.store = store }
        TableScope(table).block()
        parent.addChild(table)
        return table
    }
}

@UiDsl
class TableScope(
    private val table: Table,
) : ContainerScope(table) {
    fun ui(value: String) {
        table.ui(value)
    }

    fun updateOn(event: UiEvent) {
        table.updateTriggers.add(event)
    }

    fun where(field: String, op: String, value: FieldRef) {
        table.filters.add(WhereClause(field, op, value))
    }

    fun column(name: String, type: String): Column {
        val column = Column(name, type)
        table.tableColumns.add(column)
        table.addChild(column)
        return column
    }
}

fun buildUi(block: UiBuilderScope.() -> Unit): UiMeta {
    Component.resetIdCounter()
    val scope = UiBuilderScope()
    scope.block()
    return scope.build()
}
