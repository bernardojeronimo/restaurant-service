CREATE TABLE IF NOT EXISTS restaurant (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    restaurant_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    address VARCHAR(200) NOT NULL,
    phone_number VARCHAR(20) UNIQUE,
    tax_number VARCHAR(20) UNIQUE,
    country VARCHAR(50),
    city VARCHAR(50),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_restaurant_email ON restaurant(email);
CREATE INDEX IF NOT EXISTS idx_restaurant_tax_number ON restaurant(tax_number);
CREATE INDEX IF NOT EXISTS idx_restaurant_country ON restaurant(country);