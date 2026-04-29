package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminUsersPage {
    private static final String USER_BY_USERNAME_XPATH = "//*[contains(text(), '%s')]";

    private final WebDriver driver;
    private final String baseUrl;

    public AdminUsersPage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
    }

    public void open() {
        driver.get(baseUrl + "/admin/users");
    }

    public void refresh() {
        driver.navigate().refresh();
    }

    public boolean isUserDisplayed(String username) {
        return driver.findElements(By.xpath(String.format(USER_BY_USERNAME_XPATH, username))).size() > 0;
    }

    public boolean isUserNotDisplayed(String username) {
        return driver.findElements(By.xpath(String.format(USER_BY_USERNAME_XPATH, username))).isEmpty();
    }
}
