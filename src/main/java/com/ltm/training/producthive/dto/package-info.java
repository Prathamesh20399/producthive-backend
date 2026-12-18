/**
 * Data Transfer Objects (DTOs) for the ProductHive REST API.
 *
 * DTOs carry data between the controller layer and clients, decoupling the
 * public API contract from the JPA entities in
 * {@code com.ltm.training.producthive.model}. This lets you hide sensitive
 * fields (e.g. passwords), avoid lazy-loading / bidirectional-serialization
 * issues, and shape request/response payloads independently of the database.
 */
package com.ltm.training.producthive.dto;
