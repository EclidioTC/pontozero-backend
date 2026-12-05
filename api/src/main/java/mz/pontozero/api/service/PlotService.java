package mz.pontozero.api.service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import mz.pontozero.api.dto.request.CreatePlotRequest;
import mz.pontozero.api.dto.request.UpdatePlotRequest;
import mz.pontozero.api.dto.response.PlotResponse;
import mz.pontozero.api.entity.Plot;
import mz.pontozero.api.exception.ResourceNotFoundException;
import mz.pontozero.api.repository.PlotRepository;
import mz.pontozero.api.specification.PlotSpecifications;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PlotService {

    private final PlotRepository plotRepository;

    public PlotService(PlotRepository plotRepository) {
        this.plotRepository = plotRepository;
    }

    @Transactional
    public PlotResponse create(CreatePlotRequest request) {
        OffsetDateTime now = OffsetDateTime.now();

        Plot plot = new Plot();
        plot.setId(UUID.randomUUID());
        plot.setTitle(request.title().trim());
        plot.setDescription(request.description());
        plot.setProvince(request.province().trim());
        plot.setCity(request.city().trim());
        plot.setNeighborhood(request.neighborhood().trim());
        plot.setAreaSqm(request.areaSqm());
        plot.setFrontageMeters(request.frontageMeters());
        plot.setPriceMzn(request.priceMzn());
        plot.setHasWaterAndPower(request.hasWaterAndPower());
        plot.setRoadAccess(request.roadAccess());
        plot.setDocumentStatus(
                request.documentStatus() == null || request.documentStatus().isBlank()
                        ? "TO_VERIFY"
                        : request.documentStatus().trim().toUpperCase());
        plot.setVerificationStatus("PENDING_VERIFICATION");
        plot.setListingStatus("AVAILABLE");
        plot.setCreatedAt(now);
        plot.setUpdatedAt(now);

        Plot saved = plotRepository.save(plot);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<PlotResponse> listAvailable(
            String province,
            String city,
            String neighborhood,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            BigDecimal minArea,
            String documentStatus) {
        Specification<Plot> spec = PlotSpecifications.withFilters(
                province,
                city,
                neighborhood,
                minPrice,
                maxPrice,
                minArea,
                documentStatus);

        return plotRepository.findAll(spec)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public PlotResponse getById(UUID id) {
        Plot plot = findPlotOrThrow(id);
        return toResponse(plot);
    }

    @Transactional
    public PlotResponse update(UUID id, UpdatePlotRequest request) {
        Plot plot = findPlotOrThrow(id);

        plot.setTitle(request.title().trim());
        plot.setDescription(request.description());
        plot.setProvince(request.province().trim());
        plot.setCity(request.city().trim());
        plot.setNeighborhood(request.neighborhood().trim());
        plot.setAreaSqm(request.areaSqm());
        plot.setFrontageMeters(request.frontageMeters());
        plot.setPriceMzn(request.priceMzn());
        plot.setHasWaterAndPower(request.hasWaterAndPower());
        plot.setRoadAccess(request.roadAccess());

        if (request.documentStatus() != null && !request.documentStatus().isBlank()) {
            plot.setDocumentStatus(request.documentStatus().trim().toUpperCase());
        }
        if (request.verificationStatus() != null && !request.verificationStatus().isBlank()) {
            plot.setVerificationStatus(request.verificationStatus().trim().toUpperCase());
        }
        if (request.listingStatus() != null && !request.listingStatus().isBlank()) {
            plot.setListingStatus(request.listingStatus().trim().toUpperCase());
        }

        plot.setUpdatedAt(OffsetDateTime.now());
        Plot saved = plotRepository.save(plot);
        return toResponse(saved);
    }

    @Transactional
    public void delete(UUID id) {
        Plot plot = findPlotOrThrow(id);
        plotRepository.delete(plot);
    }

    private Plot findPlotOrThrow(UUID id) {
        return plotRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Terreno não encontrado com id: " + id));
    }

    private PlotResponse toResponse(Plot plot) {
        return new PlotResponse(
                plot.getId(),
                plot.getTitle(),
                plot.getDescription(),
                plot.getProvince(),
                plot.getCity(),
                plot.getNeighborhood(),
                plot.getAreaSqm(),
                plot.getFrontageMeters(),
                plot.getPriceMzn(),
                plot.isHasWaterAndPower(),
                plot.getRoadAccess(),
                plot.getDocumentStatus(),
                plot.getVerificationStatus(),
                plot.getListingStatus(),
                plot.getCreatedAt());
    }
}