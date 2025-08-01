import base.BaseTest;
import org.openqa.selenium.By;
import pages.BoardPage;
import pages.LoginPage;
import pages.MainPage;
import org.testng.annotations.Test;

public class ListTests extends BaseTest {
    LoginPage loginPage = new LoginPage();
    MainPage mainPage = new MainPage();
    BoardPage boardPage = new BoardPage();

    @Test(description = "TC001 Liste Oluşturma", priority = 1)
    public void CreateList() {
        // Login adımım
        loginPage.sendKeysEmail(email)
                .clickDevamButton();
        sleep(2);
        loginPage.sendKeysPassword(password)
                .clickLoginButton();
        //Login adımım
        sleep(2);
        mainPage.waitForAvatar();
        assertEquals(mainPage.getAccountInfo(), "Feyza Nur Demir (feyzanurdemir1)");
        mainPage.clickBoard();
        sleep(2);
        boardPage.clickAddAnotherList();
        sleep(2);
        boardPage.sendKeysListName(listname);
        boardPage.clickAddList();
        sleep(2);
        assertEquals(boardPage.getListNameInfo(), listname);

    }

    @Test(description = "TC002 Liste Kopyalama",priority = 2)
    public void CopyList() {
        // Login adımım
        loginPage.sendKeysEmail(email)
                .clickDevamButton();
        sleep(2);
        loginPage.sendKeysPassword(password)
                .clickLoginButton();
        //Login adımım
        sleep(2);
        mainPage.waitForAvatar();
        assertEquals(mainPage.getAccountInfo(), "Feyza Nur Demir (feyzanurdemir1)");
        mainPage.clickBoard();
        sleep(2);
        boardPage.clickListEdit();
        boardPage.clickListCopy();
        boardPage.clickListCopyButton();
        sleep(2);
        assertEquals(boardPage.getListNameInfo(), listname);

    }

    @Test(description = "TC003 Liste Silme",priority = 3)
    public void DeleteList() {
        // Login adımım
        loginPage.sendKeysEmail(email)
                .clickDevamButton();
        sleep(2);
        loginPage.sendKeysPassword(password)
                .clickLoginButton();
        //Login adımım
        sleep(2);
        mainPage.waitForAvatar();
        assertEquals(mainPage.getAccountInfo(), "Feyza Nur Demir (feyzanurdemir1)");
        mainPage.clickBoard();
        sleep(2);
        boardPage.clickListEdit();
        boardPage.clickListArchive();
        boardPage.clickMenu();
        boardPage.clickArchive();
        boardPage.clickListView();
        boardPage.clickTrash();
        boardPage.clickDeleteButton();
    }
}

