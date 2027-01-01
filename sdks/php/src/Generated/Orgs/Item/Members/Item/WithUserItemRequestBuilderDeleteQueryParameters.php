<?php

namespace TeamBattles\Sdk\Generated\Orgs\Item\Members\Item;

/**
 * Removes a member from an organization. The caller (key owner) must be an organization admin. The organization owner cannot be removed this way - transfer ownership first. A removed member can come back with a new invite or with an invite link that still works, unless you revoke the open links with `revokeInviteLinks=true`. Requires orgs.roster:read-write.
*/
class WithUserItemRequestBuilderDeleteQueryParameters 
{
    /**
     * @var bool|null $revokeInviteLinks Set to `true` to also revoke every open invite link of the organization. Has no effect when you remove yourself.
    */
    public ?bool $revokeInviteLinks = null;
    
    /**
     * Instantiates a new WithUserItemRequestBuilderDeleteQueryParameters and sets the default values.
     * @param bool|null $revokeInviteLinks Set to `true` to also revoke every open invite link of the organization. Has no effect when you remove yourself.
    */
    public function __construct(?bool $revokeInviteLinks = null) {
        $this->revokeInviteLinks = $revokeInviteLinks;
    }

}
