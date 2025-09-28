import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
public class Homework {
    @Test
    void test01_login_success() {
        open("https://www.saucedemo.com/");
        $("#user-name").sendKeys("standard_user");
        $("#password").sendKeys("secret_sauce");
        $("#login-button").click();
        $("body").shouldHave(text("Product"));
    }
    @Test
    void test02_login_wrong_password() {
        open("https://www.saucedemo.com/");
        $("#user-name").sendKeys("standard_user");
        $("#password").sendKeys("1secret_sauce");
        $("#login-button").click();
        $("body").shouldHave(text("Epic sadface: Username and password do not match any user in this service"));;
    }
}
