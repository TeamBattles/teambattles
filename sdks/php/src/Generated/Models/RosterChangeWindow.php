<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

class RosterChangeWindow implements Parsable 
{
    /**
     * @var array<string>|null $days The days property
    */
    private ?array $days = null;
    
    /**
     * @var RosterChangeWindow_time|null $time The time property
    */
    private ?RosterChangeWindow_time $time = null;
    
    /**
     * @var string|null $timezone The timezone property
    */
    private ?string $timezone = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return RosterChangeWindow
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): RosterChangeWindow {
        return new RosterChangeWindow();
    }

    /**
     * Gets the days property value. The days property
     * @return array<string>|null
    */
    public function getDays(): ?array {
        return $this->days;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'days' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setDays($val);
            },
            'time' => fn(ParseNode $n) => $o->setTime($n->getObjectValue([RosterChangeWindow_time::class, 'createFromDiscriminatorValue'])),
            'timezone' => fn(ParseNode $n) => $o->setTimezone($n->getStringValue()),
        ];
    }

    /**
     * Gets the time property value. The time property
     * @return RosterChangeWindow_time|null
    */
    public function getTime(): ?RosterChangeWindow_time {
        return $this->time;
    }

    /**
     * Gets the timezone property value. The timezone property
     * @return string|null
    */
    public function getTimezone(): ?string {
        return $this->timezone;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfPrimitiveValues('days', $this->getDays());
        $writer->writeObjectValue('time', $this->getTime());
        $writer->writeStringValue('timezone', $this->getTimezone());
    }

    /**
     * Sets the days property value. The days property
     * @param array<string>|null $value Value to set for the days property.
    */
    public function setDays(?array $value): void {
        $this->days = $value;
    }

    /**
     * Sets the time property value. The time property
     * @param RosterChangeWindow_time|null $value Value to set for the time property.
    */
    public function setTime(?RosterChangeWindow_time $value): void {
        $this->time = $value;
    }

    /**
     * Sets the timezone property value. The timezone property
     * @param string|null $value Value to set for the timezone property.
    */
    public function setTimezone(?string $value): void {
        $this->timezone = $value;
    }

}
