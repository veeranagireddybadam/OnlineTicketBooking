package ec.edu.controller;

import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ec.edu.dto.CrewAndCastDTO;
import ec.edu.model.CrewAndCast;
import ec.edu.service.CrewAndCastService;

@CrossOrigin("*")
@RestController
@Tag(name = "Crew and Cast Management", description = "API endpoints for managing movie crew and cast members")
public class CrewAndCastController {

    @Autowired
    private CrewAndCastService crewandcastService;

    @PostMapping("/saveCrewAndCast")
    @Operation(summary = "Create Crew and Cast Member", description = "Add a new crew or cast member to a movie")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Crew/Cast member created successfully", 
                   content = @Content(mediaType = "application/json", 
                   schema = @Schema(implementation = CrewAndCast.class))),
        @ApiResponse(responseCode = "400", description = "Invalid crew/cast data", content = @Content)
    })
    public ResponseEntity<CrewAndCast> createCrewAndCast(
            @Parameter(description = "Crew and cast member details", required = true) 
            @RequestBody CrewAndCastDTO crewAndCastDTO) {
        CrewAndCast savedCrewAndCast = crewandcastService.saveCrewAndCast(crewAndCastDTO);
        return new ResponseEntity<>(savedCrewAndCast, HttpStatus.CREATED);
    }

    @GetMapping("/fetchallCrewAndCast")
    @Operation(summary = "Get All Crew and Cast Members", description = "Retrieve a list of all crew and cast members")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Crew and cast members retrieved successfully", 
                   content = @Content(mediaType = "application/json", 
                   schema = @Schema(implementation = List.class)))
    })
    public ResponseEntity<List<CrewAndCastDTO>> getAllCrewAndCast() {
        List<CrewAndCastDTO> crewAndCastList = crewandcastService.getAllCrewAndCast();
        return new ResponseEntity<>(crewAndCastList, HttpStatus.OK);
    }

    @GetMapping("/fetchByCrewAndCast/{member_id}")
    @Operation(summary = "Get Crew and Cast Member by ID", description = "Retrieve a specific crew or cast member by their ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Crew/Cast member found", 
                   content = @Content(mediaType = "application/json", 
                   schema = @Schema(implementation = CrewAndCastDTO.class))),
        @ApiResponse(responseCode = "404", description = "Crew/Cast member not found", content = @Content)
    })
    public ResponseEntity<CrewAndCastDTO> getCrewAndCastById(
            @Parameter(description = "ID of the crew/cast member to retrieve", required = true) 
            @PathVariable int member_id) {
        CrewAndCastDTO crewandcastDTO = crewandcastService.getCrewAndCastById(member_id);
        return new ResponseEntity<>(crewandcastDTO, HttpStatus.OK);
    }

    @PutMapping("/updatefetchCrewAndCast/{member_id}")
    @Operation(summary = "Update Crew and Cast Member", description = "Update an existing crew or cast member's details")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Crew/Cast member updated successfully", 
                   content = @Content(mediaType = "application/json", 
                   schema = @Schema(implementation = CrewAndCast.class))),
        @ApiResponse(responseCode = "404", description = "Crew/Cast member not found", content = @Content),
        @ApiResponse(responseCode = "400", description = "Invalid crew/cast data", content = @Content)
    })
    public ResponseEntity<CrewAndCast> updateCrewAndCast(
            @Parameter(description = "ID of the crew/cast member to update", required = true) 
            @PathVariable int member_id, 
            @Parameter(description = "Updated crew and cast member details", required = true) 
            @RequestBody CrewAndCast crewandcast) {
        CrewAndCast updatedCrewAndCast = crewandcastService.updateCrewAndCast(member_id, crewandcast);
        return new ResponseEntity<>(updatedCrewAndCast, HttpStatus.OK);
    }

    @DeleteMapping("/API/DeleteCrewAndCastService/{member_id}")
    @Operation(summary = "Delete Crew and Cast Member", description = "Delete a crew or cast member by their ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Crew/Cast member deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Crew/Cast member not found", content = @Content)
    })
    public ResponseEntity<String> deleteCrewAndCast(
            @Parameter(description = "ID of the crew/cast member to delete", required = true) 
            @PathVariable int member_id) {
        crewandcastService.deleteCrewAndCast(member_id);
        return new ResponseEntity<>("deleted with crewandcast id: " + member_id, HttpStatus.OK);
    }

    @GetMapping("/movies/{movieId}/crewAndCast")
    @Operation(summary = "Get Crew and Cast by Movie ID", description = "Retrieve all crew and cast members for a specific movie")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Crew and cast members retrieved successfully", 
                   content = @Content(mediaType = "application/json", 
                   schema = @Schema(implementation = List.class))),
        @ApiResponse(responseCode = "404", description = "Movie not found", content = @Content)
    })
    public ResponseEntity<List<CrewAndCastDTO>> getCrewAndCastByMovie(
            @Parameter(description = "ID of the movie to get crew and cast for", required = true) 
            @PathVariable int movieId) {
        List<CrewAndCastDTO> crewAndCastList = crewandcastService.getCrewAndCastByMovieId(movieId);
        return new ResponseEntity<>(crewAndCastList, HttpStatus.OK);
    }
}
