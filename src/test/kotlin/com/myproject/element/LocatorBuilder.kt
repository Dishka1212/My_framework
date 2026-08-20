package com.myproject.element

import org.openqa.selenium.By

/**
 * LocatorBuilder stores HOW to find an element -- not a found element
 * itself. RichElement asks this for a fresh `By` locator every single
 * time it needs to interact with the element.
 *
 * WHY STORE THE "RECIPE" INSTEAD OF A FOUND WEBELEMENT:
 * A WebElement reference is only valid at the moment it was found. If
 * the page reloads or re-renders, that reference goes stale and throws
 * StaleElementReferenceException on next use. By storing instructions
 * for finding the element instead of a found element, every interaction
 * re-runs the search live against whatever the DOM looks like right
 * now -- immune to staleness, at the small cost of re-searching each time.
 */
class LocatorBuilder(private val id: String) {
    fun build(): By = By.id(id)
}
