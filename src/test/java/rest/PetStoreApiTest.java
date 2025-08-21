package rest;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import io.restassured.response.Response;
import rest.api.PetApi;
import rest.api.model.Pet;
import extensions.RestAssuredExtension;

import static org.assertj.core.api.Assertions.*;

@Tag("pets")
@ExtendWith(RestAssuredExtension.class)
class PetStoreApiTest
{
    @Tag("status")
    @Nested
    @DisplayName("Search pets by status")
    class PetStoreSearchByStatusTest
    {
        @DisplayName("should find pets by status")
        @ParameterizedTest(name = "{0}")
        @EnumSource(Pet.StatusEnum.class)
        void shouldSearchForPetsByStatus(Pet.StatusEnum status, PetApi petApi)
        {
            List<Pet> pets = petApi.findPetsByStatus()
                    .statusQuery(status)
                    .respSpec(r -> r.expectStatusCode(200))
                    .executeAs(Response::thenReturn);

            assertThat(pets).isNotEmpty();
        }

        @Test
        @DisplayName("should not find pets by unknown status")
        void shouldNotReturnPetsByUnknownStatus(PetApi petApi)
        {
            List<Pet> pets = petApi.findPetsByStatus()
                    .statusQuery("unknown_status")
                    .respSpec(r -> r.expectStatusCode(200))
                    .executeAs(Response::thenReturn);

            assertThat(pets).isEmpty();
        }
    }

    @Tag("tags")
    @Nested
    @DisplayName("Search pets by tags")
    class PetStoreSearchByTagsTest
    {
        @Test
        @DisplayName("should not find pets by unknown tag")
        void shouldSearchForPetsByTag(PetApi petApi)
        {
            List<Pet> pets = petApi.findPetsByTags()
                    .tagsQuery("__unknown_tag__")
                    .respSpec(r -> r.expectStatusCode(200))
                    .executeAs(Response::thenReturn);

            assertThat(pets).isEmpty();
        }
    }
}