package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;

public class Filedownloadpage {

    public void openFileDownloadPage() throws InterruptedException{

        $(By.xpath("//*[text()='File Download']")).click();
    }
    public void downloadFile(){
       // $(By.linkText(filename)).click();
        // Get all download links
        ElementsCollection downloadLinks = $$x("//div[@id='content']//a");

        // Check how many links exist
        System.out.println("Total links found: " + downloadLinks.size());

        // Outer loop - only one cycle (click first 10 and come back)
        for (int cycle = 1; cycle <= 1; cycle++) {
            System.out.println("Cycle " + cycle + " started...");

            // Click first 10 elements (or less if total < 10)
            for (int i = 0; i < 10 && i < downloadLinks.size(); i++) {
                try {
                    SelenideElement link = downloadLinks.get(i);
                    String fileName = link.getText();
                    link.scrollTo().click();
                    System.out.println("Clicked: " + fileName);
                    Thread.sleep(1000); // short pause between clicks
                } catch (Exception e) {
                    System.out.println("Error clicking link " + (i + 1) + ": " + e.getMessage());
                }
            }

            System.out.println("Completed first 10 clicks. Returning to start...");
        }

        System.out.println("Loop completed and exited successfully.");


    }
}
