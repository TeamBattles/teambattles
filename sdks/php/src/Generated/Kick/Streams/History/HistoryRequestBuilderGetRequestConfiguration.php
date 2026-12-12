<?php

namespace TeamBattles\Sdk\Generated\Kick\Streams\History;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class HistoryRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var HistoryRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?HistoryRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new HistoryRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param HistoryRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?HistoryRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new HistoryRequestBuilderGetQueryParameters.
     * @param string|null $id Kick user id of the broadcaster. Provide exactly one of slug or id.
     * @param string|null $slug Channel slug, the name in the channel's kick.com URL; any case. Provide exactly one of slug or id.
     * @return HistoryRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?string $id = null, ?string $slug = null): HistoryRequestBuilderGetQueryParameters {
        return new HistoryRequestBuilderGetQueryParameters($id, $slug);
    }

}
