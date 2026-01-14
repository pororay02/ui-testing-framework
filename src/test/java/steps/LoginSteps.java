package steps;

import io.cucumber.java.en.*;
import static org.junit.Assert.*;

public class LoginSteps {

    String actualMessage;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        System.out.println("Navigating to login page...");
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String user, String pass) {
        if (user.equals("validUser") && pass.equals("validPass")) {
            actualMessage = "SUCCESS";
        } else if (user.isEmpty() || pass.isEmpty()) {
            actualMessage = "Fields cannot be empty";
        } else {
            actualMessage = "Invalid credentials";
        }
    }

    @Then("login should be successful")
    public void login_should_be_successful() {
        assertEquals("SUCCESS", actualMessage);
    }

    @Then("login should fail with message {string}")
    public void login_should_fail_with_message(String expectedMessage) {
        assertEquals(expectedMessage, actualMessage);
    }

}
