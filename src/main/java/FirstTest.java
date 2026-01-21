import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FirstTest {
    //КРАТНО 3, ВОЗВРАЩАТЬ "кратно 3"
    //КРАТНО 5, ВОЗВРАЩАТЬ "кратно 5"
    //КРАТНО и 3 и 5, ВОЗВРАЩАТЬ "кратно 3 и 5"
    //если ничего, то ВОЗВРАЩАТЬ "fail"

    public String trialCode(int number) {
        if (number % 3 == 0 && number % 5 == 0) {
            return "кратно 3 и 5";
        } else if (number % 5 == 0) {
            return "кратно 5";
        } else if (number % 3 == 0) {
            return "кратно 3";
        } else return "Fail";
    }

    @Test
    public void checkMethod1() {
        String actualResult = trialCode(9);
        assertEquals(actualResult, "кратно 3");
    }

    @Test
    public void checkMethod2() {
        String actualResult = trialCode(25);
        assertEquals(actualResult, "кратно 5");
    }

    @Test
    public void checkMethod3() {
        String actualResult = trialCode(15);
        assertEquals(actualResult, "кратно 3 и 5");
    }

    @Test
    public void checkMethod4() {
        String actualResult = trialCode(11);
        assertEquals(actualResult, "Fail");
    }

    //второй урок
    @Test
    public void firstLogin() {
        //открыть браузер
        //зайдем

        WebDriver browser = new ChromeDriver();

    }


    public static void main(String[] args) {
        String name = "Vladislav";
        String name2 = "Vladislav";
        String name3 = new String("Vladislav");
        String name4 = name2 + ", " + name3;

        System.out.println(name == name2);
        System.out.println(name3 == name2);
        System.out.println(name3.equals(name2));
        System.out.println(name.equals(name2));
    }
    /* ==
    equals */
}




