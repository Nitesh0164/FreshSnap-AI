/**
 * Mapper Layer (Data Mapping & Conversion)
 * <p>
 * Responsibilities:
 * - Translates DTO structures into JPA Entities for write operations.
 * - Translates JPA Entities into DTO structures for read operations, ensuring data masking and encapsulation rules are met.
 * - Employs MapStruct interfaces for automated compiled conversions, ensuring maximum performance over runtime reflection.
 */
package com.freshsnap.mapper;
