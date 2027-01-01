<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

/**
 * Create a webhook endpoint in the caller's scope, or for one league, team or organization. Send at most one of leagueId, teamId and organizationId.
*/
class CreateWebhookBody implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var array<string>|null $events Subscribed event tokens: exact catalog names (e.g. match.completed) or family wildcards (e.g. match.*). At least one required.
    */
    private ?array $events = null;
    
    /**
     * @var string|null $label Optional human label for the endpoint.
    */
    private ?string $label = null;
    
    /**
     * @var string|null $leagueId League id - creates a league-scoped endpoint; requires current league ADMIN membership; gated on the league owner's plan.
    */
    private ?string $leagueId = null;
    
    /**
     * @var string|null $organizationId Organization id - creates an endpoint for the events of that organization, its teams and the tournaments it hosts; requires that you are its OWNER or an ADMIN.
    */
    private ?string $organizationId = null;
    
    /**
     * @var string|null $teamId Team id - creates an endpoint for the events of that team and its matches; requires that you are its captain or a co-captain.
    */
    private ?string $teamId = null;
    
    /**
     * @var string|null $url HTTPS endpoint URL. Private/loopback/metadata hosts are rejected.
    */
    private ?string $url = null;
    
    /**
     * Instantiates a new CreateWebhookBody and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CreateWebhookBody
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CreateWebhookBody {
        return new CreateWebhookBody();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the events property value. Subscribed event tokens: exact catalog names (e.g. match.completed) or family wildcards (e.g. match.*). At least one required.
     * @return array<string>|null
    */
    public function getEvents(): ?array {
        return $this->events;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'events' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setEvents($val);
            },
            'label' => fn(ParseNode $n) => $o->setLabel($n->getStringValue()),
            'leagueId' => fn(ParseNode $n) => $o->setLeagueId($n->getStringValue()),
            'organizationId' => fn(ParseNode $n) => $o->setOrganizationId($n->getStringValue()),
            'teamId' => fn(ParseNode $n) => $o->setTeamId($n->getStringValue()),
            'url' => fn(ParseNode $n) => $o->setUrl($n->getStringValue()),
        ];
    }

    /**
     * Gets the label property value. Optional human label for the endpoint.
     * @return string|null
    */
    public function getLabel(): ?string {
        return $this->label;
    }

    /**
     * Gets the leagueId property value. League id - creates a league-scoped endpoint; requires current league ADMIN membership; gated on the league owner's plan.
     * @return string|null
    */
    public function getLeagueId(): ?string {
        return $this->leagueId;
    }

    /**
     * Gets the organizationId property value. Organization id - creates an endpoint for the events of that organization, its teams and the tournaments it hosts; requires that you are its OWNER or an ADMIN.
     * @return string|null
    */
    public function getOrganizationId(): ?string {
        return $this->organizationId;
    }

    /**
     * Gets the teamId property value. Team id - creates an endpoint for the events of that team and its matches; requires that you are its captain or a co-captain.
     * @return string|null
    */
    public function getTeamId(): ?string {
        return $this->teamId;
    }

    /**
     * Gets the url property value. HTTPS endpoint URL. Private/loopback/metadata hosts are rejected.
     * @return string|null
    */
    public function getUrl(): ?string {
        return $this->url;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfPrimitiveValues('events', $this->getEvents());
        $writer->writeStringValue('label', $this->getLabel());
        $writer->writeStringValue('leagueId', $this->getLeagueId());
        $writer->writeStringValue('organizationId', $this->getOrganizationId());
        $writer->writeStringValue('teamId', $this->getTeamId());
        $writer->writeStringValue('url', $this->getUrl());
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
     * Sets the events property value. Subscribed event tokens: exact catalog names (e.g. match.completed) or family wildcards (e.g. match.*). At least one required.
     * @param array<string>|null $value Value to set for the events property.
    */
    public function setEvents(?array $value): void {
        $this->events = $value;
    }

    /**
     * Sets the label property value. Optional human label for the endpoint.
     * @param string|null $value Value to set for the label property.
    */
    public function setLabel(?string $value): void {
        $this->label = $value;
    }

    /**
     * Sets the leagueId property value. League id - creates a league-scoped endpoint; requires current league ADMIN membership; gated on the league owner's plan.
     * @param string|null $value Value to set for the leagueId property.
    */
    public function setLeagueId(?string $value): void {
        $this->leagueId = $value;
    }

    /**
     * Sets the organizationId property value. Organization id - creates an endpoint for the events of that organization, its teams and the tournaments it hosts; requires that you are its OWNER or an ADMIN.
     * @param string|null $value Value to set for the organizationId property.
    */
    public function setOrganizationId(?string $value): void {
        $this->organizationId = $value;
    }

    /**
     * Sets the teamId property value. Team id - creates an endpoint for the events of that team and its matches; requires that you are its captain or a co-captain.
     * @param string|null $value Value to set for the teamId property.
    */
    public function setTeamId(?string $value): void {
        $this->teamId = $value;
    }

    /**
     * Sets the url property value. HTTPS endpoint URL. Private/loopback/metadata hosts are rejected.
     * @param string|null $value Value to set for the url property.
    */
    public function setUrl(?string $value): void {
        $this->url = $value;
    }

}
