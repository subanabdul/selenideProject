package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.codeborne.selenide.Selenide.$;

public class CheckboxPage {

    public void openCheckboxPage() {
        $(By.xpath("//*[text()='Checkboxes']")).click();
    }

    public void selectCheckbox (int index) {

        $(By.xpath("(//input[@type='checkbox'])["+ index +"]")).click();
        $(By.xpath("(//input[@type='checkbox'])["+ index +"]")).click();
    }

}
