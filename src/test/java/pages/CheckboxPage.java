package pages;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class CheckboxPage {

    public void openCheckboxPage() {
        $(By.xpath("//*[text()='Checkboxes']")).click();
    }
    public void selectCheckbox (int checkboxNumber) {
        $(By.xpath("(//input[@type='checkbox'])["+checkboxNumber+"]")).click();
    }

}
