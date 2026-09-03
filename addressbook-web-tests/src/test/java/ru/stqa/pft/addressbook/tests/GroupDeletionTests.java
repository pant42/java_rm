package ru.stqa.pft.addressbook.tests;

import org.testng.annotations.Test;
import ru.stqa.pft.addressbook.TestBase;

public class GroupDeletionTests extends TestBase {

    @Test
    public void testGroupDeletion() throws Exception {
        app.group().gotoGroupPage();
        app.group().selectGroup();
        app.group().deleteSelectedGroups();
        app.group().returnToGroupPage();
    }
}