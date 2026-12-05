package mz.pontozero.api.controller;

import jakarta.validation.Valid;
import java.util.List;
import mz.pontozero.api.dto.request.CreatePlotRequest;
import mz.pontozero.api.dto.response.PlotResponse;
import mz.pontozero.api.service.PlotService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
}
