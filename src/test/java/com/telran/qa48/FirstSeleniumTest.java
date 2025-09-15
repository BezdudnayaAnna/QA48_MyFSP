package com.telran.qa48;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FirstSeleniumTest {
    WebDriver driver; //обьявили драйвер


    //прекондишн бифор метод. то что происходит до теста setUp; перед каждым тестои нужны аннотации
    @BeforeMethod
    public void setUp(){
        driver = new ChromeDriver();//нахидит файл хромдрайвер из папки тулз

        //maximize browser to window
        driver.manage().window().maximize();
        //driver.get("https://www.afisha.ru");
        //driver.get("\"https://www.afisha.ru"); //without history
        driver.navigate().to("https://dveribravo.ru");
        //method navigate with histiory

        //method е явное ожидание, wait all elements on the site to load before starting test
        //устанавливаю время для загрузки всех элементов страницы, прежде чем запустится тест
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://www.yandex.ru");

        driver.navigate().back();


        driver.navigate().forward();
        driver.navigate().refresh();
        

    }
    //test
    @Test
    public void openGoogleTest(){
        System.out.println("Google opened");

    }
    //After method - tearDown
    @AfterMethod//(enabled = false)
    public void tearDown() {
        //driver.quit(); all tabs
        driver.close();// only current tab

    }
}
