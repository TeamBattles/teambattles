<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

/**
 * The objectives that were reported with the last score of a match.
*/
class ReportedObjectives implements Parsable 
{
    /**
     * @var array<string>|null $acceptedTeam Objective IDs of this team.
    */
    private ?array $acceptedTeam = null;
    
    /**
     * @var array<string>|null $creatorTeam Objective IDs of this team.
    */
    private ?array $creatorTeam = null;
    
    /**
     * @var bool|null $isConfirmed Whether the other team has agreed to it.
    */
    private ?bool $isConfirmed = null;
    
    /**
     * @var string|null $reportedByTeamId The team that sent the report, or null if a game server or the league did.
    */
    private ?string $reportedByTeamId = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ReportedObjectives
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ReportedObjectives {
        return new ReportedObjectives();
    }

    /**
     * Gets the acceptedTeam property value. Objective IDs of this team.
     * @return array<string>|null
    */
    public function getAcceptedTeam(): ?array {
        return $this->acceptedTeam;
    }

    /**
     * Gets the creatorTeam property value. Objective IDs of this team.
     * @return array<string>|null
    */
    public function getCreatorTeam(): ?array {
        return $this->creatorTeam;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'acceptedTeam' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setAcceptedTeam($val);
            },
            'creatorTeam' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setCreatorTeam($val);
            },
            'isConfirmed' => fn(ParseNode $n) => $o->setIsConfirmed($n->getBooleanValue()),
            'reportedByTeamId' => fn(ParseNode $n) => $o->setReportedByTeamId($n->getStringValue()),
        ];
    }

    /**
     * Gets the isConfirmed property value. Whether the other team has agreed to it.
     * @return bool|null
    */
    public function getIsConfirmed(): ?bool {
        return $this->isConfirmed;
    }

    /**
     * Gets the reportedByTeamId property value. The team that sent the report, or null if a game server or the league did.
     * @return string|null
    */
    public function getReportedByTeamId(): ?string {
        return $this->reportedByTeamId;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfPrimitiveValues('acceptedTeam', $this->getAcceptedTeam());
        $writer->writeCollectionOfPrimitiveValues('creatorTeam', $this->getCreatorTeam());
        $writer->writeBooleanValue('isConfirmed', $this->getIsConfirmed());
        $writer->writeStringValue('reportedByTeamId', $this->getReportedByTeamId());
    }

    /**
     * Sets the acceptedTeam property value. Objective IDs of this team.
     * @param array<string>|null $value Value to set for the acceptedTeam property.
    */
    public function setAcceptedTeam(?array $value): void {
        $this->acceptedTeam = $value;
    }

    /**
     * Sets the creatorTeam property value. Objective IDs of this team.
     * @param array<string>|null $value Value to set for the creatorTeam property.
    */
    public function setCreatorTeam(?array $value): void {
        $this->creatorTeam = $value;
    }

    /**
     * Sets the isConfirmed property value. Whether the other team has agreed to it.
     * @param bool|null $value Value to set for the isConfirmed property.
    */
    public function setIsConfirmed(?bool $value): void {
        $this->isConfirmed = $value;
    }

    /**
     * Sets the reportedByTeamId property value. The team that sent the report, or null if a game server or the league did.
     * @param string|null $value Value to set for the reportedByTeamId property.
    */
    public function setReportedByTeamId(?string $value): void {
        $this->reportedByTeamId = $value;
    }

}
