package com.siridhanya.hub.data.repository

import com.siridhanya.hub.R
import com.siridhanya.hub.data.model.*

/**
 * Central data repository providing simulated live data for millets,
 * mandi prices, recipes, and FPO contacts.
 */
object DataRepository {

    // ─── Millets ────────────────────────────────────────────────────────────

    fun getMillets(): List<Millet> = listOf(
        Millet(
            id = 1,
            nameKannada = "ನವಣೆ",
            nameEnglish = "Foxtail Millet",
            description = "Navane is one of the oldest cultivated crops in Karnataka. Rich in iron and fibre, it is ideal for diabetics and heart patients.",
            healthBenefits = listOf(
                "Controls blood sugar levels",
                "High in dietary fibre",
                "Rich in iron & calcium",
                "Gluten-free superfood",
                "Boosts immunity"
            ),
            imageRes = R.drawable.ic_millet_navane,
            colorHex = "#8B6914"
        ),
        Millet(
            id = 2,
            nameKannada = "ಸಜ್ಜೆ",
            nameEnglish = "Pearl Millet",
            description = "Sajje is a drought-resistant crop widely grown in North Karnataka. It is a powerhouse of protein and energy.",
            healthBenefits = listOf(
                "High protein content",
                "Excellent energy source",
                "Reduces cholesterol",
                "Good for bone health",
                "Aids digestion"
            ),
            imageRes = R.drawable.ic_millet_sajje,
            colorHex = "#6B8E23"
        ),
        Millet(
            id = 3,
            nameKannada = "ಬರಗು",
            nameEnglish = "Sorghum",
            description = "Baragu (Jowar) is a climate-resilient crop that requires 70% less water than paddy. It is a staple in many Karnataka households.",
            healthBenefits = listOf(
                "Gluten-free grain",
                "Rich in antioxidants",
                "Supports weight management",
                "Good for gut health",
                "Reduces inflammation"
            ),
            imageRes = R.drawable.ic_millet_baragu,
            colorHex = "#CD853F"
        ),
        Millet(
            id = 4,
            nameKannada = "ರಾಗಿ",
            nameEnglish = "Finger Millet",
            description = "Ragi is Karnataka's most beloved millet. It is the highest source of calcium among all cereals and is perfect for children and the elderly.",
            healthBenefits = listOf(
                "Highest calcium in cereals",
                "Prevents osteoporosis",
                "Great for growing children",
                "Natural coolant",
                "Manages anaemia"
            ),
            imageRes = R.drawable.ic_millet_ragi,
            colorHex = "#8B4513"
        ),
        Millet(
            id = 5,
            nameKannada = "ಊದಲು",
            nameEnglish = "Kodo Millet",
            description = "Udhalu is a minor millet with major health benefits. It is particularly beneficial for post-menopausal women and diabetics.",
            healthBenefits = listOf(
                "Manages diabetes",
                "Rich in phytochemicals",
                "Reduces oxidative stress",
                "Good for liver health",
                "Anti-microbial properties"
            ),
            imageRes = R.drawable.ic_millet_udhalu,
            colorHex = "#556B2F"
        )
    )

    // ─── Mandi Prices ───────────────────────────────────────────────────────

