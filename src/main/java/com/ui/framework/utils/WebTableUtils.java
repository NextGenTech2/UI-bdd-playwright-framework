package com.ui.framework.utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;

/**
 * Utility class for interacting with complex dynamic Web Tables or React Grids.
 */
public class WebTableUtils {

    /**
     * Finds a specific row in a table that contains the given text.
     *
     * @param rowsLocator The locator representing all rows (e.g., page.getByRole(AriaRole.ROW))
     * @param textToFind  The unique text that identifies the row (e.g., "John Doe")
     * @return A Locator pointing to that specific row
     */
    public static Locator getRowByText(Locator rowsLocator, String textToFind) {
        return rowsLocator.filter(new Locator.FilterOptions().setHasText(textToFind));
    }

    /**
     * Finds a specific row in a table that contains a specific inner element.
     *
     * @param rowsLocator  The locator representing all rows
     * @param innerLocator The locator of the element that must exist inside the row
     * @return A Locator pointing to that specific row
     */
    public static Locator getRowByInnerElement(Locator rowsLocator, Locator innerLocator) {
        return rowsLocator.filter(new Locator.FilterOptions().setHas(innerLocator));
    }

    /**
     * Finds an action button (like 'Edit' or 'Delete') within a specific row containing the given text.
     *
     * @param rowsLocator      The locator representing all rows
     * @param rowText          The text identifying the target row (e.g., an Employee ID or Name)
     * @param actionButtonName The accessible name of the button to find (e.g., "Edit")
     * @return A Locator pointing to the action button inside the target row
     */
    public static Locator getActionButtonInRow(Locator rowsLocator, String rowText, String actionButtonName) {
        Locator targetRow = getRowByText(rowsLocator, rowText);
        return targetRow.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(actionButtonName));
    }

    /**
     * Gets a specific cell from a row based on its column index (0-based).
     */
    public static Locator getCellByIndex(Locator targetRow, String cellSelector, int columnIndex) {
        return targetRow.locator(cellSelector).nth(columnIndex);
    }
}