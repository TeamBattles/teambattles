<?php

namespace TeamBattles\Sdk\Generated\Tournaments\Item\ActivityFeed;

/**
 * Returns the tournament's organizer audit log in pages, newest first, resolved by slug. Send `nextCursor` back as `cursor` while `hasMore` is true. `action` is open-ended and grows with new organizer surfaces; treat an unrecognised value as informational. Requires tournaments.tournament_admin:read on the key AND that the caller manages the tournament - the host, a tournament ADMIN, or a tournament MODERATOR. Tournament API access is gated at api_pro on the tournament HOST OWNER's personal developer plan. An organization holding a consumer subscription does not satisfy this - the developer plan ladder has no organization arm.
*/
class ActivityFeedRequestBuilderGetQueryParameters 
{
    /**
     * @var string|null $cursor nextCursor of the page before. Leave it out for the first page.
    */
    public ?string $cursor = null;
    
    /**
     * @var int|null $limit Entries per page, 1-100. Defaults to 50.
    */
    public ?int $limit = null;
    
    /**
     * Instantiates a new ActivityFeedRequestBuilderGetQueryParameters and sets the default values.
     * @param string|null $cursor nextCursor of the page before. Leave it out for the first page.
     * @param int|null $limit Entries per page, 1-100. Defaults to 50.
    */
    public function __construct(?string $cursor = null, ?int $limit = null) {
        $this->cursor = $cursor;
        $this->limit = $limit;
    }

}
