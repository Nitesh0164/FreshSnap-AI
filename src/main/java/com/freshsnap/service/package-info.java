/**
 * Service Layer (Business Logic Layer)
 * <p>
 * Responsibilities:
 * - Implements core business logic, validation rules, and platform logic (e.g., quality verification, score calculations).
 * - Manages transactional boundaries using Spring's @Transactional annotation.
 * - Coordinates external service integrations, such as calling Python AI/OpenCV microservices or Cloudinary storage.
 * - Interacts with Repository layers to fetch and save entities.
 */
package com.freshsnap.service;
