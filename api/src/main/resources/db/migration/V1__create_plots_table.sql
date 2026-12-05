CREATE TABLE plots (
    id UUID PRIMARY KEY,
    title VARCHAR(140) NOT NULL,
    description TEXT,
    province VARCHAR(80) NOT NULL,
    city VARCHAR(80) NOT NULL,
    neighborhood VARCHAR(100) NOT NULL,
    area_sqm NUMERIC(10, 2) NOT NULL CHECK (area_sqm > 0),
    frontage_meters NUMERIC(8, 2) CHECK (frontage_meters > 0),
    price_mzn NUMERIC(14, 2) NOT NULL CHECK (price_mzn > 0),
    has_water_and_power BOOLEAN NOT NULL DEFAULT FALSE,
    road_access VARCHAR(80),
    document_status VARCHAR(40) NOT NULL DEFAULT 'TO_VERIFY',
    verification_status VARCHAR(30) NOT NULL DEFAULT 'PENDING_VERIFICATION',
    listing_status VARCHAR(30) NOT NULL DEFAULT 'AVAILABLE',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);