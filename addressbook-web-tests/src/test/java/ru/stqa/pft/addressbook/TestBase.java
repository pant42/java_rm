package ru.stqa.pft.addressbook;

import java.time.Duration;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestBase {

    protected WebDriver wd;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        WebDriverManager.chromedriver().setup();
        wd = new ChromeDriver();
        wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        wd.get("http://localhost/addressbook/");
        login("admin", "secret");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() throws Exception {
        if (wd != null) {
            wd.quit();
        }
    }

    protected void login(String username, String password) {
        wd.findElement(By.name("user")).click();
        wd.findElement(By.name("user")).clear();
        wd.findElement(By.name("user")).sendKeys(username);
        wd.findElement(By.name("pass")).click();
        wd.findElement(By.name("pass")).clear();
        wd.findElement(By.name("pass")).sendKeys(password);
        wd.findElement(By.xpath("//input[@value='Login']")).click();
    }

    protected void initContactCreation() {
        wd.findElement(By.linkText("add new")).click();
    }

    protected void fillContactForm(ContactData data) {
        input("firstname", data.getFirstname());
        input("lastname", data.getLastname());
        input("address", data.getAddress());
        input("home", data.getHomephone());
        input("mobile", data.getMobilephone());
        input("work", data.getWorkphone());
        input("email", data.getEmail());
    }

    private void input(String locator, String text) {
        wd.findElement(By.name(locator)).click();
        wd.findElement(By.name(locator)).clear();
        wd.findElement(By.name(locator)).sendKeys(text);
    }

    protected void submitContactCreation() {
        wd.findElement(By.xpath("//div[@id='content']/form/input[19]")).click();
    }

    protected void selectContact() {
        wd.findElement(By.name("selected[]")).click();
    }

    protected void deleteSelectedContacts() {
        wd.findElement(By.name("delete")).click();
    }

    protected void returnToHomePage() {
        wd.findElement(By.linkText("home page")).click();
    }

    protected void gotoGroupPage() {
        wd.findElement(By.linkText("groups")).click();
    }

    protected void initGroupCreation() {
        wd.findElement(By.name("new")).click();
    }

    protected void fillGroupForm(GroupData group) {
        input("group_name", group.getName());
        input("group_header", group.getHeader());
        input("group_footer", group.getFooter());
    }

    protected void submitGroupCreation() {
        wd.findElement(By.name("submit")).click();
    }

    protected void selectGroup() {
        wd.findElement(By.name("selected[]")).click();
    }

    protected void deleteSelectedGroups() {
        wd.findElement(By.name("delete")).click();
    }

    protected void returnToGroupPage() {
        wd.findElement(By.linkText("group page")).click();
    }
}