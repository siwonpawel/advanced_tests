package rest;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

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
        @Test
        @DisplayName("should search for pets by SOLD status")
        void shouldSearchForPetsBySoldStatus(PetApi petApi)
        {
            List<Pet> pets = petApi.findPetsByStatus()
                    .statusQuery(Pet.StatusEnum.SOLD)
                    .executeAs(Response::thenReturn);

            assertThat(pets).isNotEmpty();
        }

        @Test
        @DisplayName("should search for pets by AVAILABLE status")
        void shouldSearchForPetsByAvailableStatus(PetApi petApi)
        {
            List<Pet> pets = petApi.findPetsByStatus()
                    .statusQuery(Pet.StatusEnum.AVAILABLE)
                    .executeAs(Response::thenReturn);

            assertThat(pets).isNotEmpty();
        }

        @Test
        @DisplayName("should search for pets by PENDING status")
        void shouldSearchForPetsByPendingStatus(PetApi petApi)
        {
            List<Pet> pets = petApi.findPetsByStatus()
                    .statusQuery(Pet.StatusEnum.PENDING)
                    .executeAs(Response::thenReturn);

            assertThat(pets).isNotEmpty();
        }
    }
}