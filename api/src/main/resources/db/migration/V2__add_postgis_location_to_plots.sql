ALTER TABLE plots
    ADD COLUMN location geometry(Point, 4326);

CREATE INDEX IF NOT EXISTS idx_plots_location_gist
    ON plots
    USING GIST (location);