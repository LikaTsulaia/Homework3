package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DragAndDropPage {

    private final WebDriver driver;

    private final By columnA = By.id("column-a");
    private final By columnB = By.id("column-b");

    public DragAndDropPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("http://the-internet.herokuapp.com/drag_and_drop");
    }

    public int getColumnAY() {
        return driver.findElement(columnA).getLocation().getY();
    }

    public int getColumnBY() {
        return driver.findElement(columnB).getLocation().getY();
    }
}