package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;



public class MainPage extends BaseTest {

    @Step("Hesap bilgisi alınır")
    public String getAccountInfo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement avatar = driver.findElement(By.cssSelector("div[data-testid='header-member-menu-avatar']"));
        return avatar.getAttribute("title");
    }

    @Step("Avatara tıklanır")
    public void clickAvatar() {
        driver.findElement(By.id("header-member-menu-avatar")).click();
    }

    @Step("Logouta tıklanır")
    public void clickLogout() {
        // driver.findElement(By.cssSelector("div[data-testid='account-menu-logout-section']")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div[data-testid='account-menu-logout-section']"))).click();
    }

    @Step("Oturumu kapat butonuna tıklanır")
    public void clickOturumKapat() {
        // driver.findElement(By.id("logout-submit")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("logout-submit"))).click();
    }

    @Step("Avatar Kontrolü")
    public void waitForAvatar() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[data-testid='header-member-menu-avatar']")));
    }

    @Step("Oluştur butonuna tıklanır")
    public void clickCreate() {
         driver.findElement(By.cssSelector("button[data-testid='header-create-menu-button']")).click();
    }

    @Step("Pano oluştur butonuna tıklanır")
    public void clickCreateBoard() {
       //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       //wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-testid='header-create-menu-button']"))).click();
        driver.findElement(By.cssSelector(("button[data-testid='header-create-board-button']"))).click();
    }

    @Step("Pano başlığı alanı doldurulur.")
    public MainPage sendKeysBoardName (String text) {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       // wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[data-testid='create-board-title-input']")));
        driver.findElement(By.cssSelector("input[data-testid='create-board-title-input']")).sendKeys(text);
        return this ;
    }

    @Step("Oluştur butonuna tıklanır.")
    public void  clickCreate2() {
        driver.findElement(By.cssSelector("button[data-testid='create-board-submit-button']")).click();
    }

    @Step("Arka plan rengi seçilir.")
    public void  clickColor() {
        WebElement gorsel1 = driver.findElement(By.cssSelector("button[title='Mavi gradyan']"));
        gorsel1.click();

        sleep(2);
    }
    @Step("Arka plan rengi seçilir2.")
    public void  clickColor2() {

        WebElement gorsel2 = driver.findElement(By.cssSelector("button[title='Koyu mavi gradyan']"));
        gorsel2.click();
        sleep(2);

    }
    @Step("Renk bilgisi alınır")
    public String getColorInfo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement color = driver.findElement(By.cssSelector("div.Emp8ispR6x8N1k"));
        return color.getCssValue("background-color");
    }

    @Step("Renk bilgisi alınır2")
    public String getColorInfo2() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement color2 = driver.findElement(By.cssSelector("div.Emp8ispR6x8N1k"));
        return color2.getCssValue("background-color");
    }

    @Step("Önceden oluşturulmuş bir panoya tıklanır")
    public void  clickBoard() {
        driver.findElement(By.cssSelector("div[class='Dm9SyZvpL8MyK1']")).click();
    }

}

