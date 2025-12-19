package api.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.AuthEndpoints;
import api.endpoints.BookingEndpoints;
import api.payload.Auth;
import api.payload.Booking;
import api.payload.BookingDates;
import io.restassured.response.Response;

public class BookingCRUDTest {

	String token;
	int bookingId;
	
	@Test(priority = 1)
	public void generateTokenTest() {
		Auth auth = new Auth();
		auth.setUsername("admin");
		auth.setPassword("password123");
		
		Response response = AuthEndpoints.createToken(auth);
		response.then().log().all();
		
		Assert.assertEquals(response.statusCode(), 200);
		token = response.jsonPath().getString("token");
	}
	
	@Test(priority = 2)
	public void createBookingTest() {
		BookingDates dates = new BookingDates();
		dates.setCheckin("2025-01-01");
		dates.setCheckout("2025-01-05");
		
		Booking booking = new Booking();
		booking.setFirstname("Uzair");
		booking.setLastname("Khan");
		booking.setTotalprice(1200);
		booking.setDepositpaid(true);
		booking.setBookingDates(dates);
		booking.setAdditionalneeds("Breakfast");
		
		Response response = BookingEndpoints.createBooking(booking);
		response.then().log().all();
		
		Assert.assertEquals(response.statusCode(), 200);
		bookingId = response.jsonPath().getInt("bookingid");
		
	}
	
	@Test(priority = 3)
	public void getBookingTest() {
		Response response = BookingEndpoints.getBooking(bookingId);
		response.then().log().all();
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertEquals(response.jsonPath().getString("firstname"), "Uzair");
	}
	
	@Test(priority = 4)
	public void updateBookingTest() {
		BookingDates dates = new BookingDates();
		dates.setCheckin("2025-02-01");
		dates.setCheckout("2025-02-10");
		
		Booking booking = new Booking();
		booking.setFirstname("Uzair");
		booking.setLastname("Khan");
		booking.setTotalprice(1500);
		booking.setDepositpaid(true);
		booking.setBookingDates(dates);
		booking.setAdditionalneeds("Lunch");
		
		Response response = BookingEndpoints.updateBooking(bookingId, booking, token);
		response.then().log().all();
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertEquals(response.jsonPath().getString("additionalneeds"), "Lunch");
	}
	
	@Test(priority = 5)
	public void deleteBookingTest() {
		Response response = BookingEndpoints.deleteBooking(bookingId, token);
		response.then().log().all();
		
		Assert.assertEquals(response.statusCode(), 201);
	}
}












