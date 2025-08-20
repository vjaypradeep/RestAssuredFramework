package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.*;
import pojos.User;
import utils.ApiUtils;

@Epic("API Automation")
@Feature("Users")
@Story("Create account")
public class JsonPayloadTest extends BaseTest {

    @Description("Validate /createAccount accepts JSON body")
    @Test
    public void testCreateAccount() {
        User user = new User("Alice", "alice@test.com", "mypassword");

        Response response = ApiUtils.postJson("/createAccount", user);

        response.prettyPrint();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.asString().contains("success"));
    }
}