package ar.org.icaro.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class DashboardPage extends BasePage {
    private By pimMenu = By.cssSelector("a[href='/web/index.php/pim/viewPimModule']");
    private By userDropdown = By.cssSelector(".oxd-userdropdown-tab");
    private By logoutLink = By.cssSelector("a[href='/web/index.php/auth/logout']");
    private By header = By.cssSelector(".oxd-topbar-header-breadcrumb-module");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void goToPIM() {
        click(pimMenu);
    }

    public void logout() {
        click(userDropdown);
        click(logoutLink);
    }

    public boolean isOnDashboard() {
        return getText(header).equals("Dashboard");
    }

    public String getHeaderText() {
        return getText(header);
    }
}