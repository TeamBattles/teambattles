// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// Per-round best-of overrides, keyed by round key: `R1`, `R2` and so on, or `W1` and `L1` and so on in a double elimination. `GF` is the final of both elimination formats, however many entrants come. In a single elimination it wins over the number of that round, which depends on the entrant count. `GF2` is the second final of a BRACKET_RESET. A key of a round that the bracket does not get is ignored.
class TournamentFormatConfigBestOfLadderOverrides implements AdditionalDataHolder, Parsable {
    ///  Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    @override
    Map<String, Object?> additionalData;
    /// Instantiates a new [TournamentFormatConfigBestOfLadderOverrides] and sets the default values.
    TournamentFormatConfigBestOfLadderOverrides() :  
        additionalData = {};
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static TournamentFormatConfigBestOfLadderOverrides createFromDiscriminatorValue(ParseNode parseNode) {
        return TournamentFormatConfigBestOfLadderOverrides();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeAdditionalData(additionalData);
    }
}
