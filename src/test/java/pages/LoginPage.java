package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Utils.CommonMethods;

public class LoginPage extends CommonMethods {

        @FindBy(id = "txtUsername")
        public WebElement usernameField;

        @FindBy(id = "txtPassword")
        public WebElement passwordField;

        @FindBy(id = "btnLogin")
        public WebElement loginButton;

        @FindBy(id = "spanMessage")
        public WebElement mainErrorMessage; // Maps to "Invalid credentials"

        @FindBy(xpath = "//input[@id='txtUsername']/following-sibling::span")
        public WebElement usernameFieldError; // Maps to "Required" under username

        @FindBy(xpath = "//input[@id='txtPassword']/following-sibling::span")
        public WebElement passwordFieldError; // Maps to "Required" under password

        public LoginPage() {
            PageFactory.initElements(driver, this);
        }

    }