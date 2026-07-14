package org.darchest.plateau.uiapi

import org.darchest.plateau.uiapi.dsl.buildUi

fun test() {
    val meta = buildUi {
        val onlineState = useStore("/state")
        val users = useStore("/users")
        val roles = useStore("/roles")
        flexRow() {
            val mainList = list(users) {
                field("surname", "string")
                width("20%")
            }
            grid(5, 2).source(mainList.selectedRecord) {
                flex(1)
                field("test_number", "int")
                field("status", "string").source(onlineState)
                field("fullName", "string").label("ФИО").colSpan(3)
                table().source(roles) {
                    updateOn(mainList.events.selectedRecordChanged)
                    where("id", "eq", mainList.selectedRecord.refs("id"))
                    column("role_name", "string").label("Роль")
                    column("role_id", "uuid").label("Идентификатор")
                }
            }
        }
    }
    println(meta.toJson(prettyPrint = true))
}
