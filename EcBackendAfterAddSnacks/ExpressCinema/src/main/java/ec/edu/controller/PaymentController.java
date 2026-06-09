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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import ec.edu.dto.PaymentDTO;
import ec.edu.model.Payment;
import ec.edu.service.PaymentService;
import ec.edu.annotation.AuditLog;

@CrossOrigin("*")
@RestController
@Tag(name = "Payment Management", description = "API endpoints for managing payment transactions")
public class PaymentController {
	
	@Autowired
	private PaymentService paymentService;
	
//	@PostMapping("/API/savepayment")
//	public ResponseEntity<Payment>createpayment(@RequestBody PaymentDTO paymentDTO){
//		Payment savedpayment =paymentService.createpayment(paymentDTO);
//		return new ResponseEntity<>(savedpayment,HttpStatus.CREATED);
//	}
	
	
//    @PostMapping("/save")
//    public String savePayment(@RequestBody PaymentDTO dto) {
//        paymentService.savePayment(dto);
//        return "Payment saved successfully";
//    }
	
	  @PostMapping("/savePayment")
	  @Operation(summary = "Save Payment", description = "Process and save a payment transaction")
	  @ApiResponses(value = {
	      @ApiResponse(responseCode = "200", description = "Payment processed successfully", 
	                 content = @Content(mediaType = "application/json")),
	      @ApiResponse(responseCode = "400", description = "Invalid payment data", content = @Content),
	      @ApiResponse(responseCode = "500", description = "Payment processing failed", content = @Content)
	  })
	    public ResponseEntity<String> savePayment(
	            @Parameter(description = "Payment details", required = true) 
	            @RequestBody PaymentDTO dto) {
	        String transactionId = paymentService .savePayment(dto);
	        return ResponseEntity.ok(transactionId);
	    }
	
	
	
	
	
	
	
	
	
	
	
	
	
	@GetMapping("/fetchallpayments")
	@Operation(summary = "Get All Payments", description = "Retrieve a list of all payment transactions")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Payments retrieved successfully", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = List.class)))
	})
	public ResponseEntity<List<PaymentDTO>>fetchallpayments(){
		List<PaymentDTO> paymentDTOs = paymentService.fetchallpayments();
		return new ResponseEntity<>(paymentDTOs, HttpStatus.OK);
		
	}
	
	
	@GetMapping("/fetchbyonepayment/{paymentId}")
	@Operation(summary = "Get Payment by ID", description = "Retrieve a specific payment transaction by its ID")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Payment found", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = PaymentDTO.class))),
	    @ApiResponse(responseCode = "404", description = "Payment not found", content = @Content)
	})
	public ResponseEntity<PaymentDTO> getOnePayment(
	        @Parameter(description = "ID of the payment to retrieve", required = true) 
	        @PathVariable int paymentId) {
	    PaymentDTO paymentDTO = paymentService.getOnePayment(paymentId);
	    return new ResponseEntity<>(paymentDTO, HttpStatus.OK);
	}


//	  @DeleteMapping("/deleteBite/{biteId}")
//	  
//	  public ResponseEntity<String> deleteBite(@PathVariable int biteId){
//		  paymentService. deleteBite(biteId);
//			  return new ResponseEntity<>("Deleted bite with Id" +biteId,HttpStatus.OK);
//		  }
	
	
	
	
	
}
