package api.test;

import api.actions.UserAction;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import payloads.User;
import payloads.UserResponse;
import utils.DataProviderUtils;
import utils.JacksonUtils;

import java.util.Map;

public class UserTestClass extends BaseTest{
    User user;
    @BeforeClass
    public void setup(){
         user = new User();
         user.setId(1);
         user.setUsername("test123");
         user.setPassword("abc@123");
         user.setFirstName("test12");
         user.setUserStatus(1);
         user.setEmail("abc@gmail.com");
         user.setLastName("Test23");
         user.setPhone("8978787");
    }

    @Test(priority = 1)
    public void testCreateUser(){
       Response response = UserAction.createUser(user);
       response.then().log().all();
       Assert.assertEquals(response.getStatusCode(),200);
    }

    @Test(priority = 2)
    public void testGetUser(){
        Response response = UserAction.getUser(user.getUsername());
        System.out.println(response.getBody().prettyPrint());
        Assert.assertEquals(response.getStatusCode(),200);
    }

    @Test(priority = 3)
    public void testUpdateUser(){
        user.setLastName("updatedLastName");
        Response response = UserAction.updateUser(user,user.getUsername());
        System.out.println(response.getBody().prettyPrint());
        Assert.assertEquals(response.getStatusCode(),200);
        Response response2 = UserAction.getUser(user.getUsername());
        response2.then().log().all();
    }

    @Test(priority = 4)
    public void testDeleteUser(){
        Response response = UserAction.deleteUser(user.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);
    }

    @Test(dataProvider = "userData", dataProviderClass = DataProviderUtils.class)
    public void testCreateUser(Map<String, String> rowData) {
        // Map CSV data to User POJO
        User user = new User();
        user.setId(Integer.parseInt(rowData.get("id")));
        user.setUsername(rowData.get("username"));
        user.setPassword(rowData.get("password"));
        user.setFirstName(rowData.get("firstName"));
        user.setLastName(rowData.get("lastName"));
        user.setEmail(rowData.get("email"));
        user.setPhone(rowData.get("phone"));
        user.setUserStatus(Integer.parseInt(rowData.get("userStatus")));

        // Make API call
        Response response = UserAction.createUser(user);
        response.then().log().all();
        UserResponse userResponse = JacksonUtils.fromJson(response.asString(), UserResponse.class);
        // Validate response
        Assert.assertEquals(response.getStatusCode(), 200, "User creation failed for: " + user.getUsername());
        Assert.assertEquals(userResponse.getCode(),200);
    }
}
