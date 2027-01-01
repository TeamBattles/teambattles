<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

/**
 * The match objectives each team reached, as confirmed when the match was completed. Both lists are empty before that and when nothing was confirmed.
*/
class ReachedObjectivesOutput implements Parsable 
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
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ReachedObjectivesOutput
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ReachedObjectivesOutput {
        return new ReachedObjectivesOutput();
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
        ];
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfPrimitiveValues('acceptedTeam', $this->getAcceptedTeam());
        $writer->writeCollectionOfPrimitiveValues('creatorTeam', $this->getCreatorTeam());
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

}
