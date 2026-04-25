import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class Homework {
    WebDriver wd;

    @BeforeClass
    public void setUp() {
        wd = new ChromeDriver();
        wd.get("https://telranedu.web.app/login");

    }

    @Test
    public void cssLocators(){
        //by tagName
        WebElement div = wd.findElement(By.tagName("div"));
        WebElement div1 = wd.findElement(By.cssSelector("div"));

        List<WebElement> button = wd.findElements(By.tagName("button"));
        List<WebElement> button1 = wd.findElements(By.cssSelector(".button"));

        List<WebElement> list = wd.findElements(By.tagName("input"));
        List<WebElement> list1 = wd.findElements(By.cssSelector("input"));

        //by class
        WebElement divlogin = wd.findElement(By.className("navbar-component_nav__1X_4m"));
        WebElement divlogin1 = wd.findElement(By.cssSelector(".login_login__3EHKB"));

        //by id
        WebElement nav = wd.findElement(By.id("root"));
        WebElement nav1 = wd.findElement(By.cssSelector("#root"));

        //by attribute
        WebElement element = wd.findElement(By.cssSelector("[href='/home']"));

        //start end contains
        WebElement inputEmail = wd.findElement(By.cssSelector("[placeholder='Email']"));
        //start
        WebElement inputEmail1 = wd.findElement(By.cssSelector("[placeholder^='Email']"));
        //end
        WebElement inputEmail2 = wd.findElement(By.cssSelector("[placeholder$='Password']"));
        //contains
        WebElement inputEmail4 = wd.findElement(By.cssSelector("[placeholder*='Password']"));
    }

    @AfterClass
    public void closeUp() {
        wd.quit();

    }
}
