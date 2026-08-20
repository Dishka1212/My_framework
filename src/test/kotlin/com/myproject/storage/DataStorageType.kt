package com.myproject.storage

/**
 * A fixed, compiler-checked list of valid labels for data stored during
 * a scenario. Each label carries an attached `value` string, useful if
 * you ever need the raw label text for logging or reporting.
 *
 * WHY AN ENUM INSTEAD OF RAW STRINGS:
 * Without this, step definitions would pass around raw strings like
 * "logged_in_user" as map keys -- and a typo in one step file versus
 * another (e.g. "loggedInUser" vs "logged_in_user") would silently
 * create two different entries instead of one, with no compiler warning.
 * Using DataStorageType.LOGGED_IN_USER everywhere makes that class of
 * bug impossible: there's only ever one way to refer to this label.
 */
enum class DataStorageType(val value: String) {
    LOGGED_IN_USER("logged in user"),
    LAST_SEARCH_RESULTS("last search results"),
    CART_ITEMS("cart items")
}
