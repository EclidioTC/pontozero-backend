package mz.pontozero.api.repository;

import java.util.List;
import java.util.UUID;
import mz.pontozero.api.entity.Plot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PlotRepository extends JpaRepository<Plot, UUID>, JpaSpecificationExecutor<Plot> {

    List<Plot> findAllByListingStatusOrderByCreatedAtDesc(String listingStatus);
}