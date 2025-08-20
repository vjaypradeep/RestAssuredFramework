package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.*;
import utils.ApiUtils;

@Epic("API Automation")
@Feature("Products")
@Story("List products")
public class GetProductsTest extends BaseTest {

    @Description("Validate /productsList returns products with 200")
    @Test
    public void testGetProductsList() {
        Response response = ApiUtils.get("/productsList");

        response.prettyPrint();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.asString().contains("products"));
    }
}