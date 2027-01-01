<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * A personal invite to an organization.
*/
class OrgInvite implements Parsable 
{
    /**
     * @var string|null $createdAt Invite time (ISO 8601).
    */
    private ?string $createdAt = null;
    
    /**
     * @var string|null $id Invite ID.
    */
    private ?string $id = null;
    
    /**
     * @var OrgInvite_status|null $status PENDING: the player has not answered the new invite yet.
    */
    private ?OrgInvite_status $status = null;
    
    /**
     * @var string|null $userId User ID of the invited player.
    */
    private ?string $userId = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return OrgInvite
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): OrgInvite {
        return new OrgInvite();
    }

    /**
     * Gets the createdAt property value. Invite time (ISO 8601).
     * @return string|null
    */
    public function getCreatedAt(): ?string {
        return $this->createdAt;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'createdAt' => fn(ParseNode $n) => $o->setCreatedAt($n->getStringValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'status' => fn(ParseNode $n) => $o->setStatus($n->getEnumValue(OrgInvite_status::class)),
            'userId' => fn(ParseNode $n) => $o->setUserId($n->getStringValue()),
        ];
    }

    /**
     * Gets the id property value. Invite ID.
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the status property value. PENDING: the player has not answered the new invite yet.
     * @return OrgInvite_status|null
    */
    public function getStatus(): ?OrgInvite_status {
        return $this->status;
    }

    /**
     * Gets the userId property value. User ID of the invited player.
     * @return string|null
    */
    public function getUserId(): ?string {
        return $this->userId;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('createdAt', $this->getCreatedAt());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeEnumValue('status', $this->getStatus());
        $writer->writeStringValue('userId', $this->getUserId());
    }

    /**
     * Sets the createdAt property value. Invite time (ISO 8601).
     * @param string|null $value Value to set for the createdAt property.
    */
    public function setCreatedAt(?string $value): void {
        $this->createdAt = $value;
    }

    /**
     * Sets the id property value. Invite ID.
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the status property value. PENDING: the player has not answered the new invite yet.
     * @param OrgInvite_status|null $value Value to set for the status property.
    */
    public function setStatus(?OrgInvite_status $value): void {
        $this->status = $value;
    }

    /**
     * Sets the userId property value. User ID of the invited player.
     * @param string|null $value Value to set for the userId property.
    */
    public function setUserId(?string $value): void {
        $this->userId = $value;
    }

}
