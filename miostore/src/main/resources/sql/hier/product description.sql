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
);
