package pages;

import base.BaseTest;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage extends BaseTest {


    @Step("Email alanı doldurulur.")
    public LoginPage sendKeysEmail(String text) {
        driver.findElement(By.name("username")).sendKeys(text);
        return this ;
    }
    @Step("Devam butonuna tıklanır.")
    public void clickDevamButton() {
        driver.findElement(By.id("login-submit")).click();
    }

    @Step("Parola alanı doldurulur.")
    public LoginPage sendKeysPassword(String text) {
        driver.findElement(By.name("password")).sendKeys(text);
        return this ;
    }
    @Step("Login butonuna tıklanır.")
    public void clickLoginButton() {
        driver.findElement(By.id("login-submit")).click();
    }

    @Step("Email/Parola Hata Mesajı alınır.")
    public String getErrorMessage(){
        String hataMesaji= driver.findElement(By.cssSelector("[class='css-haw22i']")).getText();
        return hataMesaji ;
    }

    @Step("Hesap Oluşturulur")
    public void clickCreateAccount(){
        driver.findElement(By.id("signup")).click();
    }

    @Step("Email alanı doldurulur.")
    public LoginPage sendKeysSignEmail(String text) {
        driver.findElement(By.name("email")).sendKeys(text);
        return this;
    }

    @Step("Kaydol butonuna tıklanır")
    public void clickSignUp(){
        driver.findElement(By.id("signup-submit")).click();
    }

    @Step("Email Hata Mesajı alınır.")
    public String getEmailErMes() {
        String hataMesaji = driver.findElement(By.id("username-uid1-error")).getText();
        return hataMesaji;
    }

    @Step("Beni Hatırla butonuna tıklanır")
    public void clickBeniHatırla(){
       driver.findElement(By.name("remember")).click();
    }

    @Step("Ana Sayfa Log in butonuna tıklanır")
    public void clickmainLogin(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[data-uuid='MJFtCCgVhXrVl7v9HA7EH_login']"))).click();
        //driver.findElement(By.cssSelector("a[data-uuid='MJFtCCgVhXrVl7v9HA7EH_login']")).click();
    }

    @Step("Ana Sayfa Devam butonuna tıklanır")
    public void clickDevam(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-testid='remember-me-select-account-continue-button']"))).click();
        //driver.findElement(By.cssSelector("button[data-testid='remember-me-select-account-continue-button']")).click();
    }
    @Step
    public void waitForPasswordField() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
    }




}
