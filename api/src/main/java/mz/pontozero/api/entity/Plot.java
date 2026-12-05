package mz.pontozero.api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "plots")
public class Plot {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, length = 140)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 80)
    private String province;

    @Column(nullable = false, length = 80)
    private String city;

    @Column(nullable = false, length = 100)
    private String neighborhood;

    @Column(name = "area_sqm", nullable = false, precision = 10, scale = 2)
    private BigDecimal areaSqm;

    @Column(name = "frontage_meters", precision = 8, scale = 2)
    private BigDecimal frontageMeters;

    @Column(name = "price_mzn", nullable = false, precision = 14, scale = 2)
    private BigDecimal priceMzn;

    @Column(name = "has_water_and_power", nullable = false)
    private boolean hasWaterAndPower;

    @Column(name = "road_access", length = 80)
    private String roadAccess;

    @Column(name = "document_status", nullable = false, length = 40)
    private String documentStatus;

    @Column(name = "verification_status", nullable = false, length = 30)
    private String verificationStatus;

    @Column(name = "listing_status", nullable = false, length = 30)
    private String listingStatus;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    public Plot() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    public BigDecimal getAreaSqm() {
        return areaSqm;
    }

    public void setAreaSqm(BigDecimal areaSqm) {
        this.areaSqm = areaSqm;
    }

    public BigDecimal getFrontageMeters() {
        return frontageMeters;
    }

    public void setFrontageMeters(BigDecimal frontageMeters) {
        this.frontageMeters = frontageMeters;
    }

    public BigDecimal getPriceMzn() {
        return priceMzn;
    }

    public void setPriceMzn(BigDecimal priceMzn) {
        this.priceMzn = priceMzn;
    }

    public boolean isHasWaterAndPower() {
        return hasWaterAndPower;
    }

    public void setHasWaterAndPower(boolean hasWaterAndPower) {
        this.hasWaterAndPower = hasWaterAndPower;
    }

    public String getRoadAccess() {
        return roadAccess;
    }

    public void setRoadAccess(String roadAccess) {
        this.roadAccess = roadAccess;
    }

    public String getDocumentStatus() {
        return documentStatus;
    }

    public void setDocumentStatus(String documentStatus) {
        this.documentStatus = documentStatus;
    }

    public String getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(String verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    public String getListingStatus() {
        return listingStatus;
    }

    public void setListingStatus(String listingStatus) {
        this.listingStatus = listingStatus;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}