    fun getMandiPrices(): List<MandiPrice> = listOf(
        MandiPrice(
            id = 1, milletName = "Foxtail Millet", milletNameKannada = "ನವಣೆ",
            mandiName = "Davangere", currentPrice = 3200.0, previousPrice = 3050.0,
            weeklyHigh = 3250.0, weeklyLow = 2900.0,
            weeklyPrices = listOf(2900.0, 2980.0, 3050.0, 3100.0, 3050.0, 3150.0, 3200.0),
            lastUpdated = "Today, 9:00 AM"
        ),
        MandiPrice(
            id = 2, milletName = "Foxtail Millet", milletNameKannada = "ನವಣೆ",
            mandiName = "Bengaluru", currentPrice = 3450.0, previousPrice = 3500.0,
            weeklyHigh = 3550.0, weeklyLow = 3200.0,
            weeklyPrices = listOf(3200.0, 3300.0, 3400.0, 3500.0, 3550.0, 3500.0, 3450.0),
            lastUpdated = "Today, 8:30 AM"
        ),
        MandiPrice(
            id = 3, milletName = "Pearl Millet", milletNameKannada = "ಸಜ್ಜೆ",
            mandiName = "Hubli", currentPrice = 2800.0, previousPrice = 2750.0,
            weeklyHigh = 2850.0, weeklyLow = 2600.0,
            weeklyPrices = listOf(2600.0, 2650.0, 2700.0, 2750.0, 2800.0, 2750.0, 2800.0),
            lastUpdated = "Today, 9:15 AM"
        ),
        MandiPrice(
            id = 4, milletName = "Pearl Millet", milletNameKannada = "ಸಜ್ಜೆ",
            mandiName = "Bijapur", currentPrice = 2650.0, previousPrice = 2700.0,
            weeklyHigh = 2750.0, weeklyLow = 2500.0,
            weeklyPrices = listOf(2500.0, 2550.0, 2700.0, 2750.0, 2700.0, 2700.0, 2650.0),
            lastUpdated = "Today, 8:45 AM"
        ),
        MandiPrice(
            id = 5, milletName = "Sorghum", milletNameKannada = "ಬರಗು",
            mandiName = "Raichur", currentPrice = 2400.0, previousPrice = 2350.0,
            weeklyHigh = 2450.0, weeklyLow = 2200.0,
            weeklyPrices = listOf(2200.0, 2250.0, 2300.0, 2350.0, 2400.0, 2380.0, 2400.0),
            lastUpdated = "Today, 9:30 AM"
        ),
        MandiPrice(
            id = 6, milletName = "Sorghum", milletNameKannada = "ಬರಗು",
            mandiName = "Gulbarga", currentPrice = 2300.0, previousPrice = 2350.0,
            weeklyHigh = 2400.0, weeklyLow = 2150.0,
            weeklyPrices = listOf(2150.0, 2200.0, 2350.0, 2400.0, 2350.0, 2350.0, 2300.0),
            lastUpdated = "Today, 9:00 AM"
        ),
        MandiPrice(
            id = 7, milletName = "Finger Millet", milletNameKannada = "ರಾಗಿ",
            mandiName = "Mysuru", currentPrice = 3600.0, previousPrice = 3500.0,
            weeklyHigh = 3650.0, weeklyLow = 3300.0,
            weeklyPrices = listOf(3300.0, 3400.0, 3450.0, 3500.0, 3550.0, 3600.0, 3600.0),
            lastUpdated = "Today, 8:00 AM"
        ),
        MandiPrice(
            id = 8, milletName = "Finger Millet", milletNameKannada = "ರಾಗಿ",
            mandiName = "Tumkur", currentPrice = 3500.0, previousPrice = 3450.0,
            weeklyHigh = 3550.0, weeklyLow = 3200.0,
            weeklyPrices = listOf(3200.0, 3300.0, 3350.0, 3400.0, 3450.0, 3500.0, 3500.0),
            lastUpdated = "Today, 8:15 AM"
        )
    )

    // ─── Recipes ────────────────────────────────────────────────────────────

