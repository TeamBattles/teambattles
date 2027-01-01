require 'microsoft_kiota_abstractions'
require_relative '../../../../../models/error'
require_relative '../../../../../models/tournament_remove_participant_body'
require_relative '../../../../../models/tournament_write_ack'
require_relative '../../../../../team_battles_sdk::_generated'
require_relative '../../../../tournaments'
require_relative '../../../item'
require_relative '../../participants'
require_relative '../item'
require_relative './remove'

module TeamBattlesSdk
    module Generated
        module Tournaments
            module Item
                module Participants
                    module Item
                        module Remove
                            ## 
                            # Builds and executes requests for operations under #tournaments#{identifier}#participants#{participantId}#remove
                            class RemoveRequestBuilder < MicrosoftKiotaAbstractions::BaseRequestBuilder
                                
                                ## 
                                ## Instantiates a new RemoveRequestBuilder and sets the default values.
                                ## @param path_parameters Path parameters for the request
                                ## @param request_adapter The request adapter to use to execute the requests.
                                ## @return a void
                                ## 
                                def initialize(path_parameters, request_adapter)
                                    super(path_parameters, request_adapter, "{+baseurl}/tournaments/{identifier}/participants/{participantId}/remove")
                                end
                                ## 
                                ## Takes a team out of a tournament. Before the start, the participant becomes REMOVED, and the participant count goes down by one if the team was APPROVED. The team's captains are notified that it was removed, without the `reason`, which only the activity feed shows.Once the tournament has started, an APPROVED team has its places in the bracket, so removing it does exactly what POST /tournaments/{identifier}/participants/{participantId}/disqualify does: the participant becomes DISQUALIFIED, its remaining opponents advance by walkover, its linked matches are terminated, and its captain is notified. The participant count stays as it is, except in a SWISS, where it goes down by one and a waiting application can take the place while another round will follow. Re-read the bracket afterwards. A team that is disqualified already stays so.In both cases the team's outbound free-agent offers are expired and the free agents it had picked up are released back to the pool. Requires the tournaments registration capability and MANAGER authority on the tournament - a tournament MODERATOR qualifies.
                                ## @param body Participant removal payload.
                                ## @param request_configuration Configuration for the request such as headers, query parameters, and middleware options.
                                ## @return a Fiber of tournament_write_ack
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
                                    error_mapping["429"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                                    error_mapping["500"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                                    return @request_adapter.send_async(request_info, lambda {|pn| TeamBattlesSdk::Generated::Models::TournamentWriteAck.create_from_discriminator_value(pn) }, error_mapping)
                                end
                                ## 
                                ## Takes a team out of a tournament. Before the start, the participant becomes REMOVED, and the participant count goes down by one if the team was APPROVED. The team's captains are notified that it was removed, without the `reason`, which only the activity feed shows.Once the tournament has started, an APPROVED team has its places in the bracket, so removing it does exactly what POST /tournaments/{identifier}/participants/{participantId}/disqualify does: the participant becomes DISQUALIFIED, its remaining opponents advance by walkover, its linked matches are terminated, and its captain is notified. The participant count stays as it is, except in a SWISS, where it goes down by one and a waiting application can take the place while another round will follow. Re-read the bracket afterwards. A team that is disqualified already stays so.In both cases the team's outbound free-agent offers are expired and the free agents it had picked up are released back to the pool. Requires the tournaments registration capability and MANAGER authority on the tournament - a tournament MODERATOR qualifies.
                                ## @param body Participant removal payload.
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
                                ## @return a remove_request_builder
                                ## 
                                def with_url(raw_url)
                                    raise StandardError, 'raw_url cannot be null' if raw_url.nil?
                                    return RemoveRequestBuilder.new(raw_url, @request_adapter)
                                end
                            end
                        end
                    end
                end
            end
        end
    end
end
