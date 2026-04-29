import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import javax.xml.transform.Source;
import java.util.List;

public class Homework {
    WebDriver wd;

    @BeforeClass
    public void setUp() {
        wd = new ChromeDriver();
        wd.get("https://telranedu.web.app/login");

    }

    @Test
    public void classwork(){
        //parent
        WebElement el = wd.findElement(By.xpath("//h1/parent::*"));
        WebElement e1l = wd.findElement(By.xpath("//h1/parent::div"));
        WebElement el2 = wd.findElement(By.xpath("//h1/.."));

        WebElement el22 = wd.findElement(By.xpath("//h1/.."));
        WebElement el25 = wd.findElement(By.xpath("//h1/.."));

        //ancestor
        WebElement el3 = wd.findElement(By.xpath("//h1/ancestor::*"));
        WebElement el4 = wd.findElement(By.xpath("//h1/ancestor::div"));
        WebElement el5 = wd.findElement(By.xpath("//h1/ancestor::div[1]"));

        //ancestor-or-self
        WebElement el6 = wd.findElement(By.xpath("//h1/ancestor-or-self::*"));
        List<WebElement> list = wd.findElements(By.xpath("//h1/ancestor-or-self::*"));

        //following-sibling
        WebElement el7 = wd.findElement(By.xpath("//h1/following-sibling::a"));
        List<WebElement> list1 = wd.findElements(By.xpath("h1/following-sibling::a"));

        //preceding-sibling
        WebElement el8 = wd.findElement(By.xpath("//a[3]/preceding-sibling::a[2]"));
        List<WebElement> list2 = wd.findElements(By.xpath("//a[3]/preceding-sibling::*"));

    }


    @Test
    public void classwork2(){
        WebElement button = wd.findElement(By.cssSelector("[name='login']"));
        String text = button.getText();
        System.out.println(text);

        WebElement form = wd.findElement(By.xpath("//form"));
        String textForm = form.getText();
        System.out.println("***************************");
        System.out.println(textForm);

        WebElement html = wd.findElement(By.tagName("html"));
        String textAll = html.getText();
        System.out.println("***************************");
        System.out.println(textAll);

        WebElement br = wd.findElement(By.tagName("br"));
        System.out.println("***************************");
        System.out.println("text br--->" + br.getText());



    }

    @Test
    public void cssLocators(){
        //by tagName
        WebElement div = wd.findElement(By.tagName("div"));
        WebElement div1 = wd.findElement(By.cssSelector("div"));
        WebElement div2 = wd.findElement(By.xpath("//div"));

        WebElement h1 = wd.findElement(By.tagName("h1"));
        WebElement h1_css = wd.findElement(By.cssSelector("h1"));
        WebElement h1_xp = wd.findElement(By.xpath("//h1"));


        List<WebElement> button = wd.findElements(By.tagName("button"));
        List<WebElement> button1 = wd.findElements(By.cssSelector(".button"));
        List<WebElement> button2 = wd.findElements(By.xpath("//button"));



        List<WebElement> list = wd.findElements(By.tagName("input"));
        List<WebElement> list1 = wd.findElements(By.cssSelector("input"));
        List<WebElement> list2 = wd.findElements(By.xpath("//input"));

        WebElement a_3_css = wd.findElement(By.cssSelector("a:nth-child(3)"));
        WebElement a_3 = wd.findElement(By.xpath("//a[3]"));



        //by class
        WebElement divlogin = wd.findElement(By.className("navbar-component_nav__1X_4m"));
        WebElement divlogin1 = wd.findElement(By.cssSelector(".login_login__3EHKB"));
        WebElement el2 = wd.findElement(By.xpath("//div[@class='container']"));
        WebElement divlogin2 = wd.findElement(By.xpath("//div[@class='login_login__3EHKB']"));


        //by id
        WebElement nav = wd.findElement(By.id("root"));
        WebElement nav1 = wd.findElement(By.cssSelector("#root"));
        WebElement nav2 = wd.findElement(By.xpath("//*[@id='root']"));


        //by attribute
        WebElement element = wd.findElement(By.cssSelector("[href='/home']"));
        WebElement element1 = wd.findElement(By.xpath("//*[@href='/home']"));
        WebElement element2 = wd.findElement(By.xpath("//*[@placeholder='Password']"));


        //start end contains
        WebElement inputEmail = wd.findElement(By.cssSelector("[placeholder='Email']"));
        WebElement a_4 = wd.findElement(By.xpath("//a[text()='ABOUT']"));
        WebElement a_5 = wd.findElement(By.xpath("//button[text()='Login']"));
        WebElement a_6 = wd.findElement(By.xpath("//h1[text()='PHONEBOOK']"));


        //start
        WebElement inputEmail1 = wd.findElement(By.cssSelector("[placeholder^='Em']"));
        WebElement e19 = wd.findElement(By.xpath("//input[starts-with(@placeholder, 'Pa')]"));

        //end
        WebElement inputEmail2 = wd.findElement(By.cssSelector("[placeholder$='word']"));
        WebElement el21 = wd.findElement(By.xpath("//input[contains(@placeholder,'rd')]"));

        //contains
        WebElement inputEmail4 = wd.findElement(By.cssSelector("[placeholder*='swo']"));
        WebElement el20 = wd.findElement(By.xpath("//input[contains(@placeholder,'ssw')]"));


    }

    @AfterClass
    public void closeUp() {
        //wd.quit();

    }
}
