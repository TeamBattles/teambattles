<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * Confirmation payload identifying the map score to confirm.
*/
class ConfirmScoreBody implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var int|null $mapIndex Zero-based map index to confirm. Must be a non-negative integer.
    */
    private ?int $mapIndex = null;
    
    /**
     * @var ReachedObjectivesInput|null $reachedObjectives Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
    */
    private ?ReachedObjectivesInput $reachedObjectives = null;
    
    /**
     * @var string|null $version Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
    */
    private ?string $version = null;
    
    /**
     * Instantiates a new ConfirmScoreBody and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ConfirmScoreBody
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ConfirmScoreBody {
        return new ConfirmScoreBody();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'mapIndex' => fn(ParseNode $n) => $o->setMapIndex($n->getIntegerValue()),
            'reachedObjectives' => fn(ParseNode $n) => $o->setReachedObjectives($n->getObjectValue([ReachedObjectivesInput::class, 'createFromDiscriminatorValue'])),
            'version' => fn(ParseNode $n) => $o->setVersion($n->getStringValue()),
        ];
    }

    /**
     * Gets the mapIndex property value. Zero-based map index to confirm. Must be a non-negative integer.
     * @return int|null
    */
    public function getMapIndex(): ?int {
        return $this->mapIndex;
    }

    /**
     * Gets the reachedObjectives property value. Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
     * @return ReachedObjectivesInput|null
    */
    public function getReachedObjectives(): ?ReachedObjectivesInput {
        return $this->reachedObjectives;
    }

    /**
     * Gets the version property value. Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
     * @return string|null
    */
    public function getVersion(): ?string {
        return $this->version;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeIntegerValue('mapIndex', $this->getMapIndex());
        $writer->writeObjectValue('reachedObjectives', $this->getReachedObjectives());
        $writer->writeStringValue('version', $this->getVersion());
        $writer->writeAdditionalData($this->getAdditionalData());
    }

    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param array<string,mixed> $value Value to set for the AdditionalData property.
    */
    public function setAdditionalData(?array $value): void {
        $this->additionalData = $value;
    }

    /**
     * Sets the mapIndex property value. Zero-based map index to confirm. Must be a non-negative integer.
     * @param int|null $value Value to set for the mapIndex property.
    */
    public function setMapIndex(?int $value): void {
        $this->mapIndex = $value;
    }

    /**
     * Sets the reachedObjectives property value. Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
     * @param ReachedObjectivesInput|null $value Value to set for the reachedObjectives property.
    */
    public function setReachedObjectives(?ReachedObjectivesInput $value): void {
        $this->reachedObjectives = $value;
    }

    /**
     * Sets the version property value. Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
     * @param string|null $value Value to set for the version property.
    */
    public function setVersion(?string $value): void {
        $this->version = $value;
    }

}
