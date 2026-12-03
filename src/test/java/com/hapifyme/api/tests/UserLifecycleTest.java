package com.hapifyme.api.tests;

import com.hapifyme.api.models.RegisterRequest;
import com.hapifyme.api.models.LoginRequest;
import com.hapifyme.api.models.UpdateProfileRequest;
import com.hapifyme.api.models.AuthResponse;
import com.hapifyme.api.models.UserProfile;

import com.hapifyme.api.utils.ConfigManager;
import com.hapifyme.api.utils.DataGenerator;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserLifecycleTest {

    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String token;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = ConfigManager.getBaseUrl();

        email = DataGenerator.generateEmail();
        password = DataGenerator.generatePassword();
        firstName = DataGenerator.generateFirstName();
        lastName = DataGenerator.generateLastName();
    }

    @Test
    public void userLifecycleTest() {

        // STEP 1: REGISTER

        RegisterRequest registerRequest =
                new RegisterRequest(
                        firstName,
                        lastName,
                        email,
                        password
                );

        Response registerResponse =
                given()
                        .contentType(ContentType.JSON)
                        .body(registerRequest)
                        .when()
                        .post("/auth/register");

        System.out.println("REGISTER RESPONSE:");
        System.out.println(registerResponse.asPrettyString());

        Assert.assertEquals(
                registerResponse.statusCode(),
                201,
                "Registration failed"
        );

        AuthResponse registrationData =
                registerResponse.as(AuthResponse.class);

        Assert.assertNotNull(
                registrationData.getToken(),
                "Registration token is missing"
        );

        // STEP 2: LOGIN

        LoginRequest loginRequest =
                new LoginRequest(email, password);

        Response loginResponse =
                given()
                        .contentType(ContentType.JSON)
                        .body(loginRequest)
                        .when()
                        .post("/auth/login");

        Assert.assertEquals(
                loginResponse.statusCode(),
                200,
                "Login failed"
        );

        AuthResponse authResponse =
                loginResponse.as(AuthResponse.class);

        token = authResponse.getToken();

        Assert.assertNotNull(
                token,
                "Bearer token is missing"
        );

        // STEP 3: READ PROFILE

        Response profileResponse =
                given()
                        .auth()
                        .oauth2(token)
                        .when()
                        .get("/auth/me");

        Assert.assertEquals(
                profileResponse.statusCode(),
                200,
                "Profile retrieval failed"
        );

        UserProfile profile =
                profileResponse.as(UserProfile.class);

        Assert.assertNotNull(
                profile.getUser(),
                "User profile is missing"
        );

        Assert.assertEquals(
                profile.getUser().getEmail(),
                email,
                "Email does not match"
        );

        Assert.assertEquals(
                profile.getUser().getFirstName(),
                firstName,
                "First name does not match"
        );

        Assert.assertEquals(
                profile.getUser().getLastName(),
                lastName,
                "Last name does not match"
        );

        // STEP 4: UPDATE PROFILE

        String updatedFirstName = "UpdatedFirstName";
        String updatedLastName = "UpdatedLastName";

        UpdateProfileRequest updateRequest =
                new UpdateProfileRequest(
                        updatedFirstName,
                        updatedLastName
                );

        Response updateResponse =
                given()
                        .auth()
                        .oauth2(token)
                        .contentType(ContentType.JSON)
                        .body(updateRequest)
                        .when()
                        .put("/users/profile");

        Assert.assertEquals(
                updateResponse.statusCode(),
                200,
                "Profile update failed"
        );

        // Verify updated profile

        Response updatedProfileResponse =
                given()
                        .auth()
                        .oauth2(token)
                        .when()
                        .get("/auth/me");

        Assert.assertEquals(
                updatedProfileResponse.statusCode(),
                200
        );

        UserProfile updatedProfile =
                updatedProfileResponse.as(UserProfile.class);

        Assert.assertEquals(
                updatedProfile.getUser().getFirstName(),
                updatedFirstName
        );

        Assert.assertEquals(
                updatedProfile.getUser().getLastName(),
                updatedLastName
        );

        // STEP 5: DELETE ACCOUNT

        Response deleteResponse =
                given()
                        .auth()
                        .oauth2(token)
                        .when()
                        .post("/users/close-account");

        Assert.assertEquals(
                deleteResponse.statusCode(),
                200,
                "Account deletion failed"
        );

        // STEP 6: VERIFY ACCOUNT IS CLOSED

        Response closedAccountResponse =
                given()
                        .auth()
                        .oauth2(token)
                        .when()
                        .get("/auth/me");

        Assert.assertEquals(
                closedAccountResponse.statusCode(),
                403,
                "Closed account should not be able to access profile"
        );
    }
}

