package com.ui.framework.steps;

import com.ui.framework.config.ConfigManager;
import com.ui.framework.context.TestContext;
import com.ui.framework.pages.DataTablePage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;
import java.util.stream.Collectors;

public class DataTableSteps {

    private final TestContext testContext;
    private final DataTablePage dataTablePage;
    private String notedAuthorName; // Used to share state between steps in TC04

    // PicoContainer injects the TestContext 
    public DataTableSteps(TestContext testContext) {
        this.testContext = testContext;
        this.dataTablePage = new DataTablePage(testContext.getPage());
    }

    @Given("the user navigates to the Data Table practice page")
    public void navigateToDataTablePage() {
        String baseUrl = ConfigManager.getBaseUrl();
        testContext.getPage().navigate(baseUrl + "/practice/data-table");
    }

    @Given("the data table finishes loading")
    public void dataTableFinishesLoading() {
        dataTablePage.waitForTableToLoad();
    }

    @Then("the table headers count should be {int}")
    public void verifyTableHeadersCount(int expectedCount) {
        Assert.assertEquals(dataTablePage.getHeaderCount(), expectedCount, "Table header count mismatch.");
    }

    @Then("the table headers should include the following:")
    public void verifyTableHeadersInclude(DataTable dataTable) {
        List<String> expectedHeaders = dataTable.asList();
        
        // Fetch actual headers and trim them for safe comparison
        List<String> actualHeaders = dataTablePage.getHeadersText().stream()
                .map(String::trim)
                .collect(Collectors.toList());

        for (String expectedHeader : expectedHeaders) {
            Assert.assertTrue(actualHeaders.contains(expectedHeader), 
                "Expected header not found in the table: " + expectedHeader);
        }
    }

    @Then("exactly {int} data rows should be present in the table body")
    public void verifyDataRowsCount(int expectedCount) {
        Assert.assertEquals(dataTablePage.getRowCount(), expectedCount, "Data row count mismatch.");
    }

    @Then("the cell in row {int} and column {int} should contain a non-empty string")
    public void verifyCellContainsNonEmptyString(int rowNum, int colNum) {
        String cellText = dataTablePage.getCellText(rowNum, colNum);
        Assert.assertNotNull(cellText, "The cell text was unexpectedly null.");
        Assert.assertFalse(cellText.isEmpty(), "The cell text was unexpectedly empty.");
    }

    @When("the user notes the author name from the first row")
    public void noteAuthorNameFromFirstRow() {
        // Column 4 corresponds to 'Book Author' in the data table
        notedAuthorName = dataTablePage.getCellText(1, 4);
        Assert.assertFalse(notedAuthorName.isEmpty(), "Could not retrieve Author name from the first row.");
    }

    @Then("the row matching that author name should be found and visible")
    public void verifyRowMatchingAuthorNameVisible() {
        Assert.assertTrue(dataTablePage.isRowVisibleWithText(notedAuthorName), 
            "Row containing author '" + notedAuthorName + "' was not visible.");
    }

    @Then("at least one data row should be visible in the table")
    public void verifyAtLeastOneDataRowVisible() {
        Assert.assertTrue(dataTablePage.getRowCount() > 0, "No data rows were visible in the table body.");
    }

    @Then("all values in the ISBN column should be non-empty strings")
    public void verifyIsbnColumnValuesNonEmpty() {
        List<String> isbnValues = dataTablePage.getIsbnColumnValues();
        Assert.assertTrue(isbnValues.stream().allMatch(isbn -> isbn != null && !isbn.trim().isEmpty()), "Found an empty or null ISBN value.");
    }
}