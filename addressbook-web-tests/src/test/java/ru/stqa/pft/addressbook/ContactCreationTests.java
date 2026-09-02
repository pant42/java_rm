package ru.stqa.pft.addressbook;

import org.testng.annotations.Test;

public class ContactCreationTests extends TestBase {

    @Test
    public void testContactCreation() throws Exception {
        initContactCreation();
        fillContactForm(new ContactData(
                "firstname",
                "lastname",
                "address",
                "11111",
                "22222222",
                "333",
                "a@a.aa"
        ));
        submitContactCreation();
        returnToHomePage();
    }
}