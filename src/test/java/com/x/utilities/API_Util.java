package com.x.utilities;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import java.util.HashMap;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class API_Util {

    public static String getToken(String email,String password){

        JsonPath jsonPath =  given()
                .accept(ContentType.JSON)
                .queryParam("email", email)
                .queryParam("password", password)
                .when()
                .get("/sign") //login
                .then()
                .statusCode(200)
                .extract().jsonPath();

        String accessToken = jsonPath.getString("accessToken"); //token

        return "Bearer "+accessToken;
    }

    public static String getTokenByRole(String role) {
        String email = "";
        String password = "";

        switch (role) {
            case "x":
                email = ConfigurationReader.getProperty("x_email");
                password = ConfigurationReader.getProperty("x_password");
                break;

            case "y-member":
                email = ConfigurationReader.getProperty("y_email");
                password = ConfigurationReader.getProperty("y_password");
                break;
            case "z-leader":
                email = ConfigurationReader.getProperty("z_email");
                password = ConfigurationReader.getProperty("z_password");
                break;
            default:
                throw new RuntimeException("Invalid Role Entry :\n>> " + role +" <<");
        }

        Map<String, String> credentials = new HashMap<>();
        credentials.put("email", email);
        credentials.put("password", password);

        String accessToken = given()
                .queryParams(credentials)
                .when().get( "/sign").path("accessToken");

        return  "Bearer " + accessToken;

    }
}
