package utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.util.Map;

public class ApiUtils {

    public static Response get(String endpoint) {
        return RestAssured.get(endpoint);
    }

    public static Response postForm(String endpoint, Map<String, String> formParams) {
        return RestAssured
                .given()
                .contentType(ContentType.URLENC)
                .formParams(formParams)
                .post(endpoint);
    }

    public static Response postJson(String endpoint, Object body) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(body)
                .post(endpoint);
    }
}
