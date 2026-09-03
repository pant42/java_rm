package ru.stqa.pft.addressbook.appmanager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.stqa.pft.addressbook.model.ContactData;

public class ContactHelper {

    private final WebDriver wd;

    public ContactHelper(ApplicationManager app) {
        wd = app.getDriver();
    }

    public void initContactCreation() {
        wd.findElement(By.linkText("add new")).click();
    }

    public void fillContactForm(ContactData data) {
        input("firstname", data.getFirstname());
        input("lastname", data.getLastname());
        input("address", data.getAddress());
        input("home", data.getHomephone());
        input("mobile", data.getMobilephone());
        input("work", data.getWorkphone());
        input("email", data.getEmail());
    }

    public void submitContactCreation() {
        wd.findElement(By.xpath("//div[@id='content']/form/input[19]")).click();
    }

    public void selectContact() {
        wd.findElement(By.name("selected[]")).click();
    }

    public void deleteSelectedContacts() {
        wd.findElement(By.name("delete")).click();
    }

    public void returnToHomePage() {
        wd.findElement(By.linkText("home page")).click();
    }

    private void input(String locator, String text) {
        wd.findElement(By.name(locator)).click();
        wd.findElement(By.name(locator)).clear();
        wd.findElement(By.name(locator)).sendKeys(text);
    }
}
