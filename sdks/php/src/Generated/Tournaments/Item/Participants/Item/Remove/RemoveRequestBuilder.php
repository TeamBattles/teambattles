<?php

namespace TeamBattles\Sdk\Generated\Tournaments\Item\Participants\Item\Remove;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use TeamBattles\Sdk\Generated\Models\Error;
use TeamBattles\Sdk\Generated\Models\TournamentRemoveParticipantBody;
use TeamBattles\Sdk\Generated\Models\TournamentWriteAck;

/**
 * Builds and executes requests for operations under /tournaments/{identifier}/participants/{participantId}/remove
*/
class RemoveRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Instantiates a new RemoveRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/tournaments/{identifier}/participants/{participantId}/remove');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Takes a team out of a tournament. Before the start, the participant becomes REMOVED, and the participant count goes down by one if the team was APPROVED. The team's captains are notified that it was removed, without the `reason`, which only the activity feed shows.Once the tournament has started, an APPROVED team has its places in the bracket, so removing it does exactly what POST /tournaments/{identifier}/participants/{participantId}/disqualify does: the participant becomes DISQUALIFIED, its remaining opponents advance by walkover, its linked matches are terminated, and its captain is notified. The participant count stays as it is, except in a SWISS, where it goes down by one and a waiting application can take the place while another round will follow. Re-read the bracket afterwards. A team that is disqualified already stays so.In both cases the team's outbound free-agent offers are expired and the free agents it had picked up are released back to the pool. Requires the tournaments registration capability and MANAGER authority on the tournament - a tournament MODERATOR qualifies.
     * @param TournamentRemoveParticipantBody $body Participant removal payload.
     * @param RemoveRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<TournamentWriteAck|null>
     * @throws Exception
    */
    public function post(TournamentRemoveParticipantBody $body, ?RemoveRequestBuilderPostRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toPostRequestInformation($body, $requestConfiguration);
        $errorMappings = [
                '400' => [Error::class, 'createFromDiscriminatorValue'],
                '401' => [Error::class, 'createFromDiscriminatorValue'],
                '403' => [Error::class, 'createFromDiscriminatorValue'],
                '404' => [Error::class, 'createFromDiscriminatorValue'],
                '429' => [Error::class, 'createFromDiscriminatorValue'],
                '500' => [Error::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [TournamentWriteAck::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Takes a team out of a tournament. Before the start, the participant becomes REMOVED, and the participant count goes down by one if the team was APPROVED. The team's captains are notified that it was removed, without the `reason`, which only the activity feed shows.Once the tournament has started, an APPROVED team has its places in the bracket, so removing it does exactly what POST /tournaments/{identifier}/participants/{participantId}/disqualify does: the participant becomes DISQUALIFIED, its remaining opponents advance by walkover, its linked matches are terminated, and its captain is notified. The participant count stays as it is, except in a SWISS, where it goes down by one and a waiting application can take the place while another round will follow. Re-read the bracket afterwards. A team that is disqualified already stays so.In both cases the team's outbound free-agent offers are expired and the free agents it had picked up are released back to the pool. Requires the tournaments registration capability and MANAGER authority on the tournament - a tournament MODERATOR qualifies.
     * @param TournamentRemoveParticipantBody $body Participant removal payload.
     * @param RemoveRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toPostRequestInformation(TournamentRemoveParticipantBody $body, ?RemoveRequestBuilderPostRequestConfiguration $requestConfiguration = null): RequestInformation {
        $requestInfo = new RequestInformation();
        $requestInfo->urlTemplate = $this->urlTemplate;
        $requestInfo->pathParameters = $this->pathParameters;
        $requestInfo->httpMethod = HttpMethod::POST;
        if ($requestConfiguration !== null) {
            $requestInfo->addHeaders($requestConfiguration->headers);
            $requestInfo->addRequestOptions(...$requestConfiguration->options);
        }
        $requestInfo->tryAddHeader('Accept', "application/json");
        $requestInfo->setContentFromParsable($this->requestAdapter, "application/json", $body);
        return $requestInfo;
    }

    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param string $rawUrl The raw URL to use for the request builder.
     * @return RemoveRequestBuilder
    */
    public function withUrl(string $rawUrl): RemoveRequestBuilder {
        return new RemoveRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
