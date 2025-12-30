CREATE TABLE IF NOT EXISTS reservation_item (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    reservation_id UUID NOT NULL,
    menu_item_id UUID NOT NULL,
    menu_item_name VARCHAR(100) NOT NULL,
    unit_price DECIMAL(10, 2) NOT NULL,
    quantity INT NOT NULL DEFAULT 1,

    CONSTRAINT fk_menu_item
                        FOREIGN KEY (menu_item_id)
                        REFERENCES menu_item(id)
                        ON DELETE CASCADE
);