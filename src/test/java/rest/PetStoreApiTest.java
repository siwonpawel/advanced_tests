package rest;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import io.restassured.response.Response;
import rest.api.PetApi;
import rest.api.model.Pet;
import rest.extensions.RestAssuredExtension;

import static org.assertj.core.api.Assertions.*;

@ExtendWith(RestAssuredExtension.class)
class PetStoreApiTest
{
    @Nested
    @DisplayName("Search pets by status")
    class PetStoreSearchTest
    {
        @ParameterizedTest(name = "should search for pets by {0} status")
        @EnumSource(Pet.StatusEnum.class)
        void shouldSearchForPetsByStatus(Pet.StatusEnum status, PetApi petApi)
        {
            List<Pet> pets = petApi.findPetsByStatus()
                    .statusQuery(status)
                    .executeAs(Response::thenReturn);

            assertThat(pets).isNotEmpty();
        }
    }
}