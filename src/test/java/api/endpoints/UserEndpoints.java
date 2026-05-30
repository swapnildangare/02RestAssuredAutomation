package api.endpoints;

import static io.restassured.RestAssured.*;
import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndpoints {

    // Create User Method
    public static Response createUser(User payload) {
        Response response = given()
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON)
            .body(payload)
        .when()
            .post(Roots.post_url);
            
        return response;
    }

    // Read User Method
    public static Response readUser(String username) {
        Response response = given()
            .pathParam("username", username)
        .when()
            .get(Roots.get_url);
            
        return response;
    }

    // Update User Method
    public static Response updateUser(String username, User payload) {
        Response response = given()
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON)
            .pathParam("username", username)
            .body(payload)
        .when()
            .put(Roots.update_url);
            
        return response;
    }

    // Delete User Method
    public static Response deleteUser(String username) {
        Response response = given()
            .pathParam("username", username)
        .when()
            .delete(Roots.delete_url);
            
        return response;
    }
}
