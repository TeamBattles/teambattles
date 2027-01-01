module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # `direct` - what you sent is live: the tournament has never been approved, or the edit takes back the last change that waited for review, in which case nothing waits any more and the approval status is APPROVED again. `pending` - the tournament has been approved before, so the edit was staged in `pendingChanges` and the approval status flipped to AWAITING_APPROVAL; it is NOT live. The tournament carries on with its approved settings until staff decide, and stays on the public listing if it was there. `noop` - the tournament has been approved before and every supplied value already matched the stored one, so nothing was staged and the approval status was left alone.
            TournamentUpdateResponseApplied = {
                Direct: :Direct,
                Pending: :Pending,
                Noop: :Noop,
            }
        end
    end
end
