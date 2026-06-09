package ec.edu.controller;

import ec.edu.dto.BookingMovieBiteDTO;
import ec.edu.dto.BookingMovieBitesRequest;
import ec.edu.model.BookingMovieBites;
import ec.edu.service.BookingMovieBitesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@Tag(name = "Booking Movie Bites Management", description = "API endpoints for managing movie concessions with bookings")
public class BookingMovieBitesController {

    @Autowired
    private BookingMovieBitesService bookingMovieBitesService;

    @PostMapping("/addmoviebiteswithbooking")
    @Operation(summary = "Add Movie Bites with Booking", description = "Add movie concessions and snacks to an existing booking")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Movie bites added to booking successfully"),
        @ApiResponse(responseCode = "400", description = "Failed to add movie bites - invalid request"),
        @ApiResponse(responseCode = "404", description = "Booking not found")
    })
    public ResponseEntity<?> addMovieBitesWithBooking(
            @Parameter(description = "Booking movie bites request with booking ID and snacks list", required = true) 
            @RequestBody BookingMovieBitesRequest request) {
        try {
            bookingMovieBitesService.saveBookingMovieBites(request.getBookingTicketId(), request.getSnacks());
            return ResponseEntity.ok("Booking movie bites saved successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to save booking movie bites: " + e.getMessage());
        }
    }
}
