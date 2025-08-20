package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.*;
import utils.ApiUtils;
import java.util.HashMap;
import java.util.Map;

@Epic("API Automation")
@Feature("Products")
@Story("Search product")
public class FormDataTest extends BaseTest {

    @Description("Validate /searchProduct returns results for query")
    @Test
    public void testSearchProduct() {
        Map<String, String> params = new HashMap<>();
        params.put("search_product", "shirt");

        Response response = ApiUtils.postForm("/searchProduct", params);

        response.prettyPrint();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.asString().contains("shirt"));
    }
}