    fun getRecipes(): List<Recipe> = listOf(
        Recipe(
            id = 1,
            nameKannada = "ನವಣೆ ಅಕ್ಕಿ ಪಾಯಸ",
            nameEnglish = "Navane Kheer",
            milletType = "Navane",
            milletTypeKannada = "ನವಣೆ",
            description = "A creamy, sweet dessert made with foxtail millet, milk, and jaggery. Perfect for festivals and special occasions.",
            prepTimeMinutes = 10,
            cookTimeMinutes = 25,
            servings = 4,
            difficulty = Recipe.Difficulty.EASY,
            ingredients = listOf(
                "1 cup Navane (Foxtail Millet)",
                "4 cups full-fat milk",
                "½ cup jaggery (grated)",
                "2 tbsp ghee",
                "10 cashews",
                "10 raisins",
                "½ tsp cardamom powder",
                "A pinch of saffron"
            ),
            stepsKannada = listOf(
                "ನವಣೆಯನ್ನು ೩೦ ನಿಮಿಷ ನೆನೆಸಿ ನಂತರ ತೊಳೆಯಿರಿ.",
                "ಒಂದು ಪಾತ್ರೆಯಲ್ಲಿ ಘಿ ಕಾಯಿಸಿ ಗೋಡಂಬಿ ಮತ್ತು ದ್ರಾಕ್ಷಿ ಹುರಿಯಿರಿ.",
                "ನವಣೆ ಸೇರಿಸಿ ೨ ನಿಮಿಷ ಹುರಿಯಿರಿ.",
                "ಹಾಲು ಸೇರಿಸಿ ಮೃದುವಾಗುವವರೆಗೆ ಬೇಯಿಸಿ.",
                "ಬೆಲ್ಲ ಮತ್ತು ಏಲಕ್ಕಿ ಪುಡಿ ಸೇರಿಸಿ ಚೆನ್ನಾಗಿ ಕಲಸಿ.",
                "ಕೇಸರಿ ಹಾಕಿ ಬಿಸಿಯಾಗಿ ಬಡಿಸಿ."
            ),
            stepsEnglish = listOf(
                "Soak navane for 30 minutes, then rinse well.",
                "Heat ghee in a pan and fry cashews and raisins until golden.",
                "Add navane and roast for 2 minutes.",
                "Pour in milk and cook until millet is soft.",
                "Add jaggery and cardamom powder, stir well.",
                "Garnish with saffron and serve hot."
            ),
            healthTags = listOf("Diabetic Friendly", "High Iron", "Energy Boost"),
            imageRes = R.drawable.ic_recipe_kheer
        ),
        Recipe(
            id = 2,
            nameKannada = "ಸಜ್ಜೆ ರೊಟ್ಟಿ",
            nameEnglish = "Sajje Rotti",
            milletType = "Sajje",
            milletTypeKannada = "ಸಜ್ಜೆ",
            description = "Traditional pearl millet flatbread from North Karnataka. Served with spicy chutney and fresh butter.",
            prepTimeMinutes = 15,
            cookTimeMinutes = 20,
            servings = 4,
            difficulty = Recipe.Difficulty.MEDIUM,
            ingredients = listOf(
                "2 cups Sajje (Pearl Millet) flour",
                "Warm water as needed",
                "1 tsp salt",
                "1 onion (finely chopped)",
                "2 green chillies (chopped)",
                "Fresh coriander leaves",
                "Butter or ghee to serve"
            ),
            stepsKannada = listOf(
                "ಸಜ್ಜೆ ಹಿಟ್ಟಿಗೆ ಉಪ್ಪು, ಈರುಳ್ಳಿ, ಮೆಣಸಿನಕಾಯಿ ಸೇರಿಸಿ.",
                "ಬಿಸಿ ನೀರು ಹಾಕಿ ಮೃದುವಾದ ಹಿಟ್ಟು ಕಲಸಿ.",
                "ಹಿಟ್ಟನ್ನು ಚಿಕ್ಕ ಉಂಡೆ ಮಾಡಿ ಕೈಯಿಂದ ತೆಳ್ಳಗೆ ಚಪ್ಪಟೆ ಮಾಡಿ.",
                "ತವಾ ಕಾಯಿಸಿ ರೊಟ್ಟಿ ಹಾಕಿ ಎರಡೂ ಕಡೆ ಬೇಯಿಸಿ.",
                "ಘಿ ಅಥವಾ ಬೆಣ್ಣೆ ಹಚ್ಚಿ ಚಟ್ನಿಯೊಂದಿಗೆ ಬಡಿಸಿ."
            ),
            stepsEnglish = listOf(
                "Mix sajje flour with salt, onion, and green chillies.",
                "Add warm water gradually and knead into a soft dough.",
                "Make small balls and flatten them by hand into thin rounds.",
                "Heat a tawa and cook rotti on both sides until done.",
                "Apply ghee or butter and serve with chutney."
            ),
            healthTags = listOf("High Protein", "Gluten-Free", "Heart Healthy"),
            imageRes = R.drawable.ic_recipe_rotti
        ),
        Recipe(
            id = 3,
            nameKannada = "ಬರಗು ಉಪ್ಪಿಟ್ಟು",
            nameEnglish = "Baragu Upma",
            milletType = "Baragu",
            milletTypeKannada = "ಬರಗು",
            description = "A healthy and filling breakfast made with sorghum. Quick to prepare and packed with nutrients.",
            prepTimeMinutes = 10,
            cookTimeMinutes = 20,
            servings = 3,
            difficulty = Recipe.Difficulty.EASY,
            ingredients = listOf(
                "1 cup Baragu (Sorghum) semolina",
                "2 tbsp oil",
                "1 tsp mustard seeds",
                "1 tsp urad dal",
                "1 onion (chopped)",
                "2 green chillies",
                "1 carrot (grated)",
                "Salt to taste",
                "Fresh coriander"
            ),
            stepsKannada = listOf(
                "ಬರಗು ರವೆಯನ್ನು ಒಣ ಹುರಿದು ಪಕ್ಕಕ್ಕಿಡಿ.",
                "ಎಣ್ಣೆ ಕಾಯಿಸಿ ಸಾಸಿವೆ, ಉದ್ದಿನ ಬೇಳೆ ಒಡೆಯಿರಿ.",
                "ಈರುಳ್ಳಿ, ಮೆಣಸಿನಕಾಯಿ ಹಾಕಿ ಹೊಂಬಣ್ಣ ಬರುವವರೆಗೆ ಹುರಿಯಿರಿ.",
                "ಗಾಜರು ಸೇರಿಸಿ ೨ ನಿಮಿಷ ಬೇಯಿಸಿ.",
                "ಬಿಸಿ ನೀರು ಮತ್ತು ಉಪ್ಪು ಹಾಕಿ ಕುದಿಸಿ.",
                "ಹುರಿದ ರವೆ ಸೇರಿಸಿ ಚೆನ್ನಾಗಿ ಕಲಸಿ ಮುಚ್ಚಿ ಬೇಯಿಸಿ.",
                "ಕೊತ್ತಂಬರಿ ಸೊಪ್ಪಿನಿಂದ ಅಲಂಕರಿಸಿ ಬಡಿಸಿ."
            ),
            stepsEnglish = listOf(
                "Dry roast baragu semolina and set aside.",
                "Heat oil, add mustard seeds and urad dal, let them splutter.",
                "Add onion and green chillies, sauté until golden.",
                "Add grated carrot and cook for 2 minutes.",
                "Pour hot water and salt, bring to boil.",
                "Add roasted semolina, mix well, cover and cook.",
                "Garnish with coriander and serve hot."
            ),
            healthTags = listOf("Weight Management", "Antioxidant Rich", "Gut Health"),
            imageRes = R.drawable.ic_recipe_upma
        ),
        Recipe(
            id = 4,
            nameKannada = "ರಾಗಿ ಮುದ್ದೆ",
            nameEnglish = "Ragi Mudde",
            milletType = "Ragi",
            milletTypeKannada = "ರಾಗಿ",
            description = "The iconic Karnataka dish — finger millet balls served with sambar or saaru. A complete meal rich in calcium.",
            prepTimeMinutes = 5,
            cookTimeMinutes = 15,
            servings = 2,
            difficulty = Recipe.Difficulty.MEDIUM,
            ingredients = listOf(
                "1 cup Ragi (Finger Millet) flour",
                "2 cups water",
                "½ tsp salt",
                "1 tsp oil"
            ),
            stepsKannada = listOf(
                "ನೀರು ಕುದಿಸಿ ಉಪ್ಪು ಮತ್ತು ಎಣ್ಣೆ ಹಾಕಿ.",
                "ರಾಗಿ ಹಿಟ್ಟನ್ನು ನಿಧಾನವಾಗಿ ಸೇರಿಸುತ್ತಾ ಕಲಸಿ.",
                "ಮಧ್ಯಮ ಉರಿಯಲ್ಲಿ ಗಟ್ಟಿಯಾಗುವವರೆಗೆ ಬೇಯಿಸಿ.",
                "ಕೈಗೆ ನೀರು ಹಚ್ಚಿ ಉಂಡೆ ಮಾಡಿ.",
                "ಸಾರು ಅಥವಾ ಸಾಂಬಾರಿನೊಂದಿಗೆ ಬಡಿಸಿ."
            ),
            stepsEnglish = listOf(
                "Boil water with salt and oil.",
                "Gradually add ragi flour while stirring continuously.",
                "Cook on medium heat until the mixture thickens.",
                "Wet your hands and shape into smooth balls.",
                "Serve hot with sambar or saaru."
            ),
            healthTags = listOf("High Calcium", "Bone Health", "Kids Favourite", "Diabetic Friendly"),
            imageRes = R.drawable.ic_recipe_mudde
        ),
        Recipe(
            id = 5,
            nameKannada = "ನವಣೆ ಇಡ್ಲಿ",
            nameEnglish = "Navane Idli",
            milletType = "Navane",
            milletTypeKannada = "ನವಣೆ",
            description = "Soft and fluffy idlis made with foxtail millet. A healthy twist on the classic South Indian breakfast.",
            prepTimeMinutes = 480,
            cookTimeMinutes = 20,
            servings = 4,
            difficulty = Recipe.Difficulty.MEDIUM,
            ingredients = listOf(
                "2 cups Navane (Foxtail Millet)",
                "1 cup urad dal",
                "Salt to taste",
                "Water as needed",
                "Oil for greasing"
            ),
            stepsKannada = listOf(
                "ನವಣೆ ಮತ್ತು ಉದ್ದಿನ ಬೇಳೆ ಪ್ರತ್ಯೇಕವಾಗಿ ೬ ಗಂಟೆ ನೆನೆಸಿ.",
                "ಉದ್ದಿನ ಬೇಳೆ ನಯವಾಗಿ ರುಬ್ಬಿ ನಂತರ ನವಣೆ ರುಬ್ಬಿ.",
                "ಎರಡನ್ನೂ ಮಿಶ್ರ ಮಾಡಿ ಉಪ್ಪು ಹಾಕಿ ರಾತ್ರಿ ಹುಳಿ ಬರಲು ಬಿಡಿ.",
                "ಇಡ್ಲಿ ಅಚ್ಚಿಗೆ ಎಣ್ಣೆ ಹಚ್ಚಿ ಹಿಟ್ಟು ಹಾಕಿ.",
                "೧೫ ನಿಮಿಷ ಆವಿಯಲ್ಲಿ ಬೇಯಿಸಿ.",
                "ಚಟ್ನಿ ಮತ್ತು ಸಾಂಬಾರಿನೊಂದಿಗೆ ಬಡಿಸಿ."
            ),
            stepsEnglish = listOf(
                "Soak navane and urad dal separately for 6 hours.",
                "Grind urad dal smooth, then grind navane.",
                "Mix both, add salt, and ferment overnight.",
                "Grease idli moulds and pour batter.",
                "Steam for 15 minutes.",
                "Serve with chutney and sambar."
            ),
            healthTags = listOf("Probiotic", "High Iron", "Diabetic Friendly", "Light Meal"),
            imageRes = R.drawable.ic_recipe_idli
        ),
        Recipe(
            id = 6,
            nameKannada = "ಸಜ್ಜೆ ಖಿಚಡಿ",
            nameEnglish = "Sajje Khichdi",
            milletType = "Sajje",
            milletTypeKannada = "ಸಜ್ಜೆ",
            description = "A wholesome one-pot meal with pearl millet and lentils. Comfort food that is nutritious and easy to digest.",
            prepTimeMinutes = 15,
            cookTimeMinutes = 30,
            servings = 3,
            difficulty = Recipe.Difficulty.EASY,
            ingredients = listOf(
                "1 cup Sajje (Pearl Millet)",
                "½ cup moong dal",
                "1 onion (chopped)",
                "1 tomato (chopped)",
                "1 tsp cumin seeds",
                "½ tsp turmeric",
                "1 tsp garam masala",
                "Salt to taste",
                "2 tbsp ghee",
                "Fresh coriander"
            ),
            stepsKannada = listOf(
                "ಸಜ್ಜೆ ಮತ್ತು ಮೂಂಗ್ ದಾಲ್ ೩೦ ನಿಮಿಷ ನೆನೆಸಿ.",
                "ಘಿ ಕಾಯಿಸಿ ಜೀರಿಗೆ ಒಡೆಯಿರಿ.",
                "ಈರುಳ್ಳಿ ಹಾಕಿ ಹೊಂಬಣ್ಣ ಬರುವವರೆಗೆ ಹುರಿಯಿರಿ.",
                "ಟೊಮೇಟೊ, ಅರಿಶಿನ, ಗರಂ ಮಸಾಲ ಸೇರಿಸಿ.",
                "ನೆನೆಸಿದ ಸಜ್ಜೆ ಮತ್ತು ದಾಲ್ ಹಾಕಿ ನೀರು ಸೇರಿಸಿ.",
                "ಮೃದುವಾಗುವವರೆಗೆ ಬೇಯಿಸಿ ಕೊತ್ತಂಬರಿ ಹಾಕಿ ಬಡಿಸಿ."
            ),
            stepsEnglish = listOf(
                "Soak sajje and moong dal for 30 minutes.",
                "Heat ghee and splutter cumin seeds.",
                "Add onion and sauté until golden brown.",
                "Add tomato, turmeric, and garam masala.",
                "Add soaked sajje and dal with water.",
                "Cook until soft, garnish with coriander and serve."
            ),
            healthTags = listOf("High Protein", "One-Pot Meal", "Easy Digestion", "Heart Healthy"),
            imageRes = R.drawable.ic_recipe_khichdi
        )
    )

