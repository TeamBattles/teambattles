<?php

namespace TeamBattles\Sdk\Generated\Leaderboards\Teams\Item\Rank;

use TeamBattles\Sdk\Generated\Models\LeaderboardSortBy;

/**
 * Resolves a single team by slug or ID and returns its 1-indexed rank on the public team leaderboard. `sortBy` selects the ranking field: wins (default), winRate, or experience. Pass `gameSlug` to rank within one game's leaderboard; omit it for the global (all-games) board. An unknown `gameSlug` returns 404. Ranks are recalculated about every 15 minutes, so a rank can lag behind the latest matches. `rank` is null when the team is excluded from the leaderboard (private or disabled, or not a team of the requested game), and for a new team until the next recalculation. A missing or inactive team returns 404; an active but excluded team returns 200 with rank null. Requires teams.profile:read.
*/
class RankRequestBuilderGetQueryParameters 
{
    /**
     * @var string|null $gameSlug 
    */
    public ?string $gameSlug = null;
    
    /**
     * @var LeaderboardSortBy|null $sortBy 
    */
    public ?LeaderboardSortBy $sortBy = null;
    
    /**
     * Instantiates a new RankRequestBuilderGetQueryParameters and sets the default values.
     * @param string|null $gameSlug 
     * @param LeaderboardSortBy|null $sortBy 
    */
    public function __construct(?string $gameSlug = null, ?LeaderboardSortBy $sortBy = null) {
        $this->gameSlug = $gameSlug;
        $this->sortBy = $sortBy;
    }

}
