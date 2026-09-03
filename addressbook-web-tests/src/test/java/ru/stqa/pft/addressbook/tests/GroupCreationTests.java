package ru.stqa.pft.addressbook.tests;

import org.testng.annotations.Test;
import ru.stqa.pft.addressbook.model.GroupData;
import ru.stqa.pft.addressbook.TestBase;

public class GroupCreationTests extends TestBase {

    @Test
    public void testGroupCreation() throws Exception {
        app.group().gotoGroupPage();
        app.group().initGroupCreation();
        app.group().fillGroupForm(new GroupData(
                "name",
                "header",
                "footer"
        ));
        app.group().submitGroupCreation();
        app.group().returnToGroupPage();
    }
}