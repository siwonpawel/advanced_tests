package rest.extensions;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.api.extension.ParameterResolver;

import rest.api.PetApi;
import rest.api.StoreApi;
import rest.api.UserApi;
import rest.api.invoker.ApiClient;

public class RestAssuredExtension implements BeforeAllCallback, ParameterResolver
{
    private static ApiClient apiClient;
    private static Map<Class<?>, Supplier<?>> apiClients = new HashMap<>();

    @Override
    public void beforeAll(ExtensionContext context)
    {
        ExtensionContext.Store store = context.getStore(ExtensionContext.Namespace.GLOBAL);

        apiClient = store.getOrComputeIfAbsent("rest-assured-api-client", key -> ApiClient.api(ApiClient.Config.apiConfig()), ApiClient.class);

        apiClients.put(PetApi.class, () -> apiClient.pet());
        apiClients.put(StoreApi.class, () -> apiClient.store());
        apiClients.put(UserApi.class, () -> apiClient.user());
    }

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException
    {
        Class<?> parameterType = parameterContext.getParameter().getType();
        for (Class<?> apiClass : apiClients.keySet())
        {
            if (parameterType.isAssignableFrom(apiClass))
            {
                return true;
            }
        }

        return false;
    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException
    {
        Class<?> parameterType = parameterContext.getParameter().getType();
        for (Class<?> apiClass : apiClients.keySet())
        {
            if (parameterType.isAssignableFrom(apiClass))
            {
                return parameterType.cast(apiClients.get(apiClass).get());
            }
        }

        throw new ParameterResolutionException("Unsupported parameter type: " + parameterType.getName());
    }
}
