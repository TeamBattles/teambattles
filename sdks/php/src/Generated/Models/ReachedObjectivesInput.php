<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

/**
 * Optional. The match objectives each team reached. They count as confirmed, and only the score that decides the match takes them: send them with the last map.
*/
class ReachedObjectivesInput implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string>|null $acceptedTeam Objective IDs of this team. Each must be in the match's selectedObjectives.
    */
    private ?array $acceptedTeam = null;
    
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var array<string>|null $creatorTeam Objective IDs of this team. Each must be in the match's selectedObjectives.
    */
    private ?array $creatorTeam = null;
    
    /**
     * Instantiates a new ReachedObjectivesInput and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ReachedObjectivesInput
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ReachedObjectivesInput {
        return new ReachedObjectivesInput();
    }

    /**
     * Gets the acceptedTeam property value. Objective IDs of this team. Each must be in the match's selectedObjectives.
     * @return array<string>|null
    */
    public function getAcceptedTeam(): ?array {
        return $this->acceptedTeam;
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the creatorTeam property value. Objective IDs of this team. Each must be in the match's selectedObjectives.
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
        $writer->writeAdditionalData($this->getAdditionalData());
    }

    /**
     * Sets the acceptedTeam property value. Objective IDs of this team. Each must be in the match's selectedObjectives.
     * @param array<string>|null $value Value to set for the acceptedTeam property.
    */
    public function setAcceptedTeam(?array $value): void {
        $this->acceptedTeam = $value;
    }

    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param array<string,mixed> $value Value to set for the AdditionalData property.
    */
    public function setAdditionalData(?array $value): void {
        $this->additionalData = $value;
    }

    /**
     * Sets the creatorTeam property value. Objective IDs of this team. Each must be in the match's selectedObjectives.
     * @param array<string>|null $value Value to set for the creatorTeam property.
    */
    public function setCreatorTeam(?array $value): void {
        $this->creatorTeam = $value;
    }

}
