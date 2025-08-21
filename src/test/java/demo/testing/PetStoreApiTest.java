package demo.testing;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import demo.testing.api.PetApi;
import demo.testing.api.invoker.ApiClient;
import demo.testing.api.model.Pet;
import io.restassured.response.Response;

import static org.assertj.core.api.Assertions.*;

class PetStoreApiTest
{
    @Nested
    @DisplayName("Search pets by status")
    class PetStoreSearchTest
    {
        @Test
        @DisplayName("should search for pets by SOLD status")
        void shouldSearchForPetsBySoldStatus()
        {
            ApiClient api = ApiClient.api(ApiClient.Config.apiConfig());

            PetApi petApi = api.pet();

            List<Pet> pets = petApi.findPetsByStatus()
                    .statusQuery(Pet.StatusEnum.SOLD)
                    .executeAs(Response::thenReturn);

            assertThat(pets).isNotEmpty();
        }

        @Test
        @DisplayName("should search for pets by AVAILABLE status")
        void shouldSearchForPetsByAvailableStatus()
        {
            ApiClient api = ApiClient.api(ApiClient.Config.apiConfig());

            PetApi petApi = api.pet();

            List<Pet> pets = petApi.findPetsByStatus()
                    .statusQuery(Pet.StatusEnum.AVAILABLE)
                    .executeAs(r -> r.prettyPeek().thenReturn());

            assertThat(pets).isNotEmpty();
        }

        @Test
        @DisplayName("should search for pets by PENDING status")
        void shouldSearchForPetsByPendingStatus()
        {
            ApiClient api = ApiClient.api(ApiClient.Config.apiConfig());

            PetApi petApi = api.pet();

            List<Pet> pets = petApi.findPetsByStatus()
                    .statusQuery(Pet.StatusEnum.PENDING)
                    .executeAs(Response::thenReturn);

            assertThat(pets).isNotEmpty();
        }
    }
}