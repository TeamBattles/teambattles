package gg.teambattles.sdk.generated.webhooks;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import gg.teambattles.sdk.generated.models.CreateWebhookBody;
import gg.teambattles.sdk.generated.models.Error;
import gg.teambattles.sdk.generated.models.WebhookListResponse;
import gg.teambattles.sdk.generated.models.WebhookSecret;
import gg.teambattles.sdk.generated.webhooks.item.WebhooksItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /webhooks
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WebhooksRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the gg.teambattles.sdk.generated.webhooks.item collection
     * @param id Webhook endpoint id.
     * @return a {@link WebhooksItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WebhooksItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new WebhooksItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link WebhooksRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WebhooksRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/webhooks", pathParameters);
    }
    /**
     * Instantiates a new {@link WebhooksRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WebhooksRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/webhooks", rawUrl);
    }
    /**
     * Lists your webhook endpoints: those in the API key&apos;s derived scope, plus those you made for a league, team or organization. Secret material is never returned. Requires the webhooks.manage permission.
     * @return a {@link WebhookListResponse}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 401 status code
     * @throws Error When receiving a 403 status code
     * @throws Error When receiving a 429 status code
     */
    @jakarta.annotation.Nullable
    public WebhookListResponse get() {
        return get(null);
    }
    /**
     * Lists your webhook endpoints: those in the API key&apos;s derived scope, plus those you made for a league, team or organization. Secret material is never returned. Requires the webhooks.manage permission.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link WebhookListResponse}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 401 status code
     * @throws Error When receiving a 403 status code
     * @throws Error When receiving a 429 status code
     */
    @jakarta.annotation.Nullable
    public WebhookListResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", Error::createFromDiscriminatorValue);
        errorMapping.put("401", Error::createFromDiscriminatorValue);
        errorMapping.put("403", Error::createFromDiscriminatorValue);
        errorMapping.put("429", Error::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, WebhookListResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates a webhook endpoint. By default it is bound to the API key&apos;s derived scope (a personal key scopes to your user, a developer-app key to its game). To hear of a league, a team or an organization instead, pass one of `leagueId` (you must be a current ADMIN of that league, and the league owner&apos;s plan must include the webhooks feature), `teamId` (you must be its captain or a co-captain) or `organizationId` (you must be its OWNER or an ADMIN). Returns the signing secret ONCE. Requires the webhooks.manage permission and the webhooks feature.
     * @param body Create a webhook endpoint in the caller&apos;s scope, or for one league, team or organization. Send at most one of leagueId, teamId and organizationId.
     * @return a {@link WebhookSecret}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 401 status code
     * @throws Error When receiving a 403 status code
     * @throws Error When receiving a 404 status code
     * @throws Error When receiving a 409 status code
     * @throws Error When receiving a 429 status code
     */
    @jakarta.annotation.Nullable
    public WebhookSecret post(@jakarta.annotation.Nonnull final CreateWebhookBody body) {
        return post(body, null);
    }
    /**
     * Creates a webhook endpoint. By default it is bound to the API key&apos;s derived scope (a personal key scopes to your user, a developer-app key to its game). To hear of a league, a team or an organization instead, pass one of `leagueId` (you must be a current ADMIN of that league, and the league owner&apos;s plan must include the webhooks feature), `teamId` (you must be its captain or a co-captain) or `organizationId` (you must be its OWNER or an ADMIN). Returns the signing secret ONCE. Requires the webhooks.manage permission and the webhooks feature.
     * @param body Create a webhook endpoint in the caller&apos;s scope, or for one league, team or organization. Send at most one of leagueId, teamId and organizationId.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link WebhookSecret}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 401 status code
     * @throws Error When receiving a 403 status code
     * @throws Error When receiving a 404 status code
     * @throws Error When receiving a 409 status code
     * @throws Error When receiving a 429 status code
     */
    @jakarta.annotation.Nullable
    public WebhookSecret post(@jakarta.annotation.Nonnull final CreateWebhookBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", Error::createFromDiscriminatorValue);
        errorMapping.put("401", Error::createFromDiscriminatorValue);
        errorMapping.put("403", Error::createFromDiscriminatorValue);
        errorMapping.put("404", Error::createFromDiscriminatorValue);
        errorMapping.put("409", Error::createFromDiscriminatorValue);
        errorMapping.put("429", Error::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, WebhookSecret::createFromDiscriminatorValue);
    }
    /**
     * Lists your webhook endpoints: those in the API key&apos;s derived scope, plus those you made for a league, team or organization. Secret material is never returned. Requires the webhooks.manage permission.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists your webhook endpoints: those in the API key&apos;s derived scope, plus those you made for a league, team or organization. Secret material is never returned. Requires the webhooks.manage permission.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Creates a webhook endpoint. By default it is bound to the API key&apos;s derived scope (a personal key scopes to your user, a developer-app key to its game). To hear of a league, a team or an organization instead, pass one of `leagueId` (you must be a current ADMIN of that league, and the league owner&apos;s plan must include the webhooks feature), `teamId` (you must be its captain or a co-captain) or `organizationId` (you must be its OWNER or an ADMIN). Returns the signing secret ONCE. Requires the webhooks.manage permission and the webhooks feature.
     * @param body Create a webhook endpoint in the caller&apos;s scope, or for one league, team or organization. Send at most one of leagueId, teamId and organizationId.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateWebhookBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a webhook endpoint. By default it is bound to the API key&apos;s derived scope (a personal key scopes to your user, a developer-app key to its game). To hear of a league, a team or an organization instead, pass one of `leagueId` (you must be a current ADMIN of that league, and the league owner&apos;s plan must include the webhooks feature), `teamId` (you must be its captain or a co-captain) or `organizationId` (you must be its OWNER or an ADMIN). Returns the signing secret ONCE. Requires the webhooks.manage permission and the webhooks feature.
     * @param body Create a webhook endpoint in the caller&apos;s scope, or for one league, team or organization. Send at most one of leagueId, teamId and organizationId.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateWebhookBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link WebhooksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WebhooksRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new WebhooksRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
