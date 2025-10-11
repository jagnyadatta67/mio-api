SELECT * FROM local_mio.product_variants;


UPDATE product_variants SET combo = b'1' WHERE id = 123;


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
) VALUES (
  123,
  'Organic Foxtail Millet Flour',
  'Discover the nutritious goodness of our Organic Foxtail Millet Flour, a gluten-free and versatile ingredient that adds a delightful flavor and texture to your culinary creations. Milled from premium quality foxtail millet, this flour retains the grain''s natural nutrients and is perfect for those seeking a healthier alternative to regular wheat flour.',

  '<ul>
     <li><strong>High in Protein:</strong> Contains approximately 12.3 grams of protein per 100 grams, making it an excellent source of plant-based protein.</li>
     <li><strong>Rich in Dietary Fiber:</strong> Promotes digestive health and helps maintain a healthy weight by keeping you feeling full longer.</li>
     <li><strong>Low Glycemic Index:</strong> Suitable for individuals managing blood sugar levels, as foxtail millet has a lower glycemic index compared to wheat and white rice.</li>
   </ul>',

  '<p><strong>Traditional Dishes:</strong> Ideal for making soft rotis, parathas, and pooris that are not only delicious but also nutritious.</p>
   <p><strong>Baking and Cooking:</strong> Use it to prepare healthy batters for dosa and uttapam, or incorporate it into baked goods like bread, muffins, and cookies for added nutrition and flavor.</p>
   <p><strong>Easy to Substitute:</strong> Seamlessly replace regular wheat flour in your favorite recipes to enjoy the unique taste and health benefits of foxtail millet.</p>',

  '<p><strong>Heart-Friendly:</strong> Foxtail millet may help ameliorate hypertension and alleviate related cardiovascular diseases due to its hypolipidemic characteristics.</p>
   <p><strong>Antioxidant Properties:</strong> Rich in polyphenols, foxtail millet flour has antioxidant properties that may have positive effects on the adjuvant treatment of diabetes, cancer, and cardiovascular diseases.</p>
   <p><strong>Diabetic-Friendly:</strong> May have a protective role in the management of hyperglycemia, making it suitable for individuals with diabetes.</p>',

  '<p><strong>Chemical-Free:</strong> Grown without harmful pesticides or artificial fertilizers, ensuring you receive the purest flour possible.</p>
   <p><strong>Supports Local Farmers:</strong> Our sourcing practices promote sustainable agriculture and support local farming communities.</p>',

  'Incorporate our Organic Foxtail Millet Flour into your meals and enjoy its rich flavor and numerous health benefits. Whether you''re preparing traditional dishes or experimenting with new recipes, this versatile flour will enhance your cooking while nourishing your body. Order now and embrace the goodness of Organic Foxtail Millet Flour in your kitchen!',

  'Organic Foxtail Millet Flour | MIO Store',
  'Shop Organic Foxtail Millet Flour — gluten-free, high in protein, and rich in fiber. Perfect for rotis, baking, and healthy cooking. Sustainably grown and naturally milled for better health.',
  'foxtail millet flour, organic flour, gluten-free, millet, healthy food, mio store, odisha'
) ;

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
) VALUES (
  124,
  'Organic Little Millet Flour',
  'Experience the lightness and nutrition of our Organic Little Millet Flour — a naturally gluten-free flour packed with essential nutrients. Finely milled from the wholesome grains of little millet, it offers a mild, nutty flavor that perfectly complements both traditional and modern recipes. A perfect alternative to refined flours for those pursuing a balanced, healthy lifestyle.',

  '<ul>
     <li><strong>High in Fiber:</strong> Little millet is an excellent source of dietary fiber, supporting digestion and promoting satiety.</li>
     <li><strong>Rich in Minerals:</strong> Loaded with iron, calcium, and phosphorus to help strengthen bones and improve metabolism.</li>
     <li><strong>Low Glycemic Index:</strong> Helps regulate blood sugar levels, making it ideal for diabetic-friendly diets.</li>
   </ul>',

  '<p><strong>Everyday Cooking:</strong> Use it to prepare soft and fluffy rotis, dosas, idlis, and porridges that are both wholesome and delicious.</p>
   <p><strong>Baking Delight:</strong> Incorporate Little Millet Flour in cakes, muffins, and pancakes for a light texture and earthy flavor.</p>
   <p><strong>Healthy Substitution:</strong> Replace refined wheat flour in recipes to add a nutritious twist to your meals.</p>',

  '<p><strong>Heart Health:</strong> Naturally gluten-free and rich in magnesium, which supports heart health and helps maintain cholesterol balance.</p>
   <p><strong>Weight Management:</strong> High-fiber content aids in prolonged satiety and supports weight control.</p>
   <p><strong>Immunity Booster:</strong> Packed with essential nutrients that contribute to overall wellness and stronger immunity.</p>',

  '<p><strong>Eco-Friendly Crop:</strong> Little millet is a drought-resistant crop, cultivated using sustainable farming practices.</p>
   <p><strong>Locally Sourced:</strong> Procured from trusted farmers who prioritize soil health and organic cultivation.</p>',

  'Add our Organic Little Millet Flour to your pantry and rediscover the taste of ancient grains in everyday cooking. Its light texture, subtle flavor, and nutrient-rich profile make it a must-have for healthy and mindful meals. Order today and make your meals naturally nourishing!',

  'Organic Little Millet Flour | MIO Store',
  'Shop Organic Little Millet Flour — light, nutritious, and gluten-free. Ideal for soft rotis, dosa, and baking. Sustainably sourced and rich in fiber, calcium, and minerals.',
  'little millet flour, organic flour, gluten-free, healthy flour, millet, mio store, odisha'
);



