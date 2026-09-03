package ru.stqa.pft.addressbook.tests;

import org.testng.annotations.Test;
import ru.stqa.pft.addressbook.model.ContactData;
import ru.stqa.pft.addressbook.TestBase;

public class ContactCreationTests extends TestBase {

    @Test
    public void testContactCreation() throws Exception {
        app.contact().initContactCreation();
        app.contact().fillContactForm(new ContactData(
                "firstname",
                "lastname",
                "address",
                "11111",
                "22222222",
                "333",
                "a@a.aa"
        ));
        app.contact().submitContactCreation();
        app.contact().returnToHomePage();
    }
}