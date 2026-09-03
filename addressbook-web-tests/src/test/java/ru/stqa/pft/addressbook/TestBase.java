package ru.stqa.pft.addressbook;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import ru.stqa.pft.addressbook.appmanager.ApplicationManager;

public class TestBase {

    protected ApplicationManager app;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        app = new ApplicationManager();
        app.init();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() throws Exception {
        app.stop();
    }
}