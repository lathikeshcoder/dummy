
package org.example.pageFile;

import net.bytebuddy.asm.Advice;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class HomePage {
     WebDriver driver;
     public HomePage(WebDriver driver) {
            this.driver=driver;
    }
    public  void click_on_login_Button(String name){
         driver.manage().window().maximize();
         WebElement element=driver.findElement(By.id("search-autocomplete-input"));
         element.sendKeys(name);
         element.sendKeys(Keys.ENTER);
    }

    public List<String >retrive_Tiltle() {
       List<WebElement> eleretrive=driver.findElements(By.xpath("(//div[@class='cds-ProductCard-partnerInfo']/following-sibling::div//h3)[position()<=2]"));

        List<String>title=new ArrayList<>();
        for (WebElement var:eleretrive){
            title.add(var.getText());
        }

       List<WebElement>elefooter=driver.findElements(By.xpath("(//div[@class='cds-CommonCard-metadata']//p)[position()<=2]"));
        for (WebElement var:elefooter){
            title.add(var.getText());
        }
        return  title;
     }

    public void ClickOnLearning() {
         driver.findElement(By.xpath("//a[@data-testid='home-logo']")).click();
         WebElement click_On_Learning=driver.findElement(By.partialLinkText("Language Learning"));
         click_On_Learning.click();
    }
}

