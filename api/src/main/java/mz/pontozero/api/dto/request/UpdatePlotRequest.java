package mz.pontozero.api.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record UpdatePlotRequest(
    @NotBlank @Size(max = 140) String title,
    @Size(max = 2000) String description,
    @NotBlank @Size(max = 80) String province,
    @NotBlank @Size(max = 80) String city,
    @NotBlank @Size(max = 100) String neighborhood,
    @NotNull @DecimalMin(value = "0.01") BigDecimal areaSqm,
    @DecimalMin(value = "0.01") BigDecimal frontageMeters,
    @NotNull @DecimalMin(value = "0.01") BigDecimal priceMzn,
    boolean hasWaterAndPower,
    @Size(max = 80) String roadAccess,
    @Size(max = 40) String documentStatus,
    @Size(max = 30) String verificationStatus,
    @Size(max = 30) String listingStatus
) {
}