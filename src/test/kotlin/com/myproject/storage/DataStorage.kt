package com.myproject.storage

/**
 * DataStorage is a single container that can hold MANY different pieces
 * of data at once, each filed under its own DataStorageType label.
 *
 * WHY ONE CLASS WITH LABELS, INSTEAD OF A SEPARATE CLASS PER DATA TYPE
 * (e.g. LoggedInUserStorage, SearchResultsStorage, CartStorage):
 * The *behavior* -- "remember this under a label, give it back when
 * asked" -- is identical no matter what's being stored. Only the label
 * and the data differ. Writing separate classes would mean copy-pasting
 * the same addItem/getItem logic repeatedly (violates DRY). One flexible
 * class + an enum keeps that logic in exactly one place.
 */
class DataStorage {

    private val items = mutableMapOf<DataStorageType, Any>()

    fun addItem(type: DataStorageType, data: Any) {
        items[type] = data
    }

    @Suppress("UNCHECKED_CAST")
    fun <T> getItem(type: DataStorageType): T? {
        return items[type] as T?
    }
}
