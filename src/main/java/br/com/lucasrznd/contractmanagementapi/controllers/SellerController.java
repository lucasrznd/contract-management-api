package br.com.lucasrznd.contractmanagementapi.controllers;

import br.com.lucasrznd.contractmanagementapi.controllers.exceptions.StandardError;
import br.com.lucasrznd.contractmanagementapi.dtos.request.SellerRequest;
import br.com.lucasrznd.contractmanagementapi.dtos.request.UpdateSellerRequest;
import br.com.lucasrznd.contractmanagementapi.dtos.response.SellerResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE;

@Tag(name = "SellerController", description = "Controller responsible for sellers operations")
@RequestMapping("/sellers")
public interface SellerController {

    @Operation(summary = "Save new seller")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Seller created", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = SellerResponse.class))),
            @ApiResponse(responseCode = "400", description = "Bad request", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class))),
            @ApiResponse(responseCode = "413", description = "Image too large", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class)))
    })
    @PostMapping(consumes = MULTIPART_FORM_DATA_VALUE)
    ResponseEntity<SellerResponse> save(@ModelAttribute @Valid final SellerRequest request);

    @Operation(summary = "Find all sellers (paginated)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sellers found", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE)),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class)))
    })
    @GetMapping
    ResponseEntity<Page<SellerResponse>> findAll(@Parameter(description = "Text to search by name or phone number (case and accent insensitive)", example = "joao")
                                                 @RequestParam(name = "text", required = false) String text,
                                                 @ParameterObject @PageableDefault(sort = "id") Pageable pageable);

    @Operation(summary = "Find seller by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Seller founded", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = SellerResponse.class))),
            @ApiResponse(responseCode = "400", description = "Bad request", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class))),
            @ApiResponse(responseCode = "404", description = "Seller not found", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class)))
    })
    @GetMapping("/{id}")
    ResponseEntity<SellerResponse> findById(@Parameter(description = "Seller id", required = true, example = "0196f8a2-7c3e-7a41-9b2d-5e8f4c1a2b3c")
                                            @PathVariable(name = "id") UUID id);

    @Operation(summary = "Update seller")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Seller updated", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = SellerResponse.class))),
            @ApiResponse(responseCode = "400", description = "Bad request", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class))),
            @ApiResponse(responseCode = "404", description = "Seller not found", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class))),
            @ApiResponse(responseCode = "413", description = "Image too large", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class)))
    })
    @PutMapping(value = "/{id}", consumes = MULTIPART_FORM_DATA_VALUE)
    ResponseEntity<SellerResponse> update(@Parameter(description = "Seller id", required = true, example = "0196f8a2-7c3e-7a41-9b2d-5e8f4c1a2b3c")
                                          @PathVariable(name = "id") UUID id,
                                          @ModelAttribute @Valid UpdateSellerRequest request);

    @Operation(summary = "Delete seller")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Seller deleted"),
            @ApiResponse(responseCode = "400", description = "Bad request", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class))),
            @ApiResponse(responseCode = "404", description = "Seller not found", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = StandardError.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(
                    mediaType = APPLICATION_JSON_VALUE, array = @ArraySchema(schema = @Schema(implementation = StandardError.class))))
    })
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@Parameter(description = "Seller id", required = true, example = "0196f8a2-7c3e-7a41-9b2d-5e8f4c1a2b3c")
                                @PathVariable(name = "id") UUID id);

}
