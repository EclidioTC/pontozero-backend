package mz.pontozero.api.service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import mz.pontozero.api.dto.request.CreatePlotRequest;
import mz.pontozero.api.dto.response.PlotResponse;
import mz.pontozero.api.entity.Plot;
import mz.pontozero.api.repository.PlotRepository;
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
                : request.documentStatus().trim().toUpperCase()
        );
        plot.setVerificationStatus("PENDING_VERIFICATION");
        plot.setListingStatus("AVAILABLE");
        plot.setCreatedAt(now);
        plot.setUpdatedAt(now);

        Plot saved = plotRepository.save(plot);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<PlotResponse> listAvailable() {
        return plotRepository.findAllByListingStatusOrderByCreatedAtDesc("AVAILABLE")
            .stream()
            .map(this::toResponse)
            .toList();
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
            plot.getCreatedAt()
        );
    }
}