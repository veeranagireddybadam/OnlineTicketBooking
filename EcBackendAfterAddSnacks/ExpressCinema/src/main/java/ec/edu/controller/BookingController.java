package ec.edu.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import ec.edu.dto.BookingTicketDTO;
import ec.edu.model.BookingTicket;
import ec.edu.service.EmailService;

@RestController
@CrossOrigin
@Tag(name = "Booking Management", description = "API endpoints for booking confirmation and notifications")
public class BookingController {

    private  EmailService bookingEmailService;
    
//    @Autowired
//    private BookingService bookingService;

    public BookingController(EmailService bookingEmailService) {
        this.bookingEmailService = bookingEmailService;
    }

    @PostMapping("/paymentSuccess/{bookingTicketId}")
    @Operation(summary = "Payment Success Notification", description = "Trigger booking confirmation email after successful payment")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Confirmation email sent successfully"),
        @ApiResponse(responseCode = "404", description = "Booking not found"),
        @ApiResponse(responseCode = "500", description = "Failed to send email")
    })
    public ResponseEntity<String> paymentSuccess(
            @Parameter(description = "ID of the booking ticket", required = true) 
            @PathVariable int bookingTicketId) {
        // Trigger email after payment success
        bookingEmailService.sendBookingConfirmationEmail(bookingTicketId);
        return ResponseEntity.ok("Booking confirmation email sent successfully.");
    }
    
}
