<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

/**
 * Game-scoped playlist definition.
*/
class ApiGamePlaylist implements Parsable 
{
    /**
     * @var array<string>|null $allowedGameModeIds The allowedGameModeIds property
    */
    private ?array $allowedGameModeIds = null;
    
    /**
     * @var string|null $descriptionKey The descriptionKey property
    */
    private ?string $descriptionKey = null;
    
    /**
     * @var string|null $id Playlist ID/slug, unique within its game.
    */
    private ?string $id = null;
    
    /**
     * @var string|null $image The image property
    */
    private ?string $image = null;
    
    /**
     * @var string|null $nameKey The nameKey property
    */
    private ?string $nameKey = null;
    
    /**
     * @var string|null $playlistId ID to send when you create a team or create or update a tournament. Null if the game has no such playlist to send.
    */
    private ?string $playlistId = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ApiGamePlaylist
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ApiGamePlaylist {
        return new ApiGamePlaylist();
    }

    /**
     * Gets the allowedGameModeIds property value. The allowedGameModeIds property
     * @return array<string>|null
    */
    public function getAllowedGameModeIds(): ?array {
        return $this->allowedGameModeIds;
    }

    /**
     * Gets the descriptionKey property value. The descriptionKey property
     * @return string|null
    */
    public function getDescriptionKey(): ?string {
        return $this->descriptionKey;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'allowedGameModeIds' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setAllowedGameModeIds($val);
            },
            'descriptionKey' => fn(ParseNode $n) => $o->setDescriptionKey($n->getStringValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'image' => fn(ParseNode $n) => $o->setImage($n->getStringValue()),
            'nameKey' => fn(ParseNode $n) => $o->setNameKey($n->getStringValue()),
            'playlistId' => fn(ParseNode $n) => $o->setPlaylistId($n->getStringValue()),
        ];
    }

    /**
     * Gets the id property value. Playlist ID/slug, unique within its game.
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the image property value. The image property
     * @return string|null
    */
    public function getImage(): ?string {
        return $this->image;
    }

    /**
     * Gets the nameKey property value. The nameKey property
     * @return string|null
    */
    public function getNameKey(): ?string {
        return $this->nameKey;
    }

    /**
     * Gets the playlistId property value. ID to send when you create a team or create or update a tournament. Null if the game has no such playlist to send.
     * @return string|null
    */
    public function getPlaylistId(): ?string {
        return $this->playlistId;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfPrimitiveValues('allowedGameModeIds', $this->getAllowedGameModeIds());
        $writer->writeStringValue('descriptionKey', $this->getDescriptionKey());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeStringValue('image', $this->getImage());
        $writer->writeStringValue('nameKey', $this->getNameKey());
        $writer->writeStringValue('playlistId', $this->getPlaylistId());
    }

    /**
     * Sets the allowedGameModeIds property value. The allowedGameModeIds property
     * @param array<string>|null $value Value to set for the allowedGameModeIds property.
    */
    public function setAllowedGameModeIds(?array $value): void {
        $this->allowedGameModeIds = $value;
    }

    /**
     * Sets the descriptionKey property value. The descriptionKey property
     * @param string|null $value Value to set for the descriptionKey property.
    */
    public function setDescriptionKey(?string $value): void {
        $this->descriptionKey = $value;
    }

    /**
     * Sets the id property value. Playlist ID/slug, unique within its game.
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the image property value. The image property
     * @param string|null $value Value to set for the image property.
    */
    public function setImage(?string $value): void {
        $this->image = $value;
    }

    /**
     * Sets the nameKey property value. The nameKey property
     * @param string|null $value Value to set for the nameKey property.
    */
    public function setNameKey(?string $value): void {
        $this->nameKey = $value;
    }

    /**
     * Sets the playlistId property value. ID to send when you create a team or create or update a tournament. Null if the game has no such playlist to send.
     * @param string|null $value Value to set for the playlistId property.
    */
    public function setPlaylistId(?string $value): void {
        $this->playlistId = $value;
    }

}
