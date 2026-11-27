package ar.org.icaro.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class PIMPage extends BasePage {

    private By employeeNameInput = By.xpath("(//input[@placeholder='Type for hints...'])[1]");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By firstSuggestion = By.xpath("(//div[@role='option']/span)[1]");
    private By resultsMessage = By.xpath("//span[contains(.,'Found') and not(contains(.,'No Records Found'))]");
    private By noRecordsMessage = By.xpath("//span[normalize-space(.)='No Records Found']");

    public PIMPage(WebDriver driver) {
        super(driver);
    }

    public void searchEmployeeByName(String name) {
        type(employeeNameInput, name);
        click(firstSuggestion);
        click(searchButton);
    }

    public boolean hasResults() {
        return isElementVisible(resultsMessage);
    }

    public boolean isNoRecordsDisplayed() {
        return isElementVisible(noRecordsMessage);
    }

    public boolean isOnPIMPage() {
        return waitForUrlContains("/pim/viewEmployeeList");
    }
}