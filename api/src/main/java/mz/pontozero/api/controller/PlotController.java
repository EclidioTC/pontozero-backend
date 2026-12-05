package mz.pontozero.api.controller;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import mz.pontozero.api.dto.request.CreatePlotRequest;
import mz.pontozero.api.dto.request.UpdatePlotRequest;
import mz.pontozero.api.dto.response.PlotResponse;
import mz.pontozero.api.service.PlotService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/plots")
public class PlotController {

    private final PlotService plotService;

    public PlotController(PlotService plotService) {
        this.plotService = plotService;
    }

    @PostMapping
    public ResponseEntity<PlotResponse> create(@Valid @RequestBody CreatePlotRequest request) {
        PlotResponse created = plotService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<PlotResponse>> listAvailable() {
        return ResponseEntity.ok(plotService.listAvailable());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlotResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(plotService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlotResponse> update(
        @PathVariable UUID id,
        @Valid @RequestBody UpdatePlotRequest request
    ) {
        return ResponseEntity.ok(plotService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        plotService.delete(id);
        return ResponseEntity.noContent().build();
    }
}