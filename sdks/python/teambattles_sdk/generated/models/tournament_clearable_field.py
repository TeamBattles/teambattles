from enum import Enum

class TournamentClearableField(str, Enum):
    Description = "description",
    Rules = "rules",
    RegistrationStartsAt = "registrationStartsAt",
    RegistrationEndsAt = "registrationEndsAt",
    StartsAt = "startsAt",
    EndsAt = "endsAt",
    PrizePool = "prizePool",
    PrizeCurrency = "prizeCurrency",
    PrizeDescription = "prizeDescription",
    BannerStorageId = "bannerStorageId",
    LogoStorageId = "logoStorageId",

