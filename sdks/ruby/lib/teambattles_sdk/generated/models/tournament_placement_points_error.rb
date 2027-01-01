module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # Why a placement -> points table was rejected. EMPTY: no rows (omit the field for the default curve, or disable league points). ALL_ZERO: well formed, but no row awards more than 0, so it could never score anything. TOO_MANY_ROWS: more than 32 rows. BAD_PLACEMENT: a placement that is not an integer >= 1. BAD_POINTS: points outside 0-1000. DUPLICATE: the same placement twice. NOT_ASCENDING: placements out of ascending order.
            TournamentPlacementPointsError = {
                EMPTY: :EMPTY,
                ALL_ZERO: :ALL_ZERO,
                TOO_MANY_ROWS: :TOO_MANY_ROWS,
                BAD_PLACEMENT: :BAD_PLACEMENT,
                BAD_POINTS: :BAD_POINTS,
                DUPLICATE: :DUPLICATE,
                NOT_ASCENDING: :NOT_ASCENDING,
            }
        end
    end
end
