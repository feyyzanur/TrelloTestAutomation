import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.BoardPage;


public class BoardTests extends BaseTest {

    LoginPage loginPage = new LoginPage();
    MainPage mainPage = new MainPage();
    BoardPage boardPage = new BoardPage();

    @Test(description = "TC001 - Pano  Oluşturma")
    public void CreateBoard()  {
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
        mainPage.clickCreate();
        mainPage.clickCreateBoard();
        sleep(2);
        mainPage.sendKeysBoardName(boardname);
        mainPage.clickCreate2();
        sleep(2);
        assertEquals(boardPage.getBoardNameInfo(),boardname);

    }

    @Test(description = "TC002 - Pano Arka planı Seçme")
    public void Background()  {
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
        mainPage.clickCreate();
        mainPage.clickCreateBoard();
        sleep(2);
        mainPage.clickColor();
        assertEquals(mainPage.getColorInfo(),"rgba(34, 140, 213, 1)");
        mainPage.getColorInfo();
        sleep(2);
        mainPage.clickColor2();
        assertEquals(mainPage.getColorInfo2(),"rgba(11, 80, 175, 1)");

    }

    @Test(description = "TC003 - Pano Silme")
    public void DeleteBoard()  {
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
        boardPage.clickMenu();
        sleep(2);
        boardPage.clickCloseBoard();
        boardPage.clickClose();
        sleep(2);
        boardPage.clickMenu();
        sleep(2);
        boardPage.clickDeleteClipBoard();
        sleep(2);
        boardPage.clickDelete();




    }
}

