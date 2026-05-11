package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import java.util.List;

public class DataTablePage extends BasePage {

    private final Locator loadingIndicator;
    private final Locator tableHeaders;
    private final Locator tableRows;
    private final Locator isbnCells;

    public DataTablePage(Page page) {
        super(page);
        this.loadingIndicator = page.getByText("Loading books...");
        this.tableHeaders = page.locator("#books-table > thead > tr > th");
        this.tableRows = page.locator("#books-table > tbody > tr");
        // The 5th column contains the ISBN
        this.isbnCells = page.locator("tbody tr td:nth-child(5)");
    }

    public void waitForTableToLoad() {
        // If the loading indicator is immediately present, wait for it to detach/hide
        if (loadingIndicator.isVisible()) {
            loadingIndicator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        }
        
        // Best practice: Explicitly wait for the first data row to be visible
        tableRows.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }

    public int getHeaderCount() {
        return tableHeaders.count();
    }

    public List<String> getHeadersText() {
        return tableHeaders.allInnerTexts();
    }

    public int getRowCount() {
        return tableRows.count();
    }

    public String getCellText(int rowNum, int colNum) {
        // Subtract 1 from row/col because Playwright's nth() locator is 0-based
        return tableRows.nth(rowNum - 1).locator("td").nth(colNum - 1).textContent().trim();
    }

    public boolean isRowVisibleWithText(String text) {
        // Using filter to find a specific row that contains the author's name
        return tableRows.filter(new Locator.FilterOptions().setHasText(text)).first().isVisible();
    }

    public List<String> getIsbnColumnValues() {
        // Returns the text content for all cells in the ISBN column across the entire table
        return isbnCells.allInnerTexts();
    }
}