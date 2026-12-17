<?php

namespace TeamBattles\Sdk\Generated\User\Billing\Payments;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class PaymentsRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var PaymentsRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?PaymentsRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new PaymentsRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param PaymentsRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?PaymentsRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new PaymentsRequestBuilderGetQueryParameters.
     * @param string|null $cursor Opaque continuation cursor from a prior page's nextCursor.
     * @param int|null $limit Page size, 1-100. Defaults to 25.
     * @return PaymentsRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?string $cursor = null, ?int $limit = null): PaymentsRequestBuilderGetQueryParameters {
        return new PaymentsRequestBuilderGetQueryParameters($cursor, $limit);
    }

}
