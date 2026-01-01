package testcase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import endpoints.PetEndpoint;
import io.restassured.response.Response;
import pojo.Category;
import pojo.Pet;
import pojo.Tag;
import utils.RandomUtil;

public class PetTest {

	Pet petPayload;
	Category category;
	Tag tag;
	String petId;
	public Properties p;

	@BeforeMethod
	public void setupPetRequest() throws IOException {

		FileReader file = new FileReader("./src/main/resources/configs/config.properties");
		p = new Properties();
		p.load(file);

		String name = RandomUtil.generateName(Integer.parseInt(p.getProperty("nameSize")));
		int id = RandomUtil.generateid(Integer.parseInt(p.getProperty("min_id")),
				Integer.parseInt(p.getProperty("max_id")));

		category = new Category();
		category.setId(id);
		category.setName(name);

		tag = new Tag();
		tag.setId(id);
		tag.setName(name);

		List<Tag> tags = Arrays.asList(tag);

		petPayload = new Pet();
		petPayload.setId(id);
		petPayload.setName(name);
		petPayload.setStatus("available");
		petPayload.setCategory(category);
		petPayload.setTag(tags);
		petPayload.setPhotoUrls(Arrays.asList("dog.com"));

	}

	@Test(priority = 0)
	public void testPostPet() {

		Response response = PetEndpoint.postPet(petPayload);

		petId = response.then().log().all().extract().jsonPath().getString("id");
		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 1, dependsOnMethods = "testPostPet")
	public void testgetPetById() {

		// System.out.println("Extacted ID from Payload: "+this.petPayload.getId());

		// Response response= PetEndpoint.getPetById(Integer.parseInt(petId));
		Response response = PetEndpoint.getPetById(petId);
		// Response response= PetEndpoint.getPetById(this.petPayload.getId());

		response.then().log().all();

		// System.out.println(response.getBody().asString());

		Assert.assertEquals(response.getStatusCode(), 200);

	}

	@Test(priority = 2, dependsOnMethods = "testPostPet", enabled = false)
	public void testUpdatePet() {

		Response response = PetEndpoint.putPet(petPayload);

		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);

	}

	@Test(priority = 3, dependsOnMethods = "testPostPet", enabled = true)
	public void testUpdatePetByID() {

		Response response = PetEndpoint.PostPetById(petId, petPayload);

		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority = 4, dependsOnMethods = "testPostPet", enabled = true)
	public void testDeleteByID() {
		
		Response response= PetEndpoint.DeletePetByID(petId);
		
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}

}
