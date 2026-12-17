import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;

public class JsonAPI {

    @Test
    public void testJSON(){

        // given() --> all input details
        //when() ---> submit api --resource http method
        //then --> validate rersponse

        RestAssured.baseURI = "https://rahulshettyacademy.com";
      String response =   given().log().all().queryParam("key","qaclick123").
              header("Content-Type","application/json").
        body(Payload.addPlace()).when().post("/maps/api/place/add/json").
                then().log().all().assertThat().statusCode(200).
                body("scope",equalTo("APP")).extract().response().asString();

      JsonPath js = new JsonPath(response);
      String placeId = js.getString("place_id");
      System.out.println("place id is "+placeId);

      //update place

        given().log().all().queryParam("key","qaclick123").
                header("Content-Type","application/json").
                body("{\n" +
                        "\"place_id\":\""+placeId+"\",\n" +
                        "\"address\":\"70 Summer walk, USA\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}").when().put("/maps/api/place/update/json").
                then().assertThat().statusCode(200);

// get place
       String getPlace =  given().log().all().queryParam("key","qaclick123").
                queryParam("place_id",placeId).
                header("Content-Type","application/json").
                when().get("/maps/api/place/get/json").then().extract().response().asString();

       System.out.println("get place is "+getPlace);

       //delete place
       String deleteRes = given().log().all().queryParam("key","qaclick123").
                header("Content-Type","application/json").
                body("{\n" +
                        "    \"place_id\":\""+placeId+"\"\n" +
                        "}").when().delete("/maps/api/place/delete/json").then().extract().response().asString();
System.out.println("delete responmse is "+deleteRes);

    }
}
