package api.actions;

import api.endpoints.Routes;
import payloads.User;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserAction {

    public static Response createUser(User payload){
        return RestAssured.given().contentType(ContentType.JSON).accept(ContentType.JSON)
                .body(payload)
                .when().post(Routes.postUrl);
    }

    public static Response getUser(String userName){
        return RestAssured.given().accept(ContentType.JSON).pathParam("username", userName)
                .when().get(Routes.getUrl);
    }

    public static Response updateUser(User payload, String userName){
        return RestAssured.given().contentType(ContentType.JSON).accept(ContentType.JSON)
                .body(payload).pathParam("username", userName)
                .when().put(Routes.updateUrl);
    }

    public static Response deleteUser(String userName){
        return RestAssured.given().accept(ContentType.JSON).pathParam("username", userName)
                .when().delete(Routes.deleteUrl);
    }
}
