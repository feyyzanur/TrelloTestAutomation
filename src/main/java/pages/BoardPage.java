package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import io.qameta.allure.Step;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BoardPage extends BaseTest {

    @Step("Board bilgisi alınır")
    public String getBoardNameInfo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement boardNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[data-testid='board-name-container']")));
        return boardNameElement.getText();
    }

    @Step("Menüye(...) tıklanır")
    public void clickMenu() {
        driver.findElement(By.cssSelector("button[class='QCfb_k37Q8MX7C PhzBALMp63PY_y ybVBgfOiuWZJtD Yt_v_LmarJM9ZS _St8_YSRMkLv07']")).click();
    }

    @Step("Panoyu Kapat Butonuna tıklanır")
    public void clickCloseBoard() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement deleteButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[.//div[text()='Panoyu Kapat']]")));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", deleteButton);
        deleteButton.click();

        //driver.findElement(By.cssSelector("button[class='H4CRJnSRKY5a_I YYRfNoEtCHWP55 ybVBgfOiuWZJtD _St8_YSRMkLv07']")).click();
    }

    @Step("Kapat Butonuna tıklanır")
    public void clickClose() {
        //driver.findElement(By.cssSelector("button[data-testid='popover-close-board-confirm']")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='popover-close-board-confirm']"))).click();
    }

    @Step("Panoyu Kalıcı Olarak Sil Butonuna tıklanır")
    public void clickDeleteClipBoard() {
        driver.findElement(By.cssSelector("button[data-testid='close-board-delete-board-button']")).click();
    }

    @Step("Sil butonuna tıklanır")
    public void clickDelete() {
        driver.findElement(By.cssSelector("button[data-testid='close-board-delete-board-confirm-button']")).click();
    }

    @Step("+Başka Liste Ekleyin butonuna tıklanır")
    public void clickAddAnotherList() {
        driver.findElement(By.xpath("//button[@data-testid='list-composer-button']")).click();
    }

    @Step("Liste adı alanı doldurulur.")
    public BoardPage sendKeysListName(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@data-testid='list-name-textarea' and @placeholder='Liste adını girin...']"))).sendKeys(text);
        return this;

    }

    @Step("Listeye Ekle butonuna tıklanır")
    public void clickAddList() {
        driver.findElement(By.xpath("//button[@data-testid='list-composer-add-list-button']")).click();
    }

    @Step("Liste ismi bilgisi alınır")
    public String getListNameInfo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement listNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@data-testid='list']//h2[@data-testid='list-name']/button/span)[last()]")));
        return listNameElement.getText();
    }

    @Step("Liste Edit butonuna tıklanır")
    public void clickListEdit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-testid='list'][.//h2[@data-testid='list-name']/button/span[text()='" + listname + "']]//button[@data-testid='list-edit-menu-button']"))).click();
    }

    @Step("Liste Kopyala butonuna tıklanır")
    public void clickListCopy() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement kopyalaButonu = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-testid='list-actions-copy-list-button']")));
        kopyalaButonu.click();
    }

    @Step("Kopya Liste Oluştur butonuna tıklanır")
    public void clickListCopyButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement listcopyButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Liste oluştur']")));
        listcopyButton.click();

    }

    @Step(" Liste Arşivle butonuna tıklanır")
    public void clickListArchive() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement archiveButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='list-actions-archive-list-button']")));
        archiveButton.click();
    }

    @Step(" Arşivlenmiş Öğeler butonuna tıklanır")
    public void clickArchive() {
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[@aria-label='Arşivlenmiş Öğeler']"))) .click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement archive = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[.//span[@aria-label='Arşivlenmiş Öğeler']]")));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", archive);
        archive.click();
    }

    @Step("Liste Görünümüne Geç butonuna tıklanır")
    public void clickListView() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Liste görünümüne geç']"))).click();

    }
    @Step("Çöp Kutusu butonuna tıklanır")
    public void clickTrash() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[@data-testid='TrashIcon']]"))).click();

    }
    @Step("Sil butonuna tıklanır")
    public void clickDeleteButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Sil']"))).click();

    }

}

