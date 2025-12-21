CREATE TABLE IF NOT EXISTS availability_slot (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    restaurant_id UUID NOT NULL,
    date_abl DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    capacity INT NOT NULL,
    seats_available INT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_availability_restaurant
            FOREIGN KEY (restaurant_id)
            REFERENCES restaurant(id)
            ON DELETE CASCADE
);

CREATE INDEX idx_availability_search ON availability_slot(restaurant_id, date_abl, seats_available);