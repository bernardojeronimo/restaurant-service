CREATE TABLE IF NOT EXISTS availability_slots (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    restaurant_id UUID NOT NULL,
    dateAbl DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    capacity INT NOT NULL,
    seats_available INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_availability_restaurant
            FOREIGN KEY (restaurant_id)
            REFERENCES restaurant(id)
            ON DELETE CASCADE,

    CONSTRAINT chk_capacity_positive CHECK (capacity > 0),
    CONSTRAINT chk_seats_valid CHECK (seats_available >= 0 AND seats_available <= capacity), -- Lugares livres não podem ser negativos nem maiores que a capacidade
    CONSTRAINT chk_time_logic CHECK (end_time > start_time),

    -- Evita criar slots duplicados para o mesmo horário no mesmo restaurante
    CONSTRAINT uq_slot_time UNIQUE (restaurant_id, dateAbl, start_time)
);

CREATE INDEX idx_availability_search ON availability_slots(restaurant_id, dateAbl, seats_available);