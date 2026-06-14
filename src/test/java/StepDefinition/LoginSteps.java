package StepDefinition;


import Utils.CommonMethods;

import static Utils.PageInitializer.loginPage;

public class LoginSteps extends CommonMethods {
    @When("the user opens the browser and navigates to the login page")
    public void navigateToLogin() {
        // Handled globally by Hooks @Before initialization
    }
    @When("the user enters {string} as username and {string} as password")
    public void enterCredentials(String username, String password) {
        sendText(loginPage.usernameField, username);
        sendText(loginPage.passwordField, password);
    }
    @And("clicks the login button")
    public void clickLogin() {
            click(loginPage.loginButton);
        }
        @Then("the user should see the error message {string} near the username field")
        public void verifyUsernameError(String expectedMessage) {
            Assert.assertEquals(loginPage.usernameFieldError.getText(), expectedMessage);
        }

        @Then("the user should see the error message {string} near the password field")
        public void verifyPasswordError(String expectedMessage) {
            Assert.assertEquals(loginPage.passwordFieldError.getText(), expectedMessage);
        }

        @Then("the user should see the error message {string} displayed")
        public void verifyMainError(String expectedMessage) {
            Assert.assertEquals(loginPage.mainErrorMessage.getText(), expectedMessage);
        }

        @And("the system should allow the user to clear inputs and try again")
        public void clearAndVerifyRetry() {
            loginPage.usernameField.clear();
            loginPage.passwordField.clear();
            Assert.assertTrue(loginPage.usernameField.isEnabled());
        }
}



