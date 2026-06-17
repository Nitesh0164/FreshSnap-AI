/**
 * Data Transfer Objects (DTO) Layer
 * <p>
 * Responsibilities:
 * - Encapsulates standard structures for request payloads and response payloads.
 * - Isolates the internal database schema (JPA Entities) from the external client-facing API.
 * - Restricts the data exposed over network calls (e.g., omitting passwords, security tokens).
 * - Implements validation annotations for incoming requests (e.g., @NotBlank, @Min, @Size).
 */
package com.freshsnap.dto;
