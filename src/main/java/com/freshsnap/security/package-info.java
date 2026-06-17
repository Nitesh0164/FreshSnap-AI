/**
 * Security Layer (Spring Security & JWT Configuration)
 * <p>
 * Responsibilities:
 * - Implements authentication filters (e.g., JWT Authentication Filter) to intercept HTTP requests and validate headers.
 * - Houses UserDetailsService implementation to load security credentials from the database.
 * - Configures password encoders (BCrypt), authentication managers, and endpoint permissions.
 * - Handles unauthorized requests, CSRF protection, and stateless session rules.
 */
package com.freshsnap.security;
