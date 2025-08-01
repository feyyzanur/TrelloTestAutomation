import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MainPage;


public class LoginTests extends BaseTest {

    LoginPage loginPage = new LoginPage();
    MainPage mainPage = new MainPage();

    @Test(description = "TC001 - Başarılı Kullanıcı Girişi")
    public void BasariliGiris()  {
        loginPage.sendKeysEmail(email)
                .clickDevamButton();
        sleep(2);
        loginPage.sendKeysPassword(password)
                .clickLoginButton();
        sleep(3);
        assertEquals(mainPage.getAccountInfo(), "Feyza Nur Demir (feyzanurdemir1)");
    }

    @Test(description = "TC002 - Hatalı Kullanıcı Girişi")
    public void BasarisizGiris()  {
        loginPage.sendKeysEmail(email)
                .clickDevamButton();
        sleep(2);
        loginPage.sendKeysPassword("test123456")
                .clickLoginButton();
        sleep(3);
        assertEquals(loginPage.getErrorMessage(),"Hatalı e-posta adresi ve/veya parola. Trello hesabınızı yakın zamanda Atlassian hesabına taşıdıysanız Atlassian hesabınızın parolasını kullanmanız gerekir. İsterseniz oturum açma konusunda yardım da alabilirsiniz.");

    }

    @Test(description = "TC003 - Hesap Oluşturma")
    public void HesapOlusturma()  {
        loginPage.clickCreateAccount();
        sleep(3);
        loginPage.sendKeysSignEmail("waleva6254@7tul.com")
                 .clickSignUp();

    }

    @Test(description = "TC004 -Email Kontrolü")
    public void EmailValidasyonKontrolü()  {
        loginPage.sendKeysEmail("fe")
                .clickDevamButton();
        sleep(1);
        assertEquals(loginPage.getEmailErMes(),"E-posta adresi, \"@\" işaretinden önce ve sonra metin içermelidir");
    }

    @Test(description = "TC005 -Beni Hatırla Checkbox Kontrolü")
    public void BeniHatırlaButonu()  {
        loginPage.sendKeysEmail(email);
        loginPage.clickDevamButton();
        loginPage.waitForPasswordField();

        loginPage.sendKeysPassword(password);
        loginPage.clickBeniHatırla();
        loginPage.clickLoginButton();

        mainPage.waitForAvatar();
        assertEquals(mainPage.getAccountInfo(), "Feyza Nur Demir (feyzanurdemir1)");

        mainPage.clickAvatar();
        mainPage.clickLogout();
        mainPage.clickOturumKapat();

        loginPage.clickmainLogin();
        loginPage.clickDevam();
        sleep(1);
        loginPage.sendKeysPassword(password);

        loginPage.clickLoginButton();
        mainPage.waitForAvatar();
        assertEquals(mainPage.getAccountInfo(), "Feyza Nur Demir (feyzanurdemir1)");
    }
}
