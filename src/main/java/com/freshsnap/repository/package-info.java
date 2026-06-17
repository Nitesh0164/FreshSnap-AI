/**
 * Repository Layer (Data Access Layer)
 * <p>
 * Responsibilities:
 * - Extends Spring Data JPA interfaces (JpaRepository, PagingAndSortingRepository) to execute CRUD operations on the MySQL database.
 * - Houses custom query methods using Spring Data naming conventions or JPQL/Native SQL via the @Query annotation.
 * - Connects directly with the database via JDBC/Hibernate underlying layers.
 */
package com.freshsnap.repository;
