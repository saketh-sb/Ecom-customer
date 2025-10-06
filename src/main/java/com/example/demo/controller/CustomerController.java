package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entities.Customer;
import com.example.demo.service.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/customers")
@Tag(name = "Customer API", description = "CRUD operations for customer management")
public class CustomerController {
	
	private final CustomerService service;

	public CustomerController(CustomerService service) {
		this.service = service;
	}

	@Operation(
		summary = "Create a new customer",
		description = "Add a new customer to the system"
	)
	@ApiResponse(
		responseCode = "201",
		description = "Customer created successfully",
		content = @Content(schema = @Schema(implementation = Customer.class))
	)
	@ApiResponse(responseCode = "400", description = "Invalid customer data")
	@PostMapping
	public ResponseEntity<Customer> addCustomer(
			@io.swagger.v3.oas.annotations.parameters.RequestBody(
				description = "Customer object to create",
				required = true,
				content = @Content(
					schema = @Schema(implementation = Customer.class),
					examples = @ExampleObject(
						value = "{ \"name\": \"John Doe\", \"email\": \"john.doe@example.com\", \"address\": \"123 Main St\", \"userType\": \"REGULAR\" }"
					)
				)
			)
			@Valid @RequestBody Customer customer) {
		Customer savedCustomer = service.saveCustomer(customer);
		return ResponseEntity.status(201).body(savedCustomer);
	}

	@Operation(
		summary = "Get all customers",
		description = "Retrieve a list of all customers in the system"
	)
	@ApiResponse(
		responseCode = "200",
		description = "List of customers retrieved successfully"
	)
	@GetMapping
	public List<Customer> getAllCustomers() {
		return service.getAllCustomers();
	}

	@Operation(
		summary = "Get customer by ID",
		description = "Retrieve a specific customer using their ID"
	)
	@ApiResponse(
		responseCode = "200",
		description = "Customer found",
		content = @Content(schema = @Schema(implementation = Customer.class))
	)
	@ApiResponse(responseCode = "404", description = "Customer not found")
	@GetMapping("/{id}")
	public ResponseEntity<Customer> getCustomerById(
			@Parameter(description = "ID of the customer to retrieve", required = true, example = "1")
			@PathVariable("id") Long id) {
		Customer customer = service.getCustomerById(id);
		return ResponseEntity.ok(customer);
	}

	@Operation(
		summary = "Update customer",
		description = "Update an existing customer's information"
	)
	@ApiResponse(
		responseCode = "200",
		description = "Customer updated successfully",
		content = @Content(schema = @Schema(implementation = Customer.class))
	)
	@ApiResponse(responseCode = "404", description = "Customer not found")
	@ApiResponse(responseCode = "400", description = "Invalid customer data")
	@PutMapping("/{id}")
	public ResponseEntity<Customer> updateCustomer(
			@Parameter(description = "ID of the customer to update", required = true, example = "1")
			@PathVariable("id") Long id,
			@io.swagger.v3.oas.annotations.parameters.RequestBody(
				description = "Updated customer object",
				required = true,
				content = @Content(
					schema = @Schema(implementation = Customer.class),
					examples = @ExampleObject(
						value = "{ \"name\": \"John Smith\", \"email\": \"john.smith@example.com\", \"address\": \"456 Oak Ave\", \"userType\": \"PREMIUM\" }"
					)
				)
			)
			@Valid @RequestBody Customer customer) {
		Customer updatedCustomer = service.updateCustomer(id, customer);
		return ResponseEntity.ok(updatedCustomer);
	}

	@Operation(
		summary = "Delete customer",
		description = "Delete a customer from the system"
	)
	@ApiResponse(responseCode = "200", description = "Customer deleted successfully")
	@ApiResponse(responseCode = "404", description = "Customer not found")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCustomer(
			@Parameter(description = "ID of the customer to delete", required = true, example = "1")
			@PathVariable("id") Long id) {
		service.deleteCustomer(id);
		return ResponseEntity.ok("Customer deleted successfully!");
	}
}