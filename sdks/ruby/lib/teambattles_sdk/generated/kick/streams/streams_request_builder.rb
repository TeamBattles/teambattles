require 'microsoft_kiota_abstractions'
require_relative '../../team_battles_sdk::_generated'
require_relative '../kick'
require_relative './history/history_request_builder'
require_relative './signals/signals_request_builder'
require_relative './streams'

module TeamBattlesSdk
    module Generated
        module Kick
            module Streams
                ## 
                # Builds and executes requests for operations under #kick#streams
                class StreamsRequestBuilder < MicrosoftKiotaAbstractions::BaseRequestBuilder
                    
                    ## 
                    # The history property
                    def history()
                        return TeamBattlesSdk::Generated::Kick::Streams::History::HistoryRequestBuilder.new(@path_parameters, @request_adapter)
                    end
                    ## 
                    # The signals property
                    def signals()
                        return TeamBattlesSdk::Generated::Kick::Streams::Signals::SignalsRequestBuilder.new(@path_parameters, @request_adapter)
                    end
                    ## 
                    ## Instantiates a new StreamsRequestBuilder and sets the default values.
                    ## @param path_parameters Path parameters for the request
                    ## @param request_adapter The request adapter to use to execute the requests.
                    ## @return a void
                    ## 
                    def initialize(path_parameters, request_adapter)
                        super(path_parameters, request_adapter, "{+baseurl}/kick/streams")
                    end
                end
            end
        end
    end
end
