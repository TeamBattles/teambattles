<?php

namespace TeamBattles\Sdk\Generated\Orgs\Item\Members\Item;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class WithUserItemRequestBuilderDeleteRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var WithUserItemRequestBuilderDeleteQueryParameters|null $queryParameters Request query parameters
    */
    public ?WithUserItemRequestBuilderDeleteQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new WithUserItemRequestBuilderDeleteRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param WithUserItemRequestBuilderDeleteQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?WithUserItemRequestBuilderDeleteQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new WithUserItemRequestBuilderDeleteQueryParameters.
     * @param bool|null $revokeInviteLinks Set to `true` to also revoke every open invite link of the organization. Has no effect when you remove yourself.
     * @return WithUserItemRequestBuilderDeleteQueryParameters
    */
    public static function createQueryParameters(?bool $revokeInviteLinks = null): WithUserItemRequestBuilderDeleteQueryParameters {
        return new WithUserItemRequestBuilderDeleteQueryParameters($revokeInviteLinks);
    }

}
