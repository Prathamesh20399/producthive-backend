package com.ltm.training.producthive.dto;

/**
 * DTO projection that flattens a {@code Dealer} together with its one-to-one
 * {@code Address} into a single, read-only row.
 *
 * Why a record?
 * - Immutable, compact, and generates constructor / accessors / equals / hashCode / toString.
 * - Spring Data JPA can instantiate it directly as a class-based projection:
 *     - via a JPQL constructor expression, e.g.
 *         SELECT new com.ltm.training.producthive.dto.DealerAndAddressProjection(
 *                d.id, d.fname, d.lname, d.phoneNo, d.email, a.street, a.city, a.pincode)
 *         FROM Dealer d JOIN d.address a
 *     - or as the return type of a derived query (constructor parameter names must
 *       match entity property names / aliases).
 *
 * Because it exposes only the fields listed here, it also hides sensitive data
 * such as the dealer's password and avoids the Dealer <-> Address serialization loop.
 */
public record DealerAndAddressProjection(
        Long id,
        String fname,
        String lname,
        String phoneNo,
        String email,
        String street,
        String city,
        int pincode
) {}
