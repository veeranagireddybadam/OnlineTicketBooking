package ec.edu.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;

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

import ec.edu.dto.BookingHistoryDTO;
import ec.edu.dto.BookingRequestDTO;
import ec.edu.dto.BookingTicketDTO;
import ec.edu.model.BookingTicket;
import ec.edu.model.BookingTicketNumber;
import ec.edu.model.MovieSetup;
import ec.edu.model.SeatNumberAllocation;
import ec.edu.model.User;
import ec.edu.repository.BookingTicketRepository;
import ec.edu.service.BookingTicketService;
import ec.edu.service.MovieSetupService;
import ec.edu.service.SeatNumberAllocationService;
import ec.edu.service.UserService;

@RestController
@CrossOrigin("*")
@Tag(name = "Booking Ticket Management", description = "API endpoints for managing booking tickets and seat reservations")
public class BookingTicketController {
	
	@Autowired
	private BookingTicketService bookingticketService;

    @Autowired
    private UserService userService;

    @Autowired
    private MovieSetupService movieSetupService;

    @Autowired
    private SeatNumberAllocationService seatNumberAllocationService;
    
    @Autowired
    private BookingTicketRepository bookingTicketRepository;
    
 
    
	
	@PostMapping("/saveBookingTicket")
	@Operation(summary = "Create Booking Ticket", description = "Create a new booking ticket with details")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "201", description = "Booking ticket created successfully", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = BookingTicket.class))),
	    @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content)
	})
	public ResponseEntity<BookingTicket>createBookingTicket(
	        @Parameter(description = "Booking ticket details", required = true) 
	        @RequestBody BookingTicketDTO bookingticketDTO){
		BookingTicket bookingticket=bookingticketService.createBookingTicket(bookingticketDTO);
		return new ResponseEntity<>(bookingticket,HttpStatus.CREATED);
	}
	
	@GetMapping("/fetchallbookingticketdetails")
	@Operation(summary = "Get All Booking Tickets", description = "Retrieve a list of all booking tickets")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Booking tickets retrieved successfully", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = List.class)))
	})
	public ResponseEntity<List<BookingTicketDTO>>fetchallbookingticketdetails(){
		List<BookingTicketDTO> bookingticketDTOs=bookingticketService.fetchallbookingticketdetails();
		return new ResponseEntity<>(bookingticketDTOs,HttpStatus.OK);
		
	}
	
	@GetMapping("/fetchonebookingticket/{bookingTicketId}")
	@Operation(summary = "Get Booking Ticket by ID", description = "Retrieve a specific booking ticket by its ID")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Booking ticket found", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = BookingTicketDTO.class))),
	    @ApiResponse(responseCode = "404", description = "Booking ticket not found", content = @Content)
	})
	public ResponseEntity<BookingTicketDTO> fetchonebookingticket(
	        @Parameter(description = "ID of the booking ticket to retrieve", required = true) 
	        @PathVariable int bookingTicketId) {
	    BookingTicketDTO bookingticketDTOs = bookingticketService.fetchonebookingticket(bookingTicketId);
	    return new ResponseEntity<>(bookingticketDTOs, HttpStatus.OK);
	}

	
	@PutMapping("/API/updatebookingticket/{bookingTicketId}")
	@Operation(summary = "Update Booking Ticket", description = "Update an existing booking ticket's details")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Booking ticket updated successfully", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = BookingTicket.class))),
	    @ApiResponse(responseCode = "404", description = "Booking ticket not found", content = @Content),
	    @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content)
	})
	public ResponseEntity<BookingTicket> updateBookingTicket(
	        @Parameter(description = "Updated booking ticket details", required = true) 
	        @RequestBody BookingTicketDTO bookingTicketDTO,
	        @Parameter(description = "ID of the booking ticket to update", required = true) 
	        @PathVariable int bookingTicketId) {
	    
	    BookingTicket updatedBookingTicket = bookingticketService.updateBookingTicket(bookingTicketId, bookingTicketDTO);
	    return new ResponseEntity<>(updatedBookingTicket, HttpStatus.OK);
	}

	@DeleteMapping("/API/deletebookingticket/{bookingTicketId}")
	@Operation(summary = "Delete Booking Ticket", description = "Delete a booking ticket by its ID")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Booking ticket deleted successfully"),
	    @ApiResponse(responseCode = "404", description = "Booking ticket not found", content = @Content)
	})
	public ResponseEntity<String> deleteBookingTicket(
	        @Parameter(description = "ID of the booking ticket to delete", required = true) 
	        @PathVariable int bookingTicketId) {
		bookingticketService.deleteBookingTicket(bookingTicketId);
	    return new ResponseEntity<>("Deleted booking ticket with Id " + bookingTicketId, HttpStatus.OK);
	}
	
	
	@PostMapping("/book")
	@Operation(summary = "Book Seats", description = "Book seats for a movie show")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Seats booked successfully"),
	    @ApiResponse(responseCode = "400", description = "Invalid booking request", content = @Content),
	    @ApiResponse(responseCode = "500", description = "Booking failed due to internal error", content = @Content)
	})
	public ResponseEntity<String> bookSeats(
	        @Parameter(description = "Booking request details", required = true) 
	        @RequestBody BookingRequestDTO bookingRequest) {
	    try {
	        bookingticketService.bookSeats(bookingRequest);
	        return ResponseEntity.ok("Booking Successful");
	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Booking Failed");
	    }
	}
	@PutMapping("/updateBookingStatus/{bookingTicketId}")
	@Operation(summary = "Update Booking Status", description = "Update the status of a booking ticket")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Booking status updated successfully", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = BookingTicket.class))),
	    @ApiResponse(responseCode = "404", description = "Booking not found", content = @Content)
	})
	public ResponseEntity<BookingTicket> updateBookingStatus(
	        @Parameter(description = "ID of the booking ticket", required = true) 
	        @PathVariable int bookingTicketId, 
	        @Parameter(description = "Request body containing new booking status", required = true) 
	        @RequestBody Map<String, String> body) {
	    String newStatus = body.get("bookingStatus");
	    BookingTicket ticket = bookingTicketRepository.findById(bookingTicketId)
	                                .orElseThrow(() -> new RuntimeException("Booking not found"));
	    ticket.setBookingStatus(newStatus);
	    bookingTicketRepository.save(ticket);
	    return ResponseEntity.ok(ticket);
	}
	
	 @GetMapping("/fetchAllBookingHistory")
	 @Operation(summary = "Get All Booking History", description = "Retrieve booking history for all users")
	 @ApiResponses(value = {
	     @ApiResponse(responseCode = "200", description = "Booking history retrieved successfully", 
	                content = @Content(mediaType = "application/json", 
	                schema = @Schema(implementation = List.class)))
	 })
	    public ResponseEntity<List<BookingHistoryDTO>> fetchAllBookingHistories() {
	        return ResponseEntity.ok(bookingticketService.getAllBookingHistories());
	    }
	
	}
