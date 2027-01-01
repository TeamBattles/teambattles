module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # State of a team's entry. PENDING is an unreviewed application. REMOVED is an organizer's action and WITHDRAWN the team's own. DISQUALIFIED is a team that an organizer disqualified. It is also what becomes of a team in the bracket that is removed, withdraws or is closed. Older tournaments can have REMOVED and WITHDRAWN teams in the bracket.
            TournamentParticipantStatus = {
                PENDING: :PENDING,
                APPROVED: :APPROVED,
                DENIED: :DENIED,
                WITHDRAWN: :WITHDRAWN,
                REMOVED: :REMOVED,
                DISQUALIFIED: :DISQUALIFIED,
            }
        end
    end
end
