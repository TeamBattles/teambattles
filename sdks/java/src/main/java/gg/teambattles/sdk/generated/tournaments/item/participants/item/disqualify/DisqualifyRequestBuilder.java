package gg.teambattles.sdk.generated.tournaments.item.participants.item.disqualify;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import gg.teambattles.sdk.generated.models.Error;
import gg.teambattles.sdk.generated.models.TournamentDisqualifyParticipantBody;
import gg.teambattles.sdk.generated.models.TournamentWriteAck;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /tournaments/{identifier}/participants/{participantId}/disqualify
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DisqualifyRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link DisqualifyRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DisqualifyRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/tournaments/{identifier}/participants/{participantId}/disqualify", pathParameters);
    }
    /**
     * Instantiates a new {@link DisqualifyRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DisqualifyRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/tournaments/{identifier}/participants/{participantId}/disqualify", rawUrl);
    }
    /**
     * Disqualifies a participant and propagates the result through a running bracket: the opponent advances by walkover and the disqualified team&apos;s linked matches are terminated. Re-read the bracket afterwards rather than assuming the previous shape, and do not assume a fixed walkover score - the applied scoreline depends on the node&apos;s format and any head start. In a running SWISS the participant count goes down by one, so that a waiting application can take the place while another round will follow. The team&apos;s outbound free-agent offers are expired and its picked-up free agents are released. `reason` is required and is quoted to the disqualified captain.SAFE TO RETRY. A team that is disqualified already, was denied or removed, or has withdrawn stays as it is: the request answers 200, and nobody is notified again. Requires the tournaments registration capability and MANAGER authority - a tournament MODERATOR qualifies.
     * @param body Participant disqualification payload.
     * @return a {@link TournamentWriteAck}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 401 status code
     * @throws Error When receiving a 403 status code
     * @throws Error When receiving a 404 status code
     * @throws Error When receiving a 429 status code
     * @throws Error When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public TournamentWriteAck post(@jakarta.annotation.Nonnull final TournamentDisqualifyParticipantBody body) {
        return post(body, null);
    }
    /**
     * Disqualifies a participant and propagates the result through a running bracket: the opponent advances by walkover and the disqualified team&apos;s linked matches are terminated. Re-read the bracket afterwards rather than assuming the previous shape, and do not assume a fixed walkover score - the applied scoreline depends on the node&apos;s format and any head start. In a running SWISS the participant count goes down by one, so that a waiting application can take the place while another round will follow. The team&apos;s outbound free-agent offers are expired and its picked-up free agents are released. `reason` is required and is quoted to the disqualified captain.SAFE TO RETRY. A team that is disqualified already, was denied or removed, or has withdrawn stays as it is: the request answers 200, and nobody is notified again. Requires the tournaments registration capability and MANAGER authority - a tournament MODERATOR qualifies.
     * @param body Participant disqualification payload.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link TournamentWriteAck}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 401 status code
     * @throws Error When receiving a 403 status code
     * @throws Error When receiving a 404 status code
     * @throws Error When receiving a 429 status code
     * @throws Error When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public TournamentWriteAck post(@jakarta.annotation.Nonnull final TournamentDisqualifyParticipantBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", Error::createFromDiscriminatorValue);
        errorMapping.put("401", Error::createFromDiscriminatorValue);
        errorMapping.put("403", Error::createFromDiscriminatorValue);
        errorMapping.put("404", Error::createFromDiscriminatorValue);
        errorMapping.put("429", Error::createFromDiscriminatorValue);
        errorMapping.put("500", Error::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, TournamentWriteAck::createFromDiscriminatorValue);
    }
    /**
     * Disqualifies a participant and propagates the result through a running bracket: the opponent advances by walkover and the disqualified team&apos;s linked matches are terminated. Re-read the bracket afterwards rather than assuming the previous shape, and do not assume a fixed walkover score - the applied scoreline depends on the node&apos;s format and any head start. In a running SWISS the participant count goes down by one, so that a waiting application can take the place while another round will follow. The team&apos;s outbound free-agent offers are expired and its picked-up free agents are released. `reason` is required and is quoted to the disqualified captain.SAFE TO RETRY. A team that is disqualified already, was denied or removed, or has withdrawn stays as it is: the request answers 200, and nobody is notified again. Requires the tournaments registration capability and MANAGER authority - a tournament MODERATOR qualifies.
     * @param body Participant disqualification payload.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TournamentDisqualifyParticipantBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Disqualifies a participant and propagates the result through a running bracket: the opponent advances by walkover and the disqualified team&apos;s linked matches are terminated. Re-read the bracket afterwards rather than assuming the previous shape, and do not assume a fixed walkover score - the applied scoreline depends on the node&apos;s format and any head start. In a running SWISS the participant count goes down by one, so that a waiting application can take the place while another round will follow. The team&apos;s outbound free-agent offers are expired and its picked-up free agents are released. `reason` is required and is quoted to the disqualified captain.SAFE TO RETRY. A team that is disqualified already, was denied or removed, or has withdrawn stays as it is: the request answers 200, and nobody is notified again. Requires the tournaments registration capability and MANAGER authority - a tournament MODERATOR qualifies.
     * @param body Participant disqualification payload.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TournamentDisqualifyParticipantBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link DisqualifyRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DisqualifyRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new DisqualifyRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
