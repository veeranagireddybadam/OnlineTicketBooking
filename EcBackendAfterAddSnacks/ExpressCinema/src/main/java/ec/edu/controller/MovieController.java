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
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import ec.edu.dto.MovieDTO;
import ec.edu.model.Movie;
import ec.edu.service.MovieService;

@RestController
@CrossOrigin
@Tag(name = "Movie Management", description = "API endpoints for managing movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @PostMapping("/saveMovie")
    @Operation(summary = "Create Movie", description = "Create a new movie with details")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Movie created successfully", 
                   content = @Content(mediaType = "application/json", 
                   schema = @Schema(implementation = Movie.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input data", 
                   content = @Content)
    })
    public ResponseEntity<Movie> createMovie(
            @Parameter(description = "Movie details", required = true) 
            @RequestBody MovieDTO movieDTO) {
        Movie movie = movieService.createMovie(movieDTO);
        return new ResponseEntity<>(movie, HttpStatus.CREATED);
    }

    @GetMapping("/fetchAllMovies")
    @Operation(summary = "Get All Movies", description = "Retrieve a list of all available movies")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Movies retrieved successfully", 
                   content = @Content(mediaType = "application/json", 
                   schema = @Schema(implementation = List.class)))
    })
    public ResponseEntity<List<MovieDTO>> fetchAllMovies() {
    	List<MovieDTO> moviedtos=movieService.getAllMovies();
        return new ResponseEntity<>(moviedtos, HttpStatus.OK);
    }

    @GetMapping("/fetchMovie/{movieId}")
    @Operation(summary = "Get Movie by ID", description = "Retrieve a specific movie by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Movie found", 
                   content = @Content(mediaType = "application/json", 
                   schema = @Schema(implementation = MovieDTO.class))),
        @ApiResponse(responseCode = "404", description = "Movie not found", 
                   content = @Content)
    })
    public ResponseEntity<MovieDTO> fetchMovie(
            @Parameter(description = "ID of the movie to retrieve", required = true) 
            @PathVariable int movieId) {
    	MovieDTO movieDTO=movieService.getMovieById(movieId);
        return new ResponseEntity<>(movieDTO, HttpStatus.OK);
    }

    @PutMapping("/updateMovie/{movieId}")
    @Operation(summary = "Update Movie", description = "Update an existing movie's details")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Movie updated successfully", 
                   content = @Content(mediaType = "application/json", 
                   schema = @Schema(implementation = Movie.class))),
        @ApiResponse(responseCode = "404", description = "Movie not found", 
                   content = @Content),
        @ApiResponse(responseCode = "400", description = "Invalid input data", 
                   content = @Content)
    })
    public ResponseEntity<Movie> updateMovie(
            @Parameter(description = "ID of the movie to update", required = true) 
            @PathVariable int movieId, 
            @Parameter(description = "Updated movie details", required = true) 
            @RequestBody MovieDTO movieDTO) {
        Movie movie = movieService.updateMovie(movieId, movieDTO);
        return new ResponseEntity<>(movie, HttpStatus.OK);
    }

    @DeleteMapping("/deleteMovie/{movieId}")
    @Operation(summary = "Delete Movie", description = "Delete a movie by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Movie deleted successfully", 
                   content = @Content(mediaType = "application/json")),
        @ApiResponse(responseCode = "404", description = "Movie not found", 
                   content = @Content)
    })
    public ResponseEntity<String> deleteMovie(
            @Parameter(description = "ID of the movie to delete", required = true) 
            @PathVariable int movieId) {
        movieService.deleteMovie(movieId);
        return new ResponseEntity<>("Deleted movie with ID " + movieId, HttpStatus.OK);
    }
}

