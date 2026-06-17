/**
 * Controller Layer (Presentation Layer)
 * <p>
 * Responsibilities:
 * - Exposes RESTful API endpoints (@RestController) using HTTP methods (GET, POST, PUT, DELETE).
 * - Validates incoming request payloads using Jakarta Validation annotations (@Valid, @NotNull, etc.).
 * - Orchestrates incoming payloads to service layers and returns standardized HTTP responses (ResponseEntity).
 * - Converts outgoing domain objects/services results to DTOs via Mapper classes before responding.
 */
package com.freshsnap.controller;
