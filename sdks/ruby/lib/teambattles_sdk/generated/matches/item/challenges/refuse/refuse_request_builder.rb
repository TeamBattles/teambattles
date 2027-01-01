require 'microsoft_kiota_abstractions'
require_relative '../../../../models/error'
require_relative '../../../../models/refuse_challenge_request_body'
require_relative '../../../../models/refuse_challenge_response'
require_relative '../../../../team_battles_sdk::_generated'
require_relative '../../../matches'
require_relative '../../item'
require_relative '../challenges'
require_relative './refuse'

module TeamBattlesSdk
    module Generated
        module Matches
            module Item
                module Challenges
                    module Refuse
                        ## 
                        # Builds and executes requests for operations under #matches#{matchId}#challenges#refuse
                        class RefuseRequestBuilder < MicrosoftKiotaAbstractions::BaseRequestBuilder
                            
                            ## 
                            ## Instantiates a new RefuseRequestBuilder and sets the default values.
                            ## @param path_parameters Path parameters for the request
                            ## @param request_adapter The request adapter to use to execute the requests.
                            ## @return a void
                            ## 
                            def initialize(path_parameters, request_adapter)
                                super(path_parameters, request_adapter, "{+baseurl}/matches/{matchId}/challenges/refuse")
                            end
                            ## 
                            ## Refuses a pending challenge as the personal API key owner. The owner must be a captain, co-captain, or org owner of the challenged team. Refusing a league challenge counts as a forfeit by the challenged team and adds the league's refuse penalty, unless the league has changed its rules so that the challenge can no longer be accepted, or the challenging team has too few players for the league. The challenging team gets no win, XP or league points for it. Within 24 hours of another match of the same two teams it moves no XP, and within the league's own wait between two such matches no league points. Requires matches.user_matches:read-write and API writes access. Supports an optional `Idempotency-Key` header for safe retries.
                            ## @param body Refuses a pending challenge as the API key owner.
                            ## @param request_configuration Configuration for the request such as headers, query parameters, and middleware options.
                            ## @return a Fiber of refuse_challenge_response
                            ## 
                            def post(body, request_configuration=nil)
                                raise StandardError, 'body cannot be null' if body.nil?
                                request_info = self.to_post_request_information(
                                    body, request_configuration
                                )
                                error_mapping = Hash.new
                                error_mapping["400"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                                error_mapping["401"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                                error_mapping["403"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                                error_mapping["404"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                                error_mapping["409"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                                error_mapping["429"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                                error_mapping["500"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                                return @request_adapter.send_async(request_info, lambda {|pn| TeamBattlesSdk::Generated::Models::RefuseChallengeResponse.create_from_discriminator_value(pn) }, error_mapping)
                            end
                            ## 
                            ## Refuses a pending challenge as the personal API key owner. The owner must be a captain, co-captain, or org owner of the challenged team. Refusing a league challenge counts as a forfeit by the challenged team and adds the league's refuse penalty, unless the league has changed its rules so that the challenge can no longer be accepted, or the challenging team has too few players for the league. The challenging team gets no win, XP or league points for it. Within 24 hours of another match of the same two teams it moves no XP, and within the league's own wait between two such matches no league points. Requires matches.user_matches:read-write and API writes access. Supports an optional `Idempotency-Key` header for safe retries.
                            ## @param body Refuses a pending challenge as the API key owner.
                            ## @param request_configuration Configuration for the request such as headers, query parameters, and middleware options.
                            ## @return a request_information
                            ## 
                            def to_post_request_information(body, request_configuration=nil)
                                raise StandardError, 'body cannot be null' if body.nil?
                                request_info = MicrosoftKiotaAbstractions::RequestInformation.new()
                                unless request_configuration.nil?
                                    request_info.add_headers_from_raw_object(request_configuration.headers)
                                    request_info.add_request_options(request_configuration.options)
                                end
                                request_info.set_content_from_parsable(@request_adapter, 'application/json', body)
                                request_info.url_template = @url_template
                                request_info.path_parameters = @path_parameters
                                request_info.http_method = :POST
                                request_info.headers.try_add('Accept', 'application/json')
                                return request_info
                            end
                            ## 
                            ## Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
                            ## @param raw_url The raw URL to use for the request builder.
                            ## @return a refuse_request_builder
                            ## 
                            def with_url(raw_url)
                                raise StandardError, 'raw_url cannot be null' if raw_url.nil?
                                return RefuseRequestBuilder.new(raw_url, @request_adapter)
                            end
                        end
                    end
                end
            end
        end
    end
end
