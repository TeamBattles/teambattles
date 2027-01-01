module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # Present only when `applied` is `pending`, where it is always AWAITING_APPROVAL. Omitted otherwise. A `noop` leaves the approval status untouched. So does a `direct`, unless it takes back the last change that waited for review, which makes it APPROVED again.
            TournamentUpdateResponseApprovalStatus = {
                NOT_SUBMITTED: :NOT_SUBMITTED,
                AWAITING_APPROVAL: :AWAITING_APPROVAL,
                APPROVED: :APPROVED,
                REJECTED: :REJECTED,
            }
        end
    end
end
