package mz.pontozero.api.dto.response;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record PlotResponse(
    UUID id,
    String title,
    String description,
    String province,
    String city,
    String neighborhood,
    BigDecimal areaSqm,
    BigDecimal frontageMeters,
    BigDecimal priceMzn,
    boolean hasWaterAndPower,
    String roadAccess,
    String documentStatus,
    String verificationStatus,
    String listingStatus,
    OffsetDateTime createdAt
) {
}