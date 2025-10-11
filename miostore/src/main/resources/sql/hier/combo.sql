
INSERT INTO products (id, description, brand, rating, currency, sku, ean, created_at, updated_at,thumbnail_image)
VALUES
(213, 'Organic and fiber-rich Foxtail , Little and Finger Millet, perfect for a healthy lifestyle.', 'MiO Organics', 4.7, 'INR', 'MIL-FT-LT-FR', 'EAN-FT-LT-FR-001', NOW(), NOW(),'https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-foxtail.png');

INSERT INTO product_variants
(id, name, sku, ean, unit_label, color, quantity, price, sale_price, thumb_image_url, product_id)
VALUES
-- Foxtail Millet
(213, 'Foxtail Millet 0.5kg', 'MIL-FT-LT-FR-001-0.5KG', 'EAN-MIL-FT-LT-FR-001A', '0.5kg', 'Natural', 200, 70.00, 65.00,
 'https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-foxtail.png', 213);

 INSERT INTO product_variant_images (variant_sku, image_url) VALUES
('MIL-FT-LT-FR-001-0.5KG', 'https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-foxtail.png'),
('MIL-FT-LT-FR-001-0.5KG', 'https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-little.png'),
('MIL-FT-LT-FR-001-0.5KG', 'https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-hero.png')
;