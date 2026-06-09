package ec.edu.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import ec.edu.dto.BookingTicketNumberDTO;
import ec.edu.model.BookingTicketNumber;
import ec.edu.service.BookingTicketNumberService;

@RestController
@CrossOrigin("*")
@Tag(name = "Booking Ticket Number Management", description = "API endpoints for managing booking ticket numbers and seat allocations")
public class BookingTicketNumberController {
	
    @Autowired
    private BookingTicketNumberService bookingTicketNumberService;
	
	@PostMapping("/addbookingticketnumber")
	@Operation(summary = "Add Booking Ticket Number", description = "Add a new booking ticket number for seat allocation")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "201", description = "Booking ticket number created successfully", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = BookingTicketNumber.class))),
	    @ApiResponse(responseCode = "400", description = "Invalid booking ticket number data", content = @Content)
	})
    public BookingTicketNumber addBookingTicketNumbers(
            @Parameter(description = "Booking ticket number details", required = true) 
            @RequestBody BookingTicketNumberDTO dto) {
        return bookingTicketNumberService.saveBookingTicketNumber(dto);
    }

}
