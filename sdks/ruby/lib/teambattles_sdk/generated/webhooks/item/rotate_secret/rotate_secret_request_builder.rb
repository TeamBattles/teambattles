require 'microsoft_kiota_abstractions'
require_relative '../../../models/error'
require_relative '../../../models/webhook_secret'
require_relative '../../../team_battles_sdk::_generated'
require_relative '../../webhooks'
require_relative '../item'
require_relative './rotate_secret'

module TeamBattlesSdk
    module Generated
        module Webhooks
            module Item
                module RotateSecret
                    ## 
                    # Builds and executes requests for operations under #webhooks#{id}#rotate-secret
                    class RotateSecretRequestBuilder < MicrosoftKiotaAbstractions::BaseRequestBuilder
                        
                        ## 
                        ## Instantiates a new RotateSecretRequestBuilder and sets the default values.
                        ## @param path_parameters Path parameters for the request
                        ## @param request_adapter The request adapter to use to execute the requests.
                        ## @return a void
                        ## 
                        def initialize(path_parameters, request_adapter)
                            super(path_parameters, request_adapter, "{+baseurl}/webhooks/{id}/rotate-secret")
                        end
                        ## 
                        ## Rotates the endpoint's signing secret. The previous secret keeps signing for a 24h grace window so consumers can update without missing deliveries. Returns the new secret ONCE. Requires the webhooks.manage permission; an endpoint of a league, team or organization additionally requires that you still run it (league ADMIN or above, team captain or co-captain, organization OWNER or ADMIN), and one of a league the webhooks feature on the league owner's plan. Answers 403 error_api_feature_required for an endpoint that stopped because your developer plan ended, 404 error_team_not_found or error_org_not_found for one whose team or organization was deleted, and 400 error_league_shutdown for one whose league was shut down.
                        ## @param request_configuration Configuration for the request such as headers, query parameters, and middleware options.
                        ## @return a Fiber of webhook_secret
                        ## 
                        def post(request_configuration=nil)
                            request_info = self.to_post_request_information(
                                request_configuration
                            )
                            error_mapping = Hash.new
                            error_mapping["400"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                            error_mapping["401"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                            error_mapping["403"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                            error_mapping["404"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                            error_mapping["429"] = lambda {|pn| TeamBattlesSdk::Generated::Models::Error.create_from_discriminator_value(pn) }
                            return @request_adapter.send_async(request_info, lambda {|pn| TeamBattlesSdk::Generated::Models::WebhookSecret.create_from_discriminator_value(pn) }, error_mapping)
                        end
                        ## 
                        ## Rotates the endpoint's signing secret. The previous secret keeps signing for a 24h grace window so consumers can update without missing deliveries. Returns the new secret ONCE. Requires the webhooks.manage permission; an endpoint of a league, team or organization additionally requires that you still run it (league ADMIN or above, team captain or co-captain, organization OWNER or ADMIN), and one of a league the webhooks feature on the league owner's plan. Answers 403 error_api_feature_required for an endpoint that stopped because your developer plan ended, 404 error_team_not_found or error_org_not_found for one whose team or organization was deleted, and 400 error_league_shutdown for one whose league was shut down.
                        ## @param request_configuration Configuration for the request such as headers, query parameters, and middleware options.
                        ## @return a request_information
                        ## 
                        def to_post_request_information(request_configuration=nil)
                            request_info = MicrosoftKiotaAbstractions::RequestInformation.new()
                            unless request_configuration.nil?
                                request_info.add_headers_from_raw_object(request_configuration.headers)
                                request_info.add_request_options(request_configuration.options)
                            end
                            request_info.url_template = @url_template
                            request_info.path_parameters = @path_parameters
                            request_info.http_method = :POST
                            request_info.headers.try_add('Accept', 'application/json')
                            return request_info
                        end
                        ## 
                        ## Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
                        ## @param raw_url The raw URL to use for the request builder.
                        ## @return a rotate_secret_request_builder
                        ## 
                        def with_url(raw_url)
                            raise StandardError, 'raw_url cannot be null' if raw_url.nil?
                            return RotateSecretRequestBuilder.new(raw_url, @request_adapter)
                        end
                    end
                end
            end
        end
    end
end
