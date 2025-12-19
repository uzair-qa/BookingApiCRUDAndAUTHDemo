package api.endpoints;

import api.payload.Auth;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;


public class AuthEndpoints {

	public static Response createToken(Auth payload) {
		return given()
				.contentType(ContentType.JSON)
				.body(payload)
			.when()
				.post("https://restful-booker.herokuapp.com/auth");
	}
}
