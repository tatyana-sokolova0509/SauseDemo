import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class FirstLoginTest {

    @Test
    public void firstLogin() {
        //открыть браузер
        //зайдем на сайт https://www.saucedemo.com/

        WebDriver browser = new ChromeDriver();
        /*тип переменной WebDriver, browser - имя переменной, далее new и выбираем значение*/
        browser.get("https://www.saucedemo.com/"); //открыть сайт: переменная .get("ссылка в String")


        browser.quit(); //закрыть всё, весь браузер

    }
}
