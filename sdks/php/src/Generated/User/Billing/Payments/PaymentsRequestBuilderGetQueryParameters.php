<?php

namespace TeamBattles\Sdk\Generated\User\Billing\Payments;

/**
 * Returns the API key owner's payment history, newest first, with cursor pagination. Provider order and invoice ids are not exposed, and a gift purchase is flagged with isGift without naming the recipient. The user is always derived from the API key. Requires billing:read on a personal key; developer-app keys are refused.
*/
class PaymentsRequestBuilderGetQueryParameters 
{
    /**
     * @var string|null $cursor Opaque continuation cursor from a prior page's nextCursor.
    */
    public ?string $cursor = null;
    
    /**
     * @var int|null $limit Page size, 1-100. Defaults to 25.
    */
    public ?int $limit = null;
    
    /**
     * Instantiates a new PaymentsRequestBuilderGetQueryParameters and sets the default values.
     * @param string|null $cursor Opaque continuation cursor from a prior page's nextCursor.
     * @param int|null $limit Page size, 1-100. Defaults to 25.
    */
    public function __construct(?string $cursor = null, ?int $limit = null) {
        $this->cursor = $cursor;
        $this->limit = $limit;
    }

}
