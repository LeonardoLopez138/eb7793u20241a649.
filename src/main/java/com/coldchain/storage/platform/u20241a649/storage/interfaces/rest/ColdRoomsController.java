package com.coldchain.storage.platform.u20241a649.storage.interfaces.rest;

import com.coldchain.storage.platform.u20241a649.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u20241a649.storage.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u20241a649.storage.interfaces.rest.resources.ColdRoomResource;
import com.coldchain.storage.platform.u20241a649.storage.interfaces.rest.transform.ColdRoomResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/cold-rooms", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Cold Rooms", description = "Cold room query endpoints")
public class ColdRoomsController {
    private final ColdRoomQueryService coldRoomQueryService;
    public ColdRoomsController(ColdRoomQueryService coldRoomQueryService) {
        this.coldRoomQueryService = coldRoomQueryService;
    }

    @GetMapping
    @Operation(summary = "Get all cold rooms", description = "Returns all cold room with its calculated status")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cold rooms retrieved successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = ColdRoomResource.class)))),
            @ApiResponse(responseCode = "500", description = "Unexpected error", content = @Content)
    })
    public ResponseEntity<List<ColdRoomResource>> getAllColdRooms() {
        var rooms = coldRoomQueryService.handle(new GetAllColdRoomsQuery()).stream()
                .map(ColdRoomResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(rooms);}
}