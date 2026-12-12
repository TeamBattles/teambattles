require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './kick'
require_relative './streams/streams_request_builder'

module TeamBattlesSdk
    module Generated
        module Kick
            ## 
            # Builds and executes requests for operations under #kick
            class KickRequestBuilder < MicrosoftKiotaAbstractions::BaseRequestBuilder
                
                ## 
                # The streams property
                def streams()
                    return TeamBattlesSdk::Generated::Kick::Streams::StreamsRequestBuilder.new(@path_parameters, @request_adapter)
                end
                ## 
                ## Instantiates a new KickRequestBuilder and sets the default values.
                ## @param path_parameters Path parameters for the request
                ## @param request_adapter The request adapter to use to execute the requests.
                ## @return a void
                ## 
                def initialize(path_parameters, request_adapter)
                    super(path_parameters, request_adapter, "{+baseurl}/kick")
                end
            end
        end
    end
end
