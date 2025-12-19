package api.endpoints;

import api.payload.Booking;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class BookingEndpoints {

	public static Response createBooking(Booking payload) {
		return given()
				.contentType(ContentType.JSON)
				.body(payload)
			.when()
				.post("https://restful-booker.herokuapp.com/booking");
	}
	
	public static Response getBooking(int bookingId) {
		return when()
				.get("https://restful-booker.herokuapp.com/booking/" + bookingId);
	}
	
	public static Response updateBooking(int bookingId, Booking payload, String token) {
		return given()
				.contentType(ContentType.JSON)
				.header("Cookie", "token=" + token)
				.body(payload)
			.when()
				.put("https://restful-booker.herokuapp.com/booking/" + bookingId);
	}
	
	public static Response deleteBooking(int bookingId, String token) {
		return given()
				.header("Cookie", "token=" + token)
			.when()
				.delete("https://restful-booker.herokuapp.com/booking/" + bookingId);
	}
}
