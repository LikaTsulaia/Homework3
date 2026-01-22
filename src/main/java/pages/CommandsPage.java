package pages;
import org.openqa.selenium.By;
public class CommandsPage {

    public final By enableButton  = By.xpath("//button[contains(text(),'Enable')]");
    public final By disableButton = By.xpath("//button[contains(text(),'Disable')]");

    public final By inputField  = By.cssSelector("#input-example input");
    public final By messageText = By.id("message");

    public final By columnA = By.id("column-a");
    public final By columnB = By.id("column-b");
}