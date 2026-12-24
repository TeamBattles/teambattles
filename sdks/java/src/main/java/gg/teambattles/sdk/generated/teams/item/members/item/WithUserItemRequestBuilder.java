package gg.teambattles.sdk.generated.teams.item.members.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import gg.teambattles.sdk.generated.models.Error;
import gg.teambattles.sdk.generated.models.RemoveTeamMemberResponse;
import gg.teambattles.sdk.generated.teams.item.members.item.role.RoleRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /teams/{identifier}/members/{userId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithUserItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The role property
     * @return a {@link RoleRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RoleRequestBuilder role() {
        return new RoleRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithUserItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithUserItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/teams/{identifier}/members/{userId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithUserItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithUserItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/teams/{identifier}/members/{userId}", rawUrl);
    }
    /**
     * Removes a member from a team, or removes yourself to leave it. To remove another member, the caller (key owner) must be the team captain, a co-captain, or the owner of the team&apos;s organization; any member may remove themselves. The team captain cannot be removed this way - disband the team or transfer captaincy first. When the team plays in a league, the league&apos;s roster rules apply: the call is refused with 400 below the minimum roster size, 403 while the roster is locked, and 429 when the team has used up its roster changes for the week. A league can also make players wait after they leave or are removed: until then they cannot join another of its teams. Requires teams.roster:read-write.
     * @return a {@link RemoveTeamMemberResponse}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 401 status code
     * @throws Error When receiving a 403 status code
     * @throws Error When receiving a 404 status code
     * @throws Error When receiving a 429 status code
     * @throws Error When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public RemoveTeamMemberResponse delete() {
        return delete(null);
    }
    /**
     * Removes a member from a team, or removes yourself to leave it. To remove another member, the caller (key owner) must be the team captain, a co-captain, or the owner of the team&apos;s organization; any member may remove themselves. The team captain cannot be removed this way - disband the team or transfer captaincy first. When the team plays in a league, the league&apos;s roster rules apply: the call is refused with 400 below the minimum roster size, 403 while the roster is locked, and 429 when the team has used up its roster changes for the week. A league can also make players wait after they leave or are removed: until then they cannot join another of its teams. Requires teams.roster:read-write.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RemoveTeamMemberResponse}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 401 status code
     * @throws Error When receiving a 403 status code
     * @throws Error When receiving a 404 status code
     * @throws Error When receiving a 429 status code
     * @throws Error When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public RemoveTeamMemberResponse delete(@jakarta.annotation.Nullable final java.util.function.Consumer<DeleteRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toDeleteRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", Error::createFromDiscriminatorValue);
        errorMapping.put("401", Error::createFromDiscriminatorValue);
        errorMapping.put("403", Error::createFromDiscriminatorValue);
        errorMapping.put("404", Error::createFromDiscriminatorValue);
        errorMapping.put("429", Error::createFromDiscriminatorValue);
        errorMapping.put("500", Error::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, RemoveTeamMemberResponse::createFromDiscriminatorValue);
    }
    /**
     * Removes a member from a team, or removes yourself to leave it. To remove another member, the caller (key owner) must be the team captain, a co-captain, or the owner of the team&apos;s organization; any member may remove themselves. The team captain cannot be removed this way - disband the team or transfer captaincy first. When the team plays in a league, the league&apos;s roster rules apply: the call is refused with 400 below the minimum roster size, 403 while the roster is locked, and 429 when the team has used up its roster changes for the week. A league can also make players wait after they leave or are removed: until then they cannot join another of its teams. Requires teams.roster:read-write.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toDeleteRequestInformation() {
        return toDeleteRequestInformation(null);
    }
    /**
     * Removes a member from a team, or removes yourself to leave it. To remove another member, the caller (key owner) must be the team captain, a co-captain, or the owner of the team&apos;s organization; any member may remove themselves. The team captain cannot be removed this way - disband the team or transfer captaincy first. When the team plays in a league, the league&apos;s roster rules apply: the call is refused with 400 below the minimum roster size, 403 while the roster is locked, and 429 when the team has used up its roster changes for the week. A league can also make players wait after they leave or are removed: until then they cannot join another of its teams. Requires teams.roster:read-write.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toDeleteRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<DeleteRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.DELETE, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, DeleteRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link WithUserItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithUserItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new WithUserItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class DeleteRequestConfiguration extends BaseRequestConfiguration {
    }
}
