<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * API-safe public account connection.
*/
class ApiUserConnection implements Parsable 
{
    /**
     * @var string|null $connectedAt ISO 8601 timestamp.
    */
    private ?string $connectedAt = null;
    
    /**
     * @var string|null $id Connection ID.
    */
    private ?string $id = null;
    
    /**
     * @var bool|null $isPrimary The isPrimary property
    */
    private ?bool $isPrimary = null;
    
    /**
     * @var bool|null $isVerified True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
    */
    private ?bool $isVerified = null;
    
    /**
     * @var string|null $platform Connected platform.
    */
    private ?string $platform = null;
    
    /**
     * @var string|null $url The url property
    */
    private ?string $url = null;
    
    /**
     * @var string|null $username The username property
    */
    private ?string $username = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ApiUserConnection
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ApiUserConnection {
        return new ApiUserConnection();
    }

    /**
     * Gets the connectedAt property value. ISO 8601 timestamp.
     * @return string|null
    */
    public function getConnectedAt(): ?string {
        return $this->connectedAt;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'connectedAt' => fn(ParseNode $n) => $o->setConnectedAt($n->getStringValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'isPrimary' => fn(ParseNode $n) => $o->setIsPrimary($n->getBooleanValue()),
            'isVerified' => fn(ParseNode $n) => $o->setIsVerified($n->getBooleanValue()),
            'platform' => fn(ParseNode $n) => $o->setPlatform($n->getStringValue()),
            'url' => fn(ParseNode $n) => $o->setUrl($n->getStringValue()),
            'username' => fn(ParseNode $n) => $o->setUsername($n->getStringValue()),
        ];
    }

    /**
     * Gets the id property value. Connection ID.
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the isPrimary property value. The isPrimary property
     * @return bool|null
    */
    public function getIsPrimary(): ?bool {
        return $this->isPrimary;
    }

    /**
     * Gets the isVerified property value. True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
     * @return bool|null
    */
    public function getIsVerified(): ?bool {
        return $this->isVerified;
    }

    /**
     * Gets the platform property value. Connected platform.
     * @return string|null
    */
    public function getPlatform(): ?string {
        return $this->platform;
    }

    /**
     * Gets the url property value. The url property
     * @return string|null
    */
    public function getUrl(): ?string {
        return $this->url;
    }

    /**
     * Gets the username property value. The username property
     * @return string|null
    */
    public function getUsername(): ?string {
        return $this->username;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('connectedAt', $this->getConnectedAt());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeBooleanValue('isPrimary', $this->getIsPrimary());
        $writer->writeBooleanValue('isVerified', $this->getIsVerified());
        $writer->writeStringValue('platform', $this->getPlatform());
        $writer->writeStringValue('url', $this->getUrl());
        $writer->writeStringValue('username', $this->getUsername());
    }

    /**
     * Sets the connectedAt property value. ISO 8601 timestamp.
     * @param string|null $value Value to set for the connectedAt property.
    */
    public function setConnectedAt(?string $value): void {
        $this->connectedAt = $value;
    }

    /**
     * Sets the id property value. Connection ID.
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the isPrimary property value. The isPrimary property
     * @param bool|null $value Value to set for the isPrimary property.
    */
    public function setIsPrimary(?bool $value): void {
        $this->isPrimary = $value;
    }

    /**
     * Sets the isVerified property value. True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
     * @param bool|null $value Value to set for the isVerified property.
    */
    public function setIsVerified(?bool $value): void {
        $this->isVerified = $value;
    }

    /**
     * Sets the platform property value. Connected platform.
     * @param string|null $value Value to set for the platform property.
    */
    public function setPlatform(?string $value): void {
        $this->platform = $value;
    }

    /**
     * Sets the url property value. The url property
     * @param string|null $value Value to set for the url property.
    */
    public function setUrl(?string $value): void {
        $this->url = $value;
    }

    /**
     * Sets the username property value. The username property
     * @param string|null $value Value to set for the username property.
    */
    public function setUsername(?string $value): void {
        $this->username = $value;
    }

}