    // ─── FPO Contacts ───────────────────────────────────────────────────────

    fun getFpoContacts(): List<FpoContact> = listOf(
        FpoContact(
            id = 1,
            name = "Davangere Millet Farmers Co-op",
            location = "Davangere Market Yard",
            district = "Davangere",
            phone = "+91 98765 43210",
            millets = listOf("Navane", "Baragu"),
            minOrderKg = 50,
            pricePerKg = 32.0,
            rating = 4.5f
        ),
        FpoContact(
            id = 2,
            name = "Karnataka Millet Producers FPO",
            location = "Hubli APMC",
            district = "Dharwad",
            phone = "+91 87654 32109",
            millets = listOf("Sajje", "Baragu"),
            minOrderKg = 100,
            pricePerKg = 28.0,
            rating = 4.2f
        ),
        FpoContact(
            id = 3,
            name = "Mysuru Ragi Growers Society",
            location = "Mysuru Mandi",
            district = "Mysuru",
            phone = "+91 76543 21098",
            millets = listOf("Ragi", "Navane"),
            minOrderKg = 25,
            pricePerKg = 36.0,
            rating = 4.8f
        ),
        FpoContact(
            id = 4,
            name = "North Karnataka Millet Hub",
            location = "Bijapur APMC",
            district = "Vijayapura",
            phone = "+91 65432 10987",
            millets = listOf("Sajje", "Baragu", "Udhalu"),
            minOrderKg = 75,
            pricePerKg = 26.5,
            rating = 4.0f
        )
    )
}
