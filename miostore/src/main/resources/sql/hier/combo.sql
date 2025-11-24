
INSERT INTO products
(id, name, description, brand, rating, currency, sku, ean, combo, created_at, updated_at, thumbnail_image)
VALUES
(
  213,
  'Millet ComboPack (Foxtail, Little and Finger)',
  'Organic and fiber-rich Foxtail, Little and Finger Millets — perfect for a healthy lifestyle.',
  'MiO Organics',
  4.7,
  'INR',
  'MIL-FT-LT-FR',
  'EAN-FT-LT-FR-001',
  1,  -- combo = true
  NOW(),
  NOW(),
  'https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-foxtail.png'
);
INSERT INTO product_variants
(id, name, sku, ean, unit_label, color, quantity, price, sale_price, thumb_image_url, product_id,combo)
VALUES
(
  213,
  'Foxtail Millet 0.5kg',
  'MIL-FT-LT-FR-001-0.5KG',
  'EAN-MIL-FT-LT-FR-001A',
  '0.5kg',
  'Natural',
  200,
  315,
  270,
  'https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-foxtail.png',
  213,1
);


 INSERT INTO product_variant_images (variant_sku, image_url) VALUES
('MIL-FT-LT-FR-001-0.5KG', 'https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-foxtail.png'),
('MIL-FT-LT-FR-001-0.5KG', 'https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-little.png'),
('MIL-FT-LT-FR-001-0.5KG', 'https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-hero.png')





INSERT INTO product_descriptions (
  product_id,
  headline,
  overview,
  nutritional_highlights,
  culinary_versatility,
  health_benefits,
  sustainability,
  call_to_action,
  seo_title,
  seo_description,
  seo_keywords
)
VALUES (
  213,
  'Organic Millet Combo Pack (Foxtail, Little & Finger)',
  'Discover the wholesome goodness of our Organic Millet Combo Pack — a thoughtfully curated selection of Foxtail, Little, and Finger Millets. Each millet brings its own unique nutritional benefits and taste, offering a complete blend of health, flavor, and versatility. Perfect for those seeking a balanced diet and sustainable food choices.',

  '<ul>
     <li><strong>Protein-Rich:</strong> A healthy combination of millets providing natural plant-based protein for sustained energy.</li>
     <li><strong>High in Fiber:</strong> Supports digestion, helps maintain a healthy weight, and promotes gut health.</li>
     <li><strong>Rich in Iron & Calcium:</strong> Essential minerals that aid in improving metabolism and bone strength.</li>
     <li><strong>Low Glycemic Index:</strong> Suitable for diabetic-friendly diets, promoting steady blood sugar levels.</li>
   </ul>',

  '<p><strong>Multi-Millet Flour Mix:</strong> Ideal for making soft rotis, parathas, dosas, and idlis — combining the flavors of Foxtail, Little, and Finger millets for added nutrition and taste.</p>
   <p><strong>Healthy Snacking:</strong> Use the millets individually or together to prepare healthy snacks like millet laddus, khichdi, or energy bars.</p>
   <p><strong>Versatile in Recipes:</strong> Perfect for porridges, baking, and savory dishes, offering a nutty flavor and rich texture.</p>',

  '<p><strong>Holistic Wellness:</strong> A balanced mix that supports heart health, weight management, and overall vitality.</p>
   <p><strong>Diabetic & Heart Friendly:</strong> Naturally gluten-free and helps manage cholesterol and blood sugar levels.</p>
   <p><strong>Rich in Antioxidants:</strong> Helps reduce oxidative stress and promotes healthy skin and metabolism.</p>',

  '<p><strong>Sustainably Grown:</strong> All millets in this combo are organically cultivated without synthetic fertilizers or pesticides.</p>
   <p><strong>Supporting Local Farmers:</strong> Our millet combo empowers small-scale farmers across Odisha through fair-trade sourcing.</p>',

  'Bring home the power of three super millets — Foxtail, Little, and Finger. Whether for your everyday meals or special recipes, this combo pack ensures a perfect blend of taste and nutrition. Make healthy eating simple, diverse, and delicious with MiO Organics!',

  'Organic Millet Combo Pack | Foxtail, Little & Finger Millets | MIO Store',
  'Buy Organic Millet Combo Pack (Foxtail, Little & Finger) from MIO Store. A perfect mix of three nutrient-rich millets — high in fiber, protein, and minerals. Ideal for everyday cooking, diabetic-friendly meals, and healthy living.',
  'millet combo, foxtail millet, little millet, finger millet, organic millets, gluten-free, healthy food, miO store, odisha, sustainable grains'
);