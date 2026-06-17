/**
 * Entity Layer (Domain Model Layer)
 * <p>
 * Responsibilities:
 * - Represents the relational database tables mapped as Java objects using JPA annotations (@Entity, @Table, @Column, etc.).
 * - Defines relationships between tables (e.g., @OneToMany, @ManyToOne, @ManyToMany).
 * - Implements database auditing fields (e.g., @CreatedDate, @LastModifiedDate) using Spring Data JPA Auditing.
 * - Rested solely for persistence mapping; not to be exposed directly to API controllers.
 */
package com.freshsnap.entity;
