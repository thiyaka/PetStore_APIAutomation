package endpoints;

import base.Routes;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojo.Pet;

public class PetEndpoint {

	public static Response getPetById(String id) {
		Response response = RestAssured.given().contentType(ContentType.JSON).accept(ContentType.JSON)
				.pathParam("petID", id)

				.when().get(Routes.get_url);

		return response;
	}

	public static Response postPet(Pet payload) {

		Response response = RestAssured.given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)

				.when().post(Routes.post_url);

		return response;

	}

	public static Response putPet(Pet payload) {

		Response response = RestAssured.given().contentType(ContentType.JSON).accept(ContentType.JSON)
				// .pathParam("petID", id)
				.body(payload)

				.when().put(Routes.put_url);

		return response;

	}

	public static Response PostPetById(String id, Pet payload) {

		Response response = RestAssured.given().contentType(ContentType.URLENC).accept(ContentType.JSON)
				.pathParam("petID", id).formParam("name", payload.getName())

				.when().post(Routes.Post_url_UpdateByID);

		return response;
	}

	public static Response DeletePetByID(String id) {

		Response response = RestAssured.given().accept(ContentType.JSON).contentType(ContentType.JSON)
				.pathParam("petID", id)

				.when().delete(Routes.delete_url);

		return response;
	}
}
