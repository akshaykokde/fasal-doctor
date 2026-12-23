package com.example.data

import com.example.model.CropDiseaseInfo

object PlantVillageCatalog {

    val diseases: List<CropDiseaseInfo> = listOf(
        // 0: Apple___Apple_scab
        CropDiseaseInfo(
            id = "apple_scab",
            classIndex = 0,
            label = "Apple___Apple_scab",
            cropNameEn = "Apple",
            cropNameHi = "सेब (Apple)",
            diseaseNameEn = "Apple Scab",
            diseaseNameHi = "सेब की पपड़ी रोग (Apple Scab)",
            isHealthy = false,
            explanationEn = "Fungal infection causing dull olive-green or brown velvety spots on leaves and scabby lesions on fruits. Often triggered by prolonged wet spring weather.",
            explanationHi = "फफूंद जनित रोग जिससे पत्तियों पर जैतून-हरे या भूरे मखमली धब्बे और फलों पर खुरदुरी पपड़ी बन जाती है। यह नमी और बारिश के बाद तेजी से फैलता है।",
            organicTreatmentsEn = listOf(
                "Spray bio-fungicide like Neem oil (3-5 ml/L) or Bacillus subtilis.",
                "Rake and destroy fallen leaves in autumn to eliminate overwintering spores.",
                "Prune tree canopy to improve airflow and allow foliage to dry faster."
            ),
            organicTreatmentsHi = listOf(
                "नीम तेल (3-5 मिली प्रति लीटर पानी) या बैसिलस सबटिलिस का छिड़काव करें।",
                "पेड़ के नीचे गिरी पत्तियों को इकट्ठा करके नष्ट कर दें ताकि फफूंद न फैले।",
                "हवा और धूप के लिए पेड़ की छंटाई (प्रूनिंग) करें ताकि पत्तियां जल्दी सूखें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Mancozeb 75% WP @ 2.5 g/L of water at bud break.",
                "Apply Captan 50% WP @ 2 g/L or Difenoconazole 25% EC @ 0.5 ml/L during active scab risk."
            ),
            chemicalTreatmentsHi = listOf(
                "कली फूटते समय मैंकोजेब (Mancozeb 75% WP) 2.5 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।",
                "संक्रमण होने पर डाइफेनोकोनाजोल (Difenoconazole 25% EC) 0.5 मिली प्रति लीटर पानी में छिड़कें।"
            ),
            yieldTipEn = "Plant scab-resistant apple cultivars (such as Prima, Liberty, or Enterprise) and ensure proper tree spacing.",
            yieldTipHi = "अगले सीजन में रोग-रोधी किस्में लगाएं और पेड़ों के बीच पर्याप्त दूरी रखें ताकि धूप और हवा ठीक से लगे।",
            keywordsEn = listOf("apple", "scab", "velvety", "olive", "brown spots", "fruit crust"),
            keywordsHi = listOf("सेब", "पपड़ी", "भूरे धब्बे", "मखमली", "फल पर दाग", "छाल")
        ),

        // 1: Apple___Black_rot
        CropDiseaseInfo(
            id = "apple_black_rot",
            classIndex = 1,
            label = "Apple___Black_rot",
            cropNameEn = "Apple",
            cropNameHi = "सेब (Apple)",
            diseaseNameEn = "Black Rot",
            diseaseNameHi = "सेब का काला सड़न रोग (Black Rot)",
            isHealthy = false,
            explanationEn = "Causes 'frog-eye' leaf spots with purple margins and mummified rotting black fruits clinging to branches.",
            explanationHi = "पत्तियों पर बैंगनी किनारे वाले 'मेढ़क की आंख' जैसे धब्बे बनते हैं और फल काले पड़कर सड़ जाते हैं तथा शाखाओं पर ही सूख जाते हैं।",
            organicTreatmentsEn = listOf(
                "Prune out dead wood, fire blight cankers, and mummified fruits promptly.",
                "Spray copper octanoate or copper hydroxide during pre-bloom."
            ),
            organicTreatmentsHi = listOf(
                "सूखी टहनियों और सूखे काले फलों को पेड़ से काटकर दूर जला दें।",
                "फूल खिलने से पहले कॉपर हाइड्रोक्साइड या जैविक कॉपर का छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Apply Thiophanate-methyl 70% WP @ 1 g/L or Captan 50% WP @ 2 g/L from silver tip stage."
            ),
            chemicalTreatmentsHi = listOf(
                "थियोफैनेट मिथाइल (Thiophanate-methyl 70% WP) 1 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Avoid bark damage during harvest and disinfect pruning shears with 70% alcohol between cuts.",
            yieldTipHi = "छंटाई के औजारों को सैनिटाइज करें और तने पर घाव न लगने दें ताकि फफूंद प्रवेश न कर सके।",
            keywordsEn = listOf("apple", "black rot", "frogeye", "mummy fruit", "canker"),
            keywordsHi = listOf("सेब", "काला सड़न", "सूखा फल", "काले धब्बे", "सड़ाव")
        ),

        // 2: Apple___Cedar_apple_rust
        CropDiseaseInfo(
            id = "apple_cedar_rust",
            classIndex = 2,
            label = "Apple___Cedar_apple_rust",
            cropNameEn = "Apple",
            cropNameHi = "सेब (Apple)",
            diseaseNameEn = "Cedar Apple Rust",
            diseaseNameHi = "सेब का रतुआ/गेरुआ रोग (Cedar Rust)",
            isHealthy = false,
            explanationEn = "Characterized by bright yellow-orange spots on the upper leaf surface that later develop spore-producing cups underneath.",
            explanationHi = "पत्तियों की ऊपरी सतह पर चमकदार पीले-नारंगी धब्बे बन जाते हैं और पत्तियों के नीचे दानेदार उभार दिखाई देते हैं।",
            organicTreatmentsEn = listOf(
                "Remove nearby red cedar or juniper trees that act as secondary fungal hosts.",
                "Apply sulfur-based organic sprays starting at pink bud stage."
            ),
            organicTreatmentsHi = listOf(
                "बगीचे के आसपास लगे जंगली जुनिपर या देवदार के पौधों को हटा दें जो फफूंद फैलाते हैं।",
                "कली खिलने पर घुलनशील गंधक (सल्फर) का छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Apply Myclobutanil 10% WP @ 1 g/L or Propiconazole 25% EC @ 1 ml/L upon sighting first yellow spots."
            ),
            chemicalTreatmentsHi = listOf(
                "माइक्लोबुटानिल (Myclobutanil) या प्रोपिकोनाजोल (Propiconazole) 1 मिली प्रति लीटर का समय पर छिड़काव करें।"
            ),
            yieldTipEn = "Choose rust-resistant varieties such as Redfree or Liberty for replanting.",
            yieldTipHi = "रतुआ रोधी किस्में लगाएं और समय पर निवारक फफूंदनाशक स्प्रे करें।",
            keywordsEn = listOf("apple", "cedar", "rust", "yellow orange spots", "spores"),
            keywordsHi = listOf("सेब", "रतुआ", "गेरुआ", "नारंगी धब्बे", "पीले धब्बे")
        ),

        // 3: Apple___healthy
        CropDiseaseInfo(
            id = "apple_healthy",
            classIndex = 3,
            label = "Apple___healthy",
            cropNameEn = "Apple",
            cropNameHi = "सेब (Apple)",
            diseaseNameEn = "Healthy Apple Foliage",
            diseaseNameHi = "स्वस्थ सेब का पौधा (Healthy)",
            isHealthy = true,
            explanationEn = "Leaves and fruit show vibrant green color, strong cellular structure, and no visible fungal or bacterial lesions.",
            explanationHi = "सेब का पौधा पूरी तरह स्वस्थ है। पत्तियां हरी-भरी हैं और किसी भी बीमारी या कीट का लक्षण नहीं है।",
            organicTreatmentsEn = listOf(
                "Maintain balanced soil organic matter with well-rotted cow dung compost.",
                "Apply prophylactic neem oil spray once a month to prevent aphid infestations."
            ),
            organicTreatmentsHi = listOf(
                "गोबर की सड़ी खाद या केंचुआ खाद देकर मिट्टी को पोषण दें।",
                "महीने में एक बार नीम के तेल का हल्का छिड़काव करें ताकि कीट दूर रहें।"
            ),
            chemicalTreatmentsEn = listOf(
                "No chemical treatment necessary. Maintain balanced NPK nutrition."
            ),
            chemicalTreatmentsHi = listOf(
                "किसी भी रासायनिक दवा की आवश्यकता नहीं है। संतुलित उर्वरक देते रहें।"
            ),
            yieldTipEn = "Perform light winter pruning and install sticky traps to monitor codling moths early.",
            yieldTipHi = "सर्दियों में उचित छंटाई करें और कीटों की निगरानी के लिए ट्रैप लगाएं।",
            keywordsEn = listOf("apple", "healthy", "clean", "normal", "green leaf"),
            keywordsHi = listOf("सेब", "स्वस्थ", "अच्छा", "हरा पत्ता", "कोई रोग नहीं")
        ),

        // 4: Blueberry___healthy
        CropDiseaseInfo(
            id = "blueberry_healthy",
            classIndex = 4,
            label = "Blueberry___healthy",
            cropNameEn = "Blueberry",
            cropNameHi = "ब्लूबेरी (Blueberry)",
            diseaseNameEn = "Healthy Blueberry",
            diseaseNameHi = "स्वस्थ ब्लूबेरी (Healthy)",
            isHealthy = true,
            explanationEn = "Blueberry foliage is lush, green, and completely free of blights, rust, or mummy berry fungal signs.",
            explanationHi = "ब्लूबेरी का पौधा पूरी तरह स्वस्थ है। पत्तियां साफ और ताजी हैं।",
            organicTreatmentsEn = listOf("Maintain acidic soil (pH 4.5 - 5.5) using pine bark mulch and peat moss."),
            organicTreatmentsHi = listOf("मिट्टी का पीएच 4.5 से 5.5 के बीच बनाए रखें और चीड़ की छाल की मल्चिंग करें।"),
            chemicalTreatmentsEn = listOf("No chemical intervention required."),
            chemicalTreatmentsHi = listOf("किसी रासायनिक दवा की जरूरत नहीं है।"),
            yieldTipEn = "Ensure continuous soil moisture with drip lines; blueberries have shallow fibrous root systems.",
            yieldTipHi = "ड्रिप सिंचाई द्वारा नमी बनाए रखें क्योंकि इसकी जड़ें उथली होती हैं।",
            keywordsEn = listOf("blueberry", "healthy"),
            keywordsHi = listOf("ब्लूबेरी", "स्वस्थ")
        ),

        // 5: Cherry_(including_sour)___Powdery_mildew
        CropDiseaseInfo(
            id = "cherry_powdery_mildew",
            classIndex = 5,
            label = "Cherry_(including_sour)___Powdery_mildew",
            cropNameEn = "Cherry",
            cropNameHi = "चेरी (Cherry)",
            diseaseNameEn = "Powdery Mildew",
            diseaseNameHi = "चेरी का चूर्णिल आसिता रोग (Powdery Mildew)",
            isHealthy = false,
            explanationEn = "White powdery fungal patches on young foliage and twigs causing leaves to curl upward and distort growth.",
            explanationHi = "पत्तियों और कोमल टहनियों पर सफेद पाउडर जैसा फफूंद जम जाता है, जिससे पत्तियां ऊपर की ओर मुड़ने लगती हैं।",
            organicTreatmentsEn = listOf(
                "Spray wettable sulfur @ 2-3 g/L or potassium bicarbonate (3 g/L).",
                "Apply diluted milk spray (1:9 with water) in bright sunlight."
            ),
            organicTreatmentsHi = listOf(
                "घुलनशील गंधक (सल्फर) 2-3 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।",
                "पोटैशियम बाइकार्बोनेट या छाछ/खट्टी लस्सी का छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Hexaconazole 5% SC @ 1 ml/L or Tebuconazole 25.9% EC @ 1 ml/L."
            ),
            chemicalTreatmentsHi = listOf(
                "हेक्साकोनाजोल (Hexaconazole 5% SC) 1 मिली प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Avoid overhead irrigation that raises humidity inside the tree canopy.",
            yieldTipHi = "ऊपर से पानी डालने (फव्वारा) से बचें ताकि पत्तियों पर अतिरिक्त नमी न रुके।",
            keywordsEn = listOf("cherry", "white powder", "powdery mildew", "curling leaves"),
            keywordsHi = listOf("चेरी", "सफेद पाउडर", "चूर्णिल आसिता", "पत्ती मुड़ना")
        ),

        // 6: Cherry_(including_sour)___healthy
        CropDiseaseInfo(
            id = "cherry_healthy",
            classIndex = 6,
            label = "Cherry_(including_sour)___healthy",
            cropNameEn = "Cherry",
            cropNameHi = "चेरी (Cherry)",
            diseaseNameEn = "Healthy Cherry",
            diseaseNameHi = "स्वस्थ चेरी (Healthy)",
            isHealthy = true,
            explanationEn = "Deep green gloss on foliage with no signs of fungal mildew, shot hole, or cankers.",
            explanationHi = "चेरी का पौधा स्वस्थ और चमकदार है। किसी बीमारी के लक्षण नहीं हैं।",
            organicTreatmentsEn = listOf("Apply compost tea and mulch around the drip line."),
            organicTreatmentsHi = listOf("तने के चारों ओर जैविक खाद और मल्चिंग दें।"),
            chemicalTreatmentsEn = listOf("No chemicals required."),
            chemicalTreatmentsHi = listOf("रासायनिक उपचार की आवश्यकता नहीं है।"),
            yieldTipEn = "Apply dormant oil spray in early spring to eliminate overwintering scale insects.",
            yieldTipHi = "शुरुआती वसंत में तेल का छिड़काव करें ताकि कीटों के अंडे नष्ट हो सकें।",
            keywordsEn = listOf("cherry", "healthy"),
            keywordsHi = listOf("चेरी", "स्वस्थ")
        ),

        // 7: Corn_(maize)___Cercospora_leaf_spot Gray_leaf_spot
        CropDiseaseInfo(
            id = "corn_gray_leaf_spot",
            classIndex = 7,
            label = "Corn_(maize)___Cercospora_leaf_spot Gray_leaf_spot",
            cropNameEn = "Corn (Maize)",
            cropNameHi = "मक्का (Maize / Corn)",
            diseaseNameEn = "Gray Leaf Spot (Cercospora)",
            diseaseNameHi = "मक्के का धब्बा रोग / भूरा धब्बा (Gray Leaf Spot)",
            isHealthy = false,
            explanationEn = "Rectangular gray to tan lesions restricted between leaf veins, causing severe leaf blighting and lodging.",
            explanationHi = "पत्तियों की नसों के बीच आयताकार भूरे-धूसर धब्बे बनते हैं, जिससे पत्तियां सूख जाती हैं और दाना कमजोर रह जाता है।",
            organicTreatmentsEn = listOf(
                "Apply Trichoderma viride enriched bio-compost to soil.",
                "Deep till crop residues after harvest to bury fungal inocula."
            ),
            organicTreatmentsHi = listOf(
                "ट्राइकोडर्मा विरिडी युक्त जैविक खाद मिट्टी में मिलाएं।",
                "फसल कटाई के बाद खेत की गहरी जुताई करके पुराने अवशेषों को मिट्टी में दबा दें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Azoxystrobin 18.2% + Difenoconazole 11.4% SC @ 1 ml/L or Pyraclostrobin @ 1 ml/L."
            ),
            chemicalTreatmentsHi = listOf(
                "एजॉक्सीस्ट्रोबिन + डाइफेनोकोनाजोल (Azoxystrobin + Difenoconazole) 1 मिली प्रति लीटर पानी में छिड़कें।"
            ),
            yieldTipEn = "Rotate corn with soybeans or legumes for 2 years to break the pathogen survival cycle.",
            yieldTipHi = "मक्के के बाद दलहनी फसलें (जैसे चना या सोयाबीन) लगाकर फसल चक्र अपनाएं।",
            keywordsEn = listOf("corn", "maize", "gray leaf spot", "rectangular spot", "tan lesion"),
            keywordsHi = listOf("मक्का", "मकई", "भूरे धब्बे", "आयताकार धब्बे", "पत्ती सूखना")
        ),

        // 8: Corn_(maize)___Common_rust_
        CropDiseaseInfo(
            id = "corn_common_rust",
            classIndex = 8,
            label = "Corn_(maize)___Common_rust_",
            cropNameEn = "Corn (Maize)",
            cropNameHi = "मक्का (Maize / Corn)",
            diseaseNameEn = "Common Rust",
            diseaseNameHi = "मक्के का रतुआ / गेरुआ रोग (Common Rust)",
            isHealthy = false,
            explanationEn = "Oval to elongate reddish-brown pustules scattered across both leaf surfaces that erupt and release powdery cinnamon-colored spores.",
            explanationHi = "पत्ती की दोनों सतहों पर लाल-भूरे रंग के दानेदार फफोले बन जाते हैं, जिन्हें छूने पर उंगली पर जंग जैसा पाउडर लग जाता है।",
            organicTreatmentsEn = listOf(
                "Spray sour buttermilk (chaach) fermented with copper vessel @ 50 ml/L.",
                "Maintain optimal plant spacing to reduce canopy humidity."
            ),
            organicTreatmentsHi = listOf(
                "तांबे के बर्तन में रखी खट्टी छाछ (50 मिली प्रति लीटर) का छिड़काव करें।",
                "पौधों के बीच पर्याप्त दूरी रखें ताकि हवा का संचार बना रहे।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Propiconazole 25% EC @ 1 ml/L or Mancozeb 75% WP @ 2.5 g/L upon first sighting."
            ),
            chemicalTreatmentsHi = listOf(
                "प्रोपिकोनाजोल (Propiconazole 25% EC) 1 मिली या मैंकोजेब 2.5 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Plant rust-resistant hybrid corn seeds and avoid late-season sowing.",
            yieldTipHi = "रतुआ-रोधी हाइब्रिड बीजों का चयन करें और मक्के की बुवाई में ज्यादा देरी न करें।",
            keywordsEn = listOf("corn", "rust", "reddish pustule", "cinnamon spore", "brown powder"),
            keywordsHi = listOf("मक्का", "रतुआ", "गेरुआ", "जंग", "लाल भूरे दाने", "फफोले")
        ),

        // 9: Corn_(maize)___Northern_Leaf_Blight
        CropDiseaseInfo(
            id = "corn_northern_leaf_blight",
            classIndex = 9,
            label = "Corn_(maize)___Northern_Leaf_Blight",
            cropNameEn = "Corn (Maize)",
            cropNameHi = "मक्का (Maize / Corn)",
            diseaseNameEn = "Northern Leaf Blight",
            diseaseNameHi = "मक्के का झुलसा रोग (Northern Leaf Blight)",
            isHealthy = false,
            explanationEn = "Large, cigar-shaped grayish-green to tan lesions starting on lower leaves and rapidly burning entire foliage during humid periods.",
            explanationHi = "पत्तियों पर सिगार के आकार के बड़े लंबे धूसर-भूरे धब्बे बनते हैं। पूरी पत्तियां झुलसकर सूखने लगती हैं।",
            organicTreatmentsEn = listOf(
                "Apply Pseudomonas fluorescens bio-agent @ 5 g/L as foliar spray.",
                "Remove and burn heavily blighted lower leaves."
            ),
            organicTreatmentsHi = listOf(
                "स्यूडोमोनास फ्लोरोसेंस जैविक पाउडर 5 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।",
                "रोगग्रस्त निचली पत्तियों को तोड़कर खेत से बाहर नष्ट कर दें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Azoxystrobin 18.2% + Difenoconazole 11.4% SC @ 1 ml/L or Mancozeb @ 2.5 g/L."
            ),
            chemicalTreatmentsHi = listOf(
                "एजॉक्सीस्ट्रोबिन + डाइफेनोकोनाजोल 1 मिली या मैंकोजेब 2.5 ग्राम प्रति लीटर का छिड़काव करें।"
            ),
            yieldTipEn = "Choose resistant hybrids and maintain balanced potassium (potash) in the soil to strengthen leaf tissue.",
            yieldTipHi = "खेत में पोटाश की संतुलित मात्रा दें ताकि पत्तियों की रोग प्रतिरोधक क्षमता मजबूत रहे।",
            keywordsEn = listOf("corn", "northern leaf blight", "cigar shape lesion", "leaf burn"),
            keywordsHi = listOf("मक्का", "झुलसा", "सिगार धब्बा", "पत्ती जलना", "सूखना")
        ),

        // 10: Corn_(maize)___healthy
        CropDiseaseInfo(
            id = "corn_healthy",
            classIndex = 10,
            label = "Corn_(maize)___healthy",
            cropNameEn = "Corn (Maize)",
            cropNameHi = "मक्का (Maize / Corn)",
            diseaseNameEn = "Healthy Corn",
            diseaseNameHi = "स्वस्थ मक्का (Healthy)",
            isHealthy = true,
            explanationEn = "Strong broad green leaves without fungal lesions, rust pustules, or insect boreholes.",
            explanationHi = "मक्के की फसल पूरी तरह स्वस्थ है। पत्तियां चौड़ी, हरी और मजबूत हैं।",
            organicTreatmentsEn = listOf("Apply Jeevamrutha or vermicompost during knee-high and tasseling stages."),
            organicTreatmentsHi = listOf("घुटने की ऊंचाई और भुट्टा बनते समय जीवामृत या केंचुआ खाद दें।"),
            chemicalTreatmentsEn = listOf("No chemical treatments needed."),
            chemicalTreatmentsHi = listOf("किसी दवा की जरूरत नहीं है।"),
            yieldTipEn = "Ensure critical irrigations at silking and grain filling stages for maximum cob weight.",
            yieldTipHi = "भुट्टे में दाना भरते समय खेत में नमी की कमी न होने दें।",
            keywordsEn = listOf("corn", "maize", "healthy"),
            keywordsHi = listOf("मक्का", "स्वस्थ")
        ),

        // 11: Grape___Black_rot
        CropDiseaseInfo(
            id = "grape_black_rot",
            classIndex = 11,
            label = "Grape___Black_rot",
            cropNameEn = "Grape",
            cropNameHi = "अंगूर (Grape)",
            diseaseNameEn = "Grape Black Rot",
            diseaseNameHi = "अंगूर का काला सड़न रोग (Grape Black Rot)",
            isHealthy = false,
            explanationEn = "Small brownish leaf spots with black fruiting bodies, leading to berries turning brown, shriveling into hard black mummies.",
            explanationHi = "पत्तियों पर भूरे धब्बे बनते हैं और अंगूर के दाने काले पड़कर सिकुड़ जाते हैं और किशमिश जैसे सख्त होकर लटके रहते हैं।",
            organicTreatmentsEn = listOf(
                "Remove and burn shriveled black mummified berries from vines.",
                "Apply Bordeaux mixture 1% or copper oxychloride before blooming."
            ),
            organicTreatmentsHi = listOf(
                "बेल पर लटके सड़े-काले अंगूरों को तोड़कर जला दें।",
                "फूल आने से पहले 1% बोर्डो मिश्रण या कॉपर ऑक्सीक्लोराइड का छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Myclobutanil 10% WP @ 1 g/L or Mancozeb 75% WP @ 2 g/L."
            ),
            chemicalTreatmentsHi = listOf(
                "माइक्लोबुटानिल (Myclobutanil) 1 ग्राम या मैंकोजेब 2 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Prune vines open to let direct sunlight reach clusters and dry morning dew rapidly.",
            yieldTipHi = "बेल की छंटाई इस तरह करें कि गुच्छों तक सीधी धूप पहुंचे और नमी जल्दी सूखे।",
            keywordsEn = listOf("grape", "black rot", "mummified berry", "black grape"),
            keywordsHi = listOf("अंगूर", "काला सड़न", "अंगूर सड़ना", "सूखे दाने")
        ),

        // 12: Grape___Esca_(Black_Measles)
        CropDiseaseInfo(
            id = "grape_esca",
            classIndex = 12,
            label = "Grape___Esca_(Black_Measles)",
            cropNameEn = "Grape",
            cropNameHi = "अंगूर (Grape)",
            diseaseNameEn = "Esca (Black Measles)",
            diseaseNameHi = "अंगूर का एस्का / ब्लैक मीसल्स (Esca)",
            isHealthy = false,
            explanationEn = "Interveinal yellow and brown striping ('tiger-stripe' pattern) on leaves with dark pinpoint measles spots on berries.",
            explanationHi = "पत्तियों पर बाघ की धारियों जैसा पीला और भूरा पैटर्न बन जाता है तथा अंगूर के दानों पर काले खसरे जैसे बारीक चकत्ते उभर आते हैं।",
            organicTreatmentsEn = listOf(
                "Disinfect large pruning wounds with Trichoderma-based pruning paste.",
                "Avoid pruning during wet weather."
            ),
            organicTreatmentsHi = listOf(
                "छंटाई के घावों पर ट्राइकोडर्मा या बोर्डो पेस्ट लगाएं।",
                "बारिश या गीले मौसम में बेल की छंटाई कभी न करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Apply Fosetyl-Al @ 2.5 g/L or systemic strobilurins to support vine vigor."
            ),
            chemicalTreatmentsHi = listOf(
                "फॉसेटाइल-अल (Fosetyl-Al) 2.5 ग्राम प्रति लीटर का स्प्रे करें।"
            ),
            yieldTipEn = "Prevent trunk damage from mechanical cultivation and renew dying cordons.",
            yieldTipHi = "बेल के मुख्य तने को चोट से बचाएं और पुराने रोगग्रस्त हिस्सों को बदलें।",
            keywordsEn = listOf("grape", "esca", "black measles", "tiger stripe"),
            keywordsHi = listOf("अंगूर", "एस्का", "बाघ धारी", "खसरा धब्बे")
        ),

        // 13: Grape___Leaf_blight_(Isariopsis_Leaf_Spot)
        CropDiseaseInfo(
            id = "grape_leaf_blight",
            classIndex = 13,
            label = "Grape___Leaf_blight_(Isariopsis_Leaf_Spot)",
            cropNameEn = "Grape",
            cropNameHi = "अंगूर (Grape)",
            diseaseNameEn = "Leaf Blight (Isariopsis)",
            diseaseNameHi = "अंगूर का पत्ती झुलसा रोग (Leaf Blight)",
            isHealthy = false,
            explanationEn = "Irregular brown lesions on leaves with dark borders that cause premature leaf yellowing and defoliation.",
            explanationHi = "पत्तियों पर अनियमित भूरे धब्बे बनते हैं, जिससे पत्तियां समय से पहले पीली होकर गिरने लगती हैं।",
            organicTreatmentsEn = listOf(
                "Spray copper hydroxide @ 2 g/L or garlic-chilli bio-extract.",
                "Ensure vine canopy is well aerated."
            ),
            organicTreatmentsHi = listOf(
                "कॉपर हाइड्रोक्साइड 2 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।",
                "पत्तियों में हवा के आवागमन के लिए अतिरिक्त डालियों को छांटें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Carbendazim 12% + Mancozeb 63% WP (SAAF) @ 2 g/L."
            ),
            chemicalTreatmentsHi = listOf(
                "साफ (कार्बेन्डाजिम + मैंकोजेब) 2 ग्राम प्रति लीटर पानी में मिलाकर छिड़काव करें।"
            ),
            yieldTipEn = "Keep irrigation regular without allowing vines to undergo extreme drought stress.",
            yieldTipHi = "नियमित ड्रिप सिंचाई करें ताकि बेल पर सूखे का तनाव न पड़े।",
            keywordsEn = listOf("grape", "leaf blight", "isariopsis", "brown spot"),
            keywordsHi = listOf("अंगूर", "पत्ती झुलसा", "पत्ती गिरना")
        ),

        // 14: Grape___healthy
        CropDiseaseInfo(
            id = "grape_healthy",
            classIndex = 14,
            label = "Grape___healthy",
            cropNameEn = "Grape",
            cropNameHi = "अंगूर (Grape)",
            diseaseNameEn = "Healthy Grape Vine",
            diseaseNameHi = "स्वस्थ अंगूर की बेल (Healthy)",
            isHealthy = true,
            explanationEn = "Crisp, fully expanded green leaves with clean cluster development and vigorous shoot tips.",
            explanationHi = "अंगूर की बेल पूरी तरह स्वस्थ है। पत्तियां हरी-भरी और गुच्छे साफ-सुथरे हैं।",
            organicTreatmentsEn = listOf("Apply seaweed extract spray for healthy cluster sizing."),
            organicTreatmentsHi = listOf("फलों के अच्छे विकास के लिए समुद्री शैवाल (Seaweed) अर्क का छिड़काव करें।"),
            chemicalTreatmentsEn = listOf("No chemical treatments necessary."),
            chemicalTreatmentsHi = listOf("किसी दवा की जरूरत नहीं है।"),
            yieldTipEn = "Thin excessive clusters to balance leaf-to-fruit ratio for sweeter grapes.",
            yieldTipHi = "अधिक फल होने पर कुछ गुच्छों को छांट दें ताकि बचे हुए अंगूर बड़े और मीठे बनें।",
            keywordsEn = listOf("grape", "healthy"),
            keywordsHi = listOf("अंगूर", "स्वस्थ")
        ),

        // 15: Orange___Haunglongbing_(Citrus_greening)
        CropDiseaseInfo(
            id = "orange_citrus_greening",
            classIndex = 15,
            label = "Orange___Haunglongbing_(Citrus_greening)",
            cropNameEn = "Orange / Citrus",
            cropNameHi = "संतरा / नींबू वर्गीय (Orange / Citrus)",
            diseaseNameEn = "Citrus Greening (Huanglongbing)",
            diseaseNameHi = "संतरे का ग्रीनिंग / पीलापन रोग (Citrus Greening)",
            isHealthy = false,
            explanationEn = "Blotchy, asymmetrical leaf mottling with yellow veins, lopsided bitter fruits that stay partially green and drop early. Spread by citrus psyllids.",
            explanationHi = "पत्तियों पर अनियमित पीला धब्बेदार पैटर्न (पीली नसें), फल टेढ़े-मेढ़े और कड़वे हो जाते हैं जो नीचे से हरे ही रहते हैं। यह रोग सिट्रस साइला कीट द्वारा फैलता है।",
            organicTreatmentsEn = listOf(
                "Spray 2% horticultural mineral oil or neem oil (5 ml/L) to control psyllid vectors.",
                "Supply chelated zinc, manganese, and iron micronutrients to alleviate deficiency symptoms."
            ),
            organicTreatmentsHi = listOf(
                "साइला कीट की रोकथाम के लिए नीम तेल (5 मिली प्रति लीटर) का छिड़काव करें।",
                "जिंक, मैंगनीज और आयरन युक्त सूक्ष्म पोषक तत्वों का नियमित छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Control vector psyllids using Imidacloprid 17.8% SL @ 0.5 ml/L or Thiamethoxam 25% WG @ 0.3 g/L."
            ),
            chemicalTreatmentsHi = listOf(
                "साइला कीट को मारने के लिए इमिडाक्लोप्रिड (Imidacloprid) 0.5 मिली प्रति लीटर पानी में छिड़कें।"
            ),
            yieldTipEn = "Purchase only certified disease-free grafted saplings from registered nurseries.",
            yieldTipHi = "हमेशा प्रमाणित और रोग-मुक्त नर्सरी से ही नए पौधे खरीदें।",
            keywordsEn = listOf("orange", "citrus", "greening", "huanglongbing", "yellow vein", "mottling"),
            keywordsHi = listOf("संतरा", "नींबू", "ग्रीनिंग", "पीली नसें", "टेढ़ा फल", "साइला")
        ),

        // 16: Peach___Bacterial_spot
        CropDiseaseInfo(
            id = "peach_bacterial_spot",
            classIndex = 16,
            label = "Peach___Bacterial_spot",
            cropNameEn = "Peach",
            cropNameHi = "आड़ू (Peach)",
            diseaseNameEn = "Bacterial Spot",
            diseaseNameHi = "आड़ू का जीवाणु धब्बा रोग (Bacterial Spot)",
            isHealthy = false,
            explanationEn = "Small angular purple-brown spots on leaves that drop out creating a 'shot-hole' look, along with pitted lesions on fruit.",
            explanationHi = "पत्तियों पर छोटे कोणीय बैंगनी-भूरे धब्बे बनते हैं जो सूखकर गिर जाते हैं, जिससे पत्ती में छलनी जैसे छेद हो जाते हैं।",
            organicTreatmentsEn = listOf(
                "Spray fixed copper during dormant season.",
                "Avoid excessive nitrogen fertilization which produces soft, susceptible tissue."
            ),
            organicTreatmentsHi = listOf(
                "पतझड़ और कली फूटने के समय कॉपर का छिड़काव करें।",
                "अधिक यूरिया (नाइट्रोजन) देने से बचें जिससे ऊतक बहुत कोमल न हों।"
            ),
            chemicalTreatmentsEn = listOf(
                "Apply Streptocycline @ 0.5 g/L mixed with Copper Oxychloride @ 2 g/L."
            ),
            chemicalTreatmentsHi = listOf(
                "स्ट्रेप्टोसाइक्लिन (Streptocycline) 0.5 ग्राम + कॉपर ऑक्सीक्लोराइड 2 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Plant windbreaks around orchards to reduce sandblasting leaf injury where bacteria enter.",
            yieldTipHi = "बगीचे के चारों ओर हवा-रोधक पेड़ लगाएं ताकि तेज हवा से पत्तियों पर खरोंच न लगे।",
            keywordsEn = listOf("peach", "bacterial spot", "shot hole", "pitted fruit"),
            keywordsHi = listOf("आड़ू", "जीवाणु धब्बा", "छलनी पत्ता", "छेद")
        ),

        // 17: Peach___healthy
        CropDiseaseInfo(
            id = "peach_healthy",
            classIndex = 17,
            label = "Peach___healthy",
            cropNameEn = "Peach",
            cropNameHi = "आड़ू (Peach)",
            diseaseNameEn = "Healthy Peach",
            diseaseNameHi = "स्वस्थ आड़ू (Healthy)",
            isHealthy = true,
            explanationEn = "Vibrant spear-shaped leaves free of leaf curl, bacterial spots, or brown rot fungi.",
            explanationHi = "आड़ू का पौधा स्वस्थ है। पत्तियां साफ और फल चमकदार हैं।",
            organicTreatmentsEn = listOf("Apply compost and maintain weed-free tree basins."),
            organicTreatmentsHi = listOf("पेड़ के थाले में खरपतवार न होने दें और जैविक खाद दें।"),
            chemicalTreatmentsEn = listOf("No chemical treatments needed."),
            chemicalTreatmentsHi = listOf("किसी दवा की आवश्यकता नहीं है।"),
            yieldTipEn = "Thin young peaches to 6-8 inches apart for larger, sweeter harvest.",
            yieldTipHi = "छोटे फलों की छंटाई करके 6-8 इंच की दूरी रखें ताकि फल बड़े और मीठे हों।",
            keywordsEn = listOf("peach", "healthy"),
            keywordsHi = listOf("आड़ू", "स्वस्थ")
        ),

        // 18: Pepper,_bell___Bacterial_spot
        CropDiseaseInfo(
            id = "pepper_bacterial_spot",
            classIndex = 18,
            label = "Pepper,_bell___Bacterial_spot",
            cropNameEn = "Bell Pepper / Chilli",
            cropNameHi = "शिमला मिर्च / मिर्च (Bell Pepper)",
            diseaseNameEn = "Bacterial Spot",
            diseaseNameHi = "मिर्च का जीवाणु धब्बा रोग (Bacterial Spot)",
            isHealthy = false,
            explanationEn = "Water-soaked circular lesions on leaves turning brown with greasy margins; severe infection causes leaf drop and sunburned fruit.",
            explanationHi = "पत्तियों पर पानी से भीगे जैसे भूरे धब्बे बनते हैं जिनके किनारे चिकने होते हैं। पत्तियां तेजी से गिरती हैं और मिर्च धूप से जल जाती है।",
            organicTreatmentsEn = listOf(
                "Treat seeds with hot water (50°C for 25 minutes) before sowing.",
                "Spray copper hydroxide @ 2 g/L mixed with bio-fungicide Bacillus subtilis."
            ),
            organicTreatmentsHi = listOf(
                "बुवाई से पहले बीज को 50 डिग्री गर्म पानी में 25 मिनट उपचारित करें।",
                "कॉपर हाइड्रोक्साइड 2 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Streptocycline @ 0.5 g/L + Copper Oxychloride @ 2 g/L every 10-14 days."
            ),
            chemicalTreatmentsHi = listOf(
                "स्ट्रेप्टोसाइक्लिन 0.5 ग्राम + कॉपर ऑक्सीक्लोराइड 2 ग्राम प्रति लीटर का 10-14 दिनों पर छिड़काव करें।"
            ),
            yieldTipEn = "Use drip irrigation instead of overhead sprinklers to keep pepper foliage dry.",
            yieldTipHi = "ड्रिप सिंचाई का उपयोग करें ताकि मिर्च की पत्तियों पर पानी न पड़े।",
            keywordsEn = listOf("pepper", "bell pepper", "chilli", "bacterial spot", "leaf drop"),
            keywordsHi = listOf("शिमला मिर्च", "मिर्च", "जीवाणु धब्बा", "पत्ती गिरना", "भूरे दाग")
        ),

        // 19: Pepper,_bell___healthy
        CropDiseaseInfo(
            id = "pepper_healthy",
            classIndex = 19,
            label = "Pepper,_bell___healthy",
            cropNameEn = "Bell Pepper / Chilli",
            cropNameHi = "शिमला मिर्च / मिर्च (Bell Pepper)",
            diseaseNameEn = "Healthy Bell Pepper",
            diseaseNameHi = "स्वस्थ शिमला मिर्च (Healthy)",
            isHealthy = true,
            explanationEn = "Lush dark-green canopy with no mosaic mottle, curl, or bacterial lesions.",
            explanationHi = "मिर्च का पौधा पूरी तरह स्वस्थ है। पत्तियां गहरी हरी और बिना किसी मरोड़ के हैं।",
            organicTreatmentsEn = listOf("Spray cow urine (Gomutra) diluted 1:10 with water as a growth promoter."),
            organicTreatmentsHi = listOf("गोमूत्र (1:10 पानी में) का छिड़काव करें जो पौधे को चमक और पोषण देता है।"),
            chemicalTreatmentsEn = listOf("No chemical treatments needed."),
            chemicalTreatmentsHi = listOf("किसी दवा की जरूरत नहीं है।"),
            yieldTipEn = "Support heavy fruit-bearing branches with stakes or nylon trellising to prevent lodging.",
            yieldTipHi = "पौधों को लकड़ी या धागे का सहारा दें ताकि फलों के वजन से शाखाएं न टूटें।",
            keywordsEn = listOf("pepper", "healthy"),
            keywordsHi = listOf("मिर्च", "शिमला मिर्च", "स्वस्थ")
        ),

        // 20: Potato___Early_blight
        CropDiseaseInfo(
            id = "potato_early_blight",
            classIndex = 20,
            label = "Potato___Early_blight",
            cropNameEn = "Potato",
            cropNameHi = "आलू (Potato)",
            diseaseNameEn = "Early Blight (Alternaria)",
            diseaseNameHi = "आलू का अगेती झुलसा रोग (Early Blight)",
            isHealthy = false,
            explanationEn = "Dark brown to black spots with characteristic concentric rings ('target board' pattern) on older lower leaves.",
            explanationHi = "निचली पत्तियों पर गहरे भूरे-काले छल्लेदार धब्बे (टारगेट बोर्ड जैसे) बनते हैं। धीरे-धीरे पत्तियां पीली पड़कर सूख जाती हैं।",
            organicTreatmentsEn = listOf(
                "Spray Neem oil @ 5 ml/L or Trichoderma viride @ 5 g/L.",
                "Ensure proper row spacing and hill up soil properly around stems."
            ),
            organicTreatmentsHi = listOf(
                "नीम तेल 5 मिली या ट्राइकोडर्मा विरिडी 5 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।",
                "पौधों पर मिट्टी सही तरह से चढ़ाएं ताकि कंद ढके रहें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Mancozeb 75% WP @ 2.5 g/L or Chlorothalonil 75% WP @ 2 g/L on initial symptom appearance."
            ),
            chemicalTreatmentsHi = listOf(
                "शुरुआती लक्षण दिखते ही मैंकोजेब 2.5 ग्राम या क्लोरोथैलोनिल 2 ग्राम प्रति लीटर का छिड़काव करें।"
            ),
            yieldTipEn = "Ensure adequate nitrogen and potassium balance; nutrient-stressed potato plants succumb fastest.",
            yieldTipHi = "पोटाश की पर्याप्त खुराक दें क्योंकि कमजोर पौधे पर झुलसा सबसे पहले हमला करता है।",
            keywordsEn = listOf("potato", "early blight", "target board", "concentric rings", "alternaria"),
            keywordsHi = listOf("आलू", "अगेती झुलसा", "छल्लेदार धब्बे", "टारगेट", "पत्ती सूखना")
        ),

        // 21: Potato___Late_blight
        CropDiseaseInfo(
            id = "potato_late_blight",
            classIndex = 21,
            label = "Potato___Late_blight",
            cropNameEn = "Potato",
            cropNameHi = "आलू (Potato)",
            diseaseNameEn = "Late Blight (Phytophthora)",
            diseaseNameHi = "आलू का पछेती झुलसा रोग (Late Blight)",
            isHealthy = false,
            explanationEn = "Devastating water-soaked black lesions on leaves and stems with fine white cottony mold underneath during humid, cool, foggy weather.",
            explanationHi = "ठंडे, नम और कोहरे वाले मौसम में पत्तियों और तनों पर काले-सड़े धब्बे बन जाते हैं और पत्तियों के नीचे सफेद रूई जैसी फफूंद दिखती है। यह पूरी फसल 2-3 दिन में नष्ट कर सकता है।",
            organicTreatmentsEn = listOf(
                "Spray Bordeaux mixture 1% prophylactically before foggy weather sets in.",
                "Immediately burn infected vines to prevent tuber rot."
            ),
            organicTreatmentsHi = listOf(
                "कोहरा शुरू होने से पहले 1% बोर्डो मिश्रण या कॉपर फफूंदनाशक का एहतियातन छिड़काव करें।",
                "संक्रमित पौधों को तुरंत उखाड़कर गहरे गड्ढे में दबाएं या जला दें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Metalaxyl 8% + Mancozeb 64% WP (Ridomil MZ) @ 2.5 g/L or Cymoxanil + Mancozeb @ 2 g/L immediately."
            ),
            chemicalTreatmentsHi = listOf(
                "तुरंत रिडोमिल (Metalaxyl + Mancozeb) 2.5 ग्राम या साइमोक्सानिल + मैंकोजेब 2 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Plant certified disease-free seed tubers of blight-tolerant varieties like Kufri Pukhraj or Kufri Jyoti.",
            yieldTipHi = "रोग-रोधी किस्में (जैसे कुफरी ज्योति, कुफरी पुखराज) के प्रमाणित बीज ही बोएं।",
            keywordsEn = listOf("potato", "late blight", "phytophthora", "white mold", "water soaked lesion", "fog"),
            keywordsHi = listOf("आलू", "पछेती झुलसा", "सफेद फफूंद", "काला पत्ता", "कोहरा", "सड़न")
        ),

        // 22: Potato___healthy
        CropDiseaseInfo(
            id = "potato_healthy",
            classIndex = 22,
            label = "Potato___healthy",
            cropNameEn = "Potato",
            cropNameHi = "आलू (Potato)",
            diseaseNameEn = "Healthy Potato",
            diseaseNameHi = "स्वस्थ आलू (Healthy)",
            isHealthy = true,
            explanationEn = "Sturdy upright potato haulms with dense green leaves, devoid of blight spots, mosaic virus, or aphid damage.",
            explanationHi = "आलू की फसल एकदम स्वस्थ है। पौधे हरे-भरे, घने और बिना किसी रोग के हैं।",
            organicTreatmentsEn = listOf("Apply wood ash and well-composted manure for natural potassium."),
            organicTreatmentsHi = listOf("लकड़ी की राख और वर्मीकम्पोस्ट दें जिससे कंद का आकार बड़ा हो।"),
            chemicalTreatmentsEn = listOf("No chemical intervention required."),
            chemicalTreatmentsHi = listOf("किसी रासायनिक दवा की जरूरत नहीं है।"),
            yieldTipEn = "Do proper earthing-up (hilling) at 30 and 45 days to prevent greening of tubers by sunlight.",
            yieldTipHi = "30 और 45 दिन पर अच्छी तरह मिट्टी चढ़ाएं ताकि आलू धूप से हरे न पड़ें।",
            keywordsEn = listOf("potato", "healthy"),
            keywordsHi = listOf("आलू", "स्वस्थ")
        ),

        // 23: Raspberry___healthy
        CropDiseaseInfo(
            id = "raspberry_healthy",
            classIndex = 23,
            label = "Raspberry___healthy",
            cropNameEn = "Raspberry",
            cropNameHi = "रसभरी (Raspberry)",
            diseaseNameEn = "Healthy Raspberry",
            diseaseNameHi = "स्वस्थ रसभरी (Healthy)",
            isHealthy = true,
            explanationEn = "Vigorous canes with uniform green serrated leaves free of cane blight or rust.",
            explanationHi = "रसभरी की झाड़ियां स्वस्थ और हरी-भरी हैं।",
            organicTreatmentsEn = listOf("Mulch heavily with straw to retain soil moisture."),
            organicTreatmentsHi = listOf("स्ट्रॉ (पुआल) की मल्चिंग करें ताकि मिट्टी में नमी बनी रहे।"),
            chemicalTreatmentsEn = listOf("No chemicals needed."),
            chemicalTreatmentsHi = listOf("दवा की आवश्यकता नहीं है।"),
            yieldTipEn = "Prune out spent floricanes immediately after fruit harvest to foster new primocanes.",
            yieldTipHi = "फल तोड़ने के बाद पुरानी सूखी शाखाओं को काट दें ताकि नई शाखाएं निकलें।",
            keywordsEn = listOf("raspberry", "healthy"),
            keywordsHi = listOf("रसभरी", "स्वस्थ")
        ),

        // 24: Soybean___healthy
        CropDiseaseInfo(
            id = "soybean_healthy",
            classIndex = 24,
            label = "Soybean___healthy",
            cropNameEn = "Soybean",
            cropNameHi = "सोयाबीन (Soybean)",
            diseaseNameEn = "Healthy Soybean",
            diseaseNameHi = "स्वस्थ सोयाबीन (Healthy)",
            isHealthy = true,
            explanationEn = "Broad trifoliate green leaves, active nodulation at root zone, with no rust or anthracnose spots.",
            explanationHi = "सोयाबीन का पौधा पूरी तरह स्वस्थ है। पत्तियां हरी हैं और जड़ों में नाइट्रोजन की गांठे अच्छी बनी हैं।",
            organicTreatmentsEn = listOf("Inoculate seeds with Rhizobium japonicum bio-culture at sowing time."),
            organicTreatmentsHi = listOf("बुवाई के समय राइजोबियम कल्चर से बीजोपचार अवश्य करें।"),
            chemicalTreatmentsEn = listOf("No chemicals required."),
            chemicalTreatmentsHi = listOf("रासायनिक दवा की आवश्यकता नहीं है।"),
            yieldTipEn = "Ensure critical soil moisture during pod filling (R5 stage) to avoid shriveled seeds.",
            yieldTipHi = "फलियों में दाना भरते समय खेत में नमी बनाए रखें।",
            keywordsEn = listOf("soybean", "healthy"),
            keywordsHi = listOf("सोयाबीन", "स्वस्थ")
        ),

        // 25: Squash___Powdery_mildew
        CropDiseaseInfo(
            id = "squash_powdery_mildew",
            classIndex = 25,
            label = "Squash___Powdery_mildew",
            cropNameEn = "Squash / Pumpkin",
            cropNameHi = "कद्दू / लौकी वर्गीय (Squash / Cucurbits)",
            diseaseNameEn = "Powdery Mildew",
            diseaseNameHi = "कद्दू का चूर्णिल आसिता रोग (Powdery Mildew)",
            isHealthy = false,
            explanationEn = "Talcum powder-like white fungal coating covering upper and lower leaf surfaces, causing leaves to turn brown, crisp, and die.",
            explanationHi = "पत्तियों पर सफेद पाउडर (टेलकम पाउडर जैसा) जम जाता है। पत्तियां सूखकर भूरी और पापड़ जैसी कड़क हो जाती हैं।",
            organicTreatmentsEn = listOf(
                "Spray baking soda (sodium bicarbonate @ 4 g/L) with a few drops of liquid soap.",
                "Apply cow milk diluted 1:10 with water every 7 days in bright sunlight."
            ),
            organicTreatmentsHi = listOf(
                "मीठा सोडा (बेकिंग सोडा) 4 ग्राम प्रति लीटर पानी में थोड़ी साबुन मिलाकर छिड़कें।",
                "दूध या खट्टी छाछ को पानी में मिलाकर धूप में छिड़कें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Hexaconazole 5% EC @ 1 ml/L or Dinocap 48% EC @ 1 ml/L or Wettable Sulfur @ 2 g/L."
            ),
            chemicalTreatmentsHi = listOf(
                "हेक्साकोनाजोल 1 मिली या घुलनशील सल्फर 2 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Choose powdery mildew resistant squash cultivars and space vines 4-6 feet apart.",
            yieldTipHi = "पौधों के बीच पर्याप्त फासला रखें ताकि धूप सीधे पत्तों पर लगे।",
            keywordsEn = listOf("squash", "pumpkin", "cucurbit", "powdery mildew", "white powder"),
            keywordsHi = listOf("कद्दू", "लौकी", "सफेद पाउडर", "चूर्णिल आसिता", "पत्ता सूखना")
        ),

        // 26: Strawberry___Leaf_scorch
        CropDiseaseInfo(
            id = "strawberry_leaf_scorch",
            classIndex = 26,
            label = "Strawberry___Leaf_scorch",
            cropNameEn = "Strawberry",
            cropNameHi = "स्ट्रॉबेरी (Strawberry)",
            diseaseNameEn = "Leaf Scorch (Diplocarpon)",
            diseaseNameHi = "स्ट्रॉबेरी का पत्ती झुलसा रोग (Leaf Scorch)",
            isHealthy = false,
            explanationEn = "Irregular purple to dark brown blotches coalescing together, making the entire leaf look scorched or burnt.",
            explanationHi = "पत्तियों पर बैंगनी और गहरे भूरे रंग के धब्बे आपस में मिलकर पूरी पत्ती को झुलसा (जला) हुआ बना देते हैं।",
            organicTreatmentsEn = listOf(
                "Remove and compost infected old foliage right after fruiting season.",
                "Apply copper-based organic protectant spray."
            ),
            organicTreatmentsHi = listOf(
                "फल समाप्त होने पर पुरानी झुलसी पत्तियों को काटकर हटा दें।",
                "जैविक कॉपर फफूंदनाशक का छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Captan 50% WP @ 2 g/L or Thiophanate-methyl 70% WP @ 1 g/L."
            ),
            chemicalTreatmentsHi = listOf(
                "कैप्टन (Captan 50% WP) 2 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Use raised plastic mulch beds with drip irrigation to avoid leaf splash from rain.",
            yieldTipHi = "प्लास्टिक मल्चिंग और ड्रिप सिस्टम लगाएं ताकि सिंचाई का पानी पत्तियों पर न उछले।",
            keywordsEn = listOf("strawberry", "leaf scorch", "purple blotch", "burnt leaf"),
            keywordsHi = listOf("स्ट्रॉबेरी", "पत्ती झुलसा", "बैंगनी धब्बे", "जली पत्ती")
        ),

        // 27: Strawberry___healthy
        CropDiseaseInfo(
            id = "strawberry_healthy",
            classIndex = 27,
            label = "Strawberry___healthy",
            cropNameEn = "Strawberry",
            cropNameHi = "स्ट्रॉबेरी (Strawberry)",
            diseaseNameEn = "Healthy Strawberry",
            diseaseNameHi = "स्वस्थ स्ट्रॉबेरी (Healthy)",
            isHealthy = true,
            explanationEn = "Bright green trifoliate crowns without angular spots, powdery mildew, or fruit anthracnose.",
            explanationHi = "स्ट्रॉबेरी का पौधा पूरी तरह स्वस्थ है। पत्तियां हरी और ताजी हैं।",
            organicTreatmentsEn = listOf("Apply compost tea through drip lines to sustain vigorous berry production."),
            organicTreatmentsHi = listOf("ड्रिप से कम्पोस्ट टी दें ताकि फल बड़े और लाल बनें।"),
            chemicalTreatmentsEn = listOf("No chemical treatments needed."),
            chemicalTreatmentsHi = listOf("दवा की आवश्यकता नहीं है।"),
            yieldTipEn = "Maintain silver-black mulch to regulate root temperature and deter thrips.",
            yieldTipHi = "सिल्वर-ब्लैक मल्चिंग शीट का प्रयोग करें जिससे कीट दूर रहें और नमी बनी रहे।",
            keywordsEn = listOf("strawberry", "healthy"),
            keywordsHi = listOf("स्ट्रॉबेरी", "स्वस्थ")
        ),

        // 28: Tomato___Bacterial_spot
        CropDiseaseInfo(
            id = "tomato_bacterial_spot",
            classIndex = 28,
            label = "Tomato___Bacterial_spot",
            cropNameEn = "Tomato",
            cropNameHi = "टमाटर (Tomato)",
            diseaseNameEn = "Bacterial Spot (Xanthomonas)",
            diseaseNameHi = "टमाटर का जीवाणु धब्बा रोग (Bacterial Spot)",
            isHealthy = false,
            explanationEn = "Small, dark brown water-soaked angular spots on leaves that turn greasy. Fruits show raised scabby blister-like spots.",
            explanationHi = "पत्तियों पर छोटे, काले-भूरे पानी जैसे धब्बे बनते हैं जो बाद में तेलिया हो जाते हैं। फलों पर उभरे हुए खुरदुरे छाले जैसे दाने बन जाते हैं।",
            organicTreatmentsEn = listOf(
                "Treat seeds with hot water (50°C for 25 mins) or 10% trisodium phosphate before planting.",
                "Spray copper hydroxide @ 2 g/L mixed with Bacillus subtilis bio-agent."
            ),
            organicTreatmentsHi = listOf(
                "बुवाई से पहले बीज का गर्म पानी (50 डिग्री पर 25 मिनट) से उपचार करें।",
                "कॉपर हाइड्रोक्साइड 2 ग्राम प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Apply Streptocycline @ 0.5 g/L combined with Copper Oxychloride 50% WP @ 2.5 g/L every 7-10 days."
            ),
            chemicalTreatmentsHi = listOf(
                "स्ट्रेप्टोसाइक्लिन 0.5 ग्राम + कॉपर ऑक्सीक्लोराइड 2.5 ग्राम प्रति लीटर पानी में मिलाकर 7-10 दिन के अंतराल पर छिड़कें।"
            ),
            yieldTipEn = "Avoid working in tomato fields when foliage is wet from rain or morning dew.",
            yieldTipHi = "जब पत्तियां ओस या बारिश से गीली हों, तब खेत में न जाएं ताकि बैक्टीरिया न फैले।",
            keywordsEn = listOf("tomato", "bacterial spot", "greasy spots", "fruit blister"),
            keywordsHi = listOf("टमाटर", "जीवाणु धब्बा", "तेलिया धब्बे", "फल पर दाने")
        ),

        // 29: Tomato___Early_blight
        CropDiseaseInfo(
            id = "tomato_early_blight",
            classIndex = 29,
            label = "Tomato___Early_blight",
            cropNameEn = "Tomato",
            cropNameHi = "टमाटर (Tomato)",
            diseaseNameEn = "Early Blight (Alternaria)",
            diseaseNameHi = "टमाटर का अगेती झुलसा रोग (Early Blight)",
            isHealthy = false,
            explanationEn = "Target-like concentric brown rings starting on older lower foliage, spreading upward and causing yellowing and heavy defoliation.",
            explanationHi = "निचली पुरानी पत्तियों पर छल्लेदार (कंसेंट्रिक रिंग) गोल भूरे धब्बे बनते हैं। पत्तियां पीली पड़कर सूखती हैं और फल भी धूप से खराब होते हैं।",
            organicTreatmentsEn = listOf(
                "Remove and destroy bottom 12 inches of foliage (pruning lower leaves) to stop soil splash.",
                "Spray bio-control agent Trichoderma harzianum @ 5 g/L or Neem oil @ 5 ml/L."
            ),
            organicTreatmentsHi = listOf(
                "जमीन से 1 फीट ऊपर तक की निचली पत्तियों को काट दें ताकि मिट्टी से फफूंद न लगे।",
                "नीम तेल (5 मिली/लीटर) या ट्राइकोडर्मा (5 ग्राम/लीटर) का छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Mancozeb 75% WP @ 2.5 g/L or Chlorothalonil 75% WP @ 2 g/L or Azoxystrobin @ 1 ml/L."
            ),
            chemicalTreatmentsHi = listOf(
                "मैंकोजेब (Mancozeb) 2.5 ग्राम या एमिस्टार (Azoxystrobin) 1 मिली प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Stake tomato plants securely and apply straw mulch to shield foliage from rain-splashed soil spores.",
            yieldTipHi = "टमाटर के पौधों को बांस-तार पर बांधें और नीचे पुआल की मल्चिंग करें।",
            keywordsEn = listOf("tomato", "early blight", "concentric rings", "target board", "alternaria"),
            keywordsHi = listOf("टमाटर", "अगेती झुलसा", "छल्लेदार धब्बे", "टारगेट", "पत्ती पीली")
        ),

        // 30: Tomato___Late_blight
        CropDiseaseInfo(
            id = "tomato_late_blight",
            classIndex = 30,
            label = "Tomato___Late_blight",
            cropNameEn = "Tomato",
            cropNameHi = "टमाटर (Tomato)",
            diseaseNameEn = "Late Blight (Phytophthora)",
            diseaseNameHi = "टमाटर का पछेती झुलसा रोग (Late Blight)",
            isHealthy = false,
            explanationEn = "Rapid water-soaked greasy brown lesions on leaves and stems that turn black, with white mildew under leaves in wet cool weather. Causes brown rotting fruits.",
            explanationHi = "पत्तियों और तनों पर पानी से भीगे काले-भूरे धब्बे, पत्तियों के नीचे सफेद फफूंद और फलों पर सख्त भूरे सड़े हुए दाग। नम ठंडे मौसम में यह 2-3 दिन में पूरा खेत बर्बाद कर सकता है।",
            organicTreatmentsEn = listOf(
                "Apply Bordeaux mixture 1% immediately upon warning of cold humid weather.",
                "Uproot and burn heavily infected plants to protect healthy rows."
            ),
            organicTreatmentsHi = listOf(
                "ठंडा और नम मौसम होते ही 1% बोर्डो मिश्रण का छिड़काव करें।",
                "गंभीर रूप से बीमार पौधों को तुरंत उखाड़कर जला दें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Metalaxyl + Mancozeb (Ridomil Gold) @ 2.5 g/L or Dimethomorph 50% WP @ 1 g/L."
            ),
            chemicalTreatmentsHi = listOf(
                "रिडोमिल गोल्ड (Metalaxyl + Mancozeb) 2.5 ग्राम या डाइमेथोमॉर्फ 1 ग्राम प्रति लीटर पानी में मिलाकर तुरंत छिड़कें।"
            ),
            yieldTipEn = "Do not plant tomatoes next to potatoes, which share and multiply the late blight pathogen.",
            yieldTipHi = "आलू और टमाटर को कभी पास-पास न लगाएं क्योंकि दोनों में यह बीमारी तेजी से फैलती है।",
            keywordsEn = listOf("tomato", "late blight", "phytophthora", "white mold", "water soaked", "cold fog"),
            keywordsHi = listOf("टमाटर", "पछेती झुलसा", "काला धब्बा", "सफेद फफूंद", "सड़न", "कोहरा")
        ),

        // 31: Tomato___Leaf_Mold
        CropDiseaseInfo(
            id = "tomato_leaf_mold",
            classIndex = 31,
            label = "Tomato___Leaf_Mold",
            cropNameEn = "Tomato",
            cropNameHi = "टमाटर (Tomato)",
            diseaseNameEn = "Leaf Mold (Passalora)",
            diseaseNameHi = "टमाटर का पत्ती फफूंद रोग (Leaf Mold)",
            isHealthy = false,
            explanationEn = "Pale greenish to yellow spots on upper leaf surface, with dense olive-green to brown velvety mold growing directly underneath.",
            explanationHi = "पत्तियों की ऊपरी सतह पर हल्के पीले धब्बे और ठीक नीचे जैतून-हरे या भूरे रंग की मखमली फफूंद उग आती है। यह पॉलीहाउस में ज्यादा फैलती है।",
            organicTreatmentsEn = listOf(
                "Ventilate greenhouses or polyhouses to drop relative humidity below 80%.",
                "Spray bio-fungicide Bacillus amyloliquefaciens or copper soap."
            ),
            organicTreatmentsHi = listOf(
                "पॉलीहाउस में वेंटिलेशन बढ़ाएं ताकि नमी 80% से कम रहे।",
                "जैविक कॉपर या बैसिलस फफूंदनाशक का छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Difenoconazole 25% EC @ 0.5 ml/L or Chlorothalonil 75% WP @ 2 g/L."
            ),
            chemicalTreatmentsHi = listOf(
                "डाइफेनोकोनाजोल (Difenoconazole) 0.5 मिली प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Prune sucker shoots (side branches) regularly to enhance airflow through the crop canopy.",
            yieldTipHi = "अतिरिक्त शाखाओं (सकर्स) की समय पर छंटाई करें ताकि पौधों के बीच हवा का संचार अच्छा रहे।",
            keywordsEn = listOf("tomato", "leaf mold", "velvety mold", "yellow spot", "polyhouse"),
            keywordsHi = listOf("टमाटर", "पत्ती फफूंद", "मखमली", "हरा भूरा फफूंद", "पीला पत्ता")
        ),

        // 32: Tomato___Septoria_leaf_spot
        CropDiseaseInfo(
            id = "tomato_septoria",
            classIndex = 32,
            label = "Tomato___Septoria_leaf_spot",
            cropNameEn = "Tomato",
            cropNameHi = "टमाटर (Tomato)",
            diseaseNameEn = "Septoria Leaf Spot",
            diseaseNameHi = "टमाटर का सेप्टोरिया धब्बा रोग (Septoria Leaf Spot)",
            isHealthy = false,
            explanationEn = "Numerous small circular spots with gray or tan centers and dark brown borders, peppered with tiny black fruiting specks.",
            explanationHi = "पत्तियों पर अनगिनत छोटे गोल धब्बे बनते हैं जिनका केंद्र धूसर/सफेद और किनारा गहरा भूरा होता है। बीच में काले बारीक दाने दिखाई देते हैं।",
            organicTreatmentsEn = listOf(
                "Remove lowest infected leaves as soon as first spots appear.",
                "Apply organic copper sulfate or copper octanoate."
            ),
            organicTreatmentsHi = listOf(
                "शुरुआती धब्बे दिखते ही रोगग्रस्त निचली पत्तियों को तोड़कर नष्ट करें।",
                "कॉपर सल्फेट या जैविक कॉपर का छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Mancozeb 75% WP @ 2.5 g/L or Chlorothalonil @ 2 g/L every 10 days."
            ),
            chemicalTreatmentsHi = listOf(
                "मैंकोजेब 2.5 ग्राम या क्लोरोथैलोनिल 2 ग्राम प्रति लीटर पानी में 10 दिन पर छिड़कें।"
            ),
            yieldTipEn = "Practice a 3-year crop rotation without solanaceous crops (tomato, potato, eggplant).",
            yieldTipHi = "टमाटर वाले खेत में 2-3 साल तक आलू, बैंगन या मिर्च न लगाएं।",
            keywordsEn = listOf("tomato", "septoria", "small spots", "gray center", "black specks"),
            keywordsHi = listOf("टमाटर", "सेप्टोरिया", "छोटे गोल धब्बे", "सफेद केंद्र", "भूरा किनारा")
        ),

        // 33: Tomato___Spider_mites Two-spotted_spider_mite
        CropDiseaseInfo(
            id = "tomato_spider_mites",
            classIndex = 33,
            label = "Tomato___Spider_mites Two-spotted_spider_mite",
            cropNameEn = "Tomato",
            cropNameHi = "टमाटर (Tomato)",
            diseaseNameEn = "Spider Mites (Two-Spotted)",
            diseaseNameHi = "टमाटर का लाल मकड़ी / माइट कीट (Spider Mites)",
            isHealthy = false,
            explanationEn = "Fine yellow stippling and bronzing on upper leaves, accompanied by fine silky webbing under leaves where microscopic mites feed on plant sap.",
            explanationHi = "पत्तियों पर बारीक पीले-सफेद बिंदु बन जाते हैं और पत्तियों के नीचे बारीक रेशमी जाला बन जाता है। गर्म और सूखे मौसम में लाल मकड़ी रस चूसकर पत्तियां सुखा देती है।",
            organicTreatmentsEn = listOf(
                "Spray high-pressure water spray on undersides of leaves to knock off mites and webs.",
                "Apply Neem oil (10,000 ppm) @ 3-5 ml/L or horticultural insecticidal soap."
            ),
            organicTreatmentsHi = listOf(
                "पत्तियों के नीचे तेज धार से पानी का छिड़काव करके जाले और माइट धो दें।",
                "नीम तेल (10,000 पीपीएम) 3-5 मिली प्रति लीटर या साबुन के घोल का छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Spiromesifen 22.9% SC (Oberon) @ 1 ml/L or Propargite 57% EC @ 2 ml/L or Abamectin 1.9% EC @ 0.5 ml/L."
            ),
            chemicalTreatmentsHi = listOf(
                "ओबेरॉन (Spiromesifen) 1 मिली या प्रोपारगाइट 2 मिली प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Keep field borders moist and free of dusty weeds during hot dry spells.",
            yieldTipHi = "गर्मियों में खेत की मेड़ों पर धूल और खरपतवार न जमने दें, नमी बनाए रखें।",
            keywordsEn = listOf("tomato", "spider mite", "two spotted", "webbing", "yellow stippling", "bronzing"),
            keywordsHi = listOf("टमाटर", "मकड़ी", "माइट", "जाला", "पीले बिंदु", "पत्ता जलना")
        ),

        // 34: Tomato___Target_Spot
        CropDiseaseInfo(
            id = "tomato_target_spot",
            classIndex = 34,
            label = "Tomato___Target_Spot",
            cropNameEn = "Tomato",
            cropNameHi = "टमाटर (Tomato)",
            diseaseNameEn = "Target Spot (Corynespora)",
            diseaseNameHi = "टमाटर का टारगेट स्पॉट रोग (Target Spot)",
            isHealthy = false,
            explanationEn = "Brown necrotic lesions with light brown centers and dark concentric rings on leaves, flowers, and fruit.",
            explanationHi = "पत्तियों, फूलों और फलों पर गहरे भूरे छल्लेदार धब्बे बनते हैं जिनका केंद्र हल्का भूरा होता है। फूल झड़ जाते हैं।",
            organicTreatmentsEn = listOf(
                "Prune lower foliage and optimize spacing for sun penetration.",
                "Spray copper octanoate bio-formulation."
            ),
            organicTreatmentsHi = listOf(
                "निचली पत्तियों की छंटाई करें ताकि पौधे में धूप पहुंचे।",
                "जैविक कॉपर का छिड़काव करें।"
            ),
            chemicalTreatmentsEn = listOf(
                "Spray Azoxystrobin 18.2% + Difenoconazole 11.4% SC @ 1 ml/L or Fluxapyroxad + Pyraclostrobin."
            ),
            chemicalTreatmentsHi = listOf(
                "एजॉक्सीस्ट्रोबिन + डाइफेनोकोनाजोल 1 मिली प्रति लीटर पानी में मिलाकर छिड़कें।"
            ),
            yieldTipEn = "Avoid excessive overhead irrigation and install plastic mulch to suppress fungal ascospore release.",
            yieldTipHi = "ऊपर से पानी देने से बचें और मल्चिंग शीट लगाएं।",
            keywordsEn = listOf("tomato", "target spot", "corynespora", "concentric ring"),
            keywordsHi = listOf("टमाटर", "टारगेट स्पॉट", "छल्लेदार दाग", "फूल गिरना")
        ),

        // 35: Tomato___Tomato_Yellow_Leaf_Curl_Virus
        CropDiseaseInfo(
            id = "tomato_yellow_leaf_curl",
            classIndex = 35,
            label = "Tomato___Tomato_Yellow_Leaf_Curl_Virus",
            cropNameEn = "Tomato",
            cropNameHi = "टमाटर (Tomato)",
            diseaseNameEn = "Yellow Leaf Curl Virus (TYLCV)",
            diseaseNameHi = "टमाटर का पीला पत्ती मरोड़िया रोग (Yellow Leaf Curl / Maatha Bandha)",
            isHealthy = false,
            explanationEn = "Severe upward curling and cupping of young leaves, yellow margins, stunted bushy plant growth, and massive flower drop. Transmitted by whiteflies.",
            explanationHi = "पौधे की नई पत्तियां ऊपर की ओर मुड़कर कटोरी जैसी बन जाती हैं, पत्तियां पीली पड़ जाती हैं और पौधे की बढ़वार रुक जाती है (माथा बंध जाना)। यह रोग सफेद मक्खी (Whitefly) द्वारा फैलता है।",
            organicTreatmentsEn = listOf(
                "Install yellow sticky traps (20-25 traps per acre) to catch flying whiteflies.",
                "Spray 5% Neem Seed Kernel Extract (NSKE) or Neem oil (10,000 ppm) @ 4 ml/L.",
                "Cover nursery beds with 40-50 mesh insect netting."
            ),
            organicTreatmentsHi = listOf(
                "सफेद मक्खी पकड़ने के लिए खेत में पीले चिपचिपे ट्रैप (20-25 ट्रैप प्रति एकड़) लगाएं।",
                "नीम का काढ़ा या नीम तेल (10,000 पीपीएम) 4 मिली प्रति लीटर का छिड़काव करें।",
                "नर्सरी को 40 मेश की जाली से ढककर रखें ताकि सफेद मक्खी न बैठ सके।"
            ),
            chemicalTreatmentsEn = listOf(
                "Control vector whiteflies with Diafenthiuron 50% WP @ 1.2 g/L or Acetamiprid 20% SP @ 0.3 g/L or Spiromesifen @ 1 ml/L."
            ),
            chemicalTreatmentsHi = listOf(
                "सफेद मक्खी की रोकथाम के लिए डायफेंथियूरॉन (Pegasus) 1.2 ग्राम या एसिटामिप्रिड 0.3 ग्राम प्रति लीटर पानी में छिड़कें।"
            ),
            yieldTipEn = "Grow TYLCV-resistant tomato hybrids (such as US-440, To-3251, or Abhinav) during high-whitefly seasons.",
            yieldTipHi = "मरोड़िया रोग रोधी हाइब्रिड किस्में (जैसे अभिनव या यूएस 440) ही लगाएं।",
            keywordsEn = listOf("tomato", "yellow leaf curl", "tylcv", "whitefly", "cupped leaf", "stunted"),
            keywordsHi = listOf("टमाटर", "पीला पत्ती मरोड़िया", "माथा बंधा", "सफेद मक्खी", "कटोरी पत्ता", "पत्ती मुड़ना")
        ),

        // 36: Tomato___Tomato_mosaic_virus
        CropDiseaseInfo(
            id = "tomato_mosaic_virus",
            classIndex = 36,
            label = "Tomato___Tomato_mosaic_virus",
            cropNameEn = "Tomato",
            cropNameHi = "टमाटर (Tomato)",
            diseaseNameEn = "Tomato Mosaic Virus (ToMV)",
            diseaseNameHi = "टमाटर का मोजेक वायरस (Tomato Mosaic Virus)",
            isHealthy = false,
            explanationEn = "Mottled light and dark green patterns on foliage, distorted 'shoestring' leaves, plant stunting, and uneven fruit ripening. Spread mechanically by hands and tools.",
            explanationHi = "पत्तियों पर हल्के और गहरे हरे रंग के चितकबरे धब्बे (मोजेक), पत्तियां धागे जैसी पतली हो जाती हैं और फल एक समान नहीं पकते। यह हाथों और औजारों से फैलता है।",
            organicTreatmentsEn = listOf(
                "Wash hands with 20% non-fat dry milk solution before handling tomato seedlings.",
                "Immediately pull and burn infected plants; do not compost them."
            ),
            organicTreatmentsHi = listOf(
                "पौधों को छूने से पहले हाथों को साबुन या दूध के घोल से धोएं।",
                "रोगग्रस्त पौधे को तुरंत जड़ सहित उखाड़कर जला दें।"
            ),
            chemicalTreatmentsEn = listOf(
                "No direct viricide exists. Spray micronutrients and seaweed extract to sustain plant vigor."
            ),
            chemicalTreatmentsHi = listOf(
                "वायरस की कोई रासायनिक दवा नहीं होती। पौधे को ताकत देने के लिए सूक्ष्म पोषक तत्व छिड़कें।"
            ),
            yieldTipEn = "Do not smoke or use tobacco near tomato plants; workers using tobacco can transmit mosaic virus directly.",
            yieldTipHi = "खेत में तंबाकू या बीड़ी-सिगरेट का उपयोग न करें क्योंकि इससे वायरस फैलता है।",
            keywordsEn = listOf("tomato", "mosaic virus", "mottled", "shoestring", "tobacco"),
            keywordsHi = listOf("टमाटर", "मोजेक", "चितकबरे पत्ते", "धागे जैसे पत्ते")
        ),

        // 37: Tomato___healthy
        CropDiseaseInfo(
            id = "tomato_healthy",
            classIndex = 37,
            label = "Tomato___healthy",
            cropNameEn = "Tomato",
            cropNameHi = "टमाटर (Tomato)",
            diseaseNameEn = "Healthy Tomato Plant",
            diseaseNameHi = "स्वस्थ टमाटर का पौधा (Healthy)",
            isHealthy = true,
            explanationEn = "Robust deep green foliage, vigorous flowering clusters, and smooth unblemished developing fruits.",
            explanationHi = "टमाटर का पौधा पूरी तरह स्वस्थ है। पत्तियां ताजी, गहरी हरी हैं और फूल तथा फल बहुत अच्छे बन रहे हैं।",
            organicTreatmentsEn = listOf(
                "Apply Panchagavya (3% spray) or Jeevamrutha every 15 days to enhance flowering and fruit set.",
                "Maintain organic straw mulch around plant root zones."
            ),
            organicTreatmentsHi = listOf(
                "हर 15 दिन में 3% पंचगव्य या जीवामृत का छिड़काव करें जिससे फल ज्यादा आएं।",
                "पौधों की जड़ों के पास पुआल की मल्चिंग बनाए रखें।"
            ),
            chemicalTreatmentsEn = listOf("No chemical treatments needed. Maintain balanced 19:19:19 NPK through fertigation."),
            chemicalTreatmentsHi = listOf("दवा की आवश्यकता नहीं है। संतुलित पानी और 19:19:19 खाद ड्रिप से दें।"),
            yieldTipEn = "Spray 0.2% Boron (Solubor) at peak flowering to avoid blossom end rot and fruit cracking.",
            yieldTipHi = "फूल आते समय 1 ग्राम बोरॉन प्रति लीटर पानी में मिलाकर छिड़कें ताकि फल फटने से बचें।",
            keywordsEn = listOf("tomato", "healthy", "good", "green"),
            keywordsHi = listOf("टमाटर", "स्वस्थ", "अच्छा", "हरा पत्ता")
        )
    )

    private val diseaseMapByLabel: Map<String, CropDiseaseInfo> = diseases.associateBy { it.label }
    private val diseaseMapByIndex: Map<Int, CropDiseaseInfo> = diseases.associateBy { it.classIndex }

    fun getByIndex(index: Int): CropDiseaseInfo? = diseaseMapByIndex[index]

    fun getByLabel(label: String): CropDiseaseInfo? {
        val trimmed = label.trim()
        val clean = if (trimmed.matches(Regex("""^\d+\s+.*"""))) trimmed.substringAfter(" ").trim() else trimmed
        return diseaseMapByLabel[clean]
            ?: diseaseMapByLabel[trimmed]
            ?: diseases.find { it.label.equals(clean, ignoreCase = true) }
            ?: diseases.find { it.label.replace("_", "").equals(clean.replace("_", ""), ignoreCase = true) }
    }

    /**
     * Local keyword matching engine for voice / text descriptions when image classification is not used.
     * Searches both Hindi and English symptom terms, crop names, and disease indicators.
     */
    fun matchSymptoms(query: String, lang: String = "en"): List<Pair<CropDiseaseInfo, Float>> {
        val cleanQuery = query.lowercase().trim()
        if (cleanQuery.isEmpty()) return emptyList()

        val tokens = cleanQuery.split(Regex("[\\s,;:.!?-]+")).filter { it.length > 1 }

        val scored = diseases.map { disease ->
            var score = 0f

            val cropEn = disease.cropNameEn.lowercase()
            val cropHi = disease.cropNameHi.lowercase()
            val disEn = disease.diseaseNameEn.lowercase()
            val disHi = disease.diseaseNameHi.lowercase()
            val expEn = disease.explanationEn.lowercase()
            val expHi = disease.explanationHi.lowercase()

            val cropMatched = tokens.any { token ->
                cropEn.contains(token) || cropHi.contains(token)
            }
            if (cropMatched) {
                score += 35f
            }

            for (token in tokens) {
                if (disease.keywordsEn.any { it.contains(token) }) score += 20f
                if (disease.keywordsHi.any { it.contains(token) }) score += 20f
                if (disEn.contains(token)) score += 25f
                if (disHi.contains(token)) score += 25f
                if (expEn.contains(token)) score += 10f
                if (expHi.contains(token)) score += 10f
            }

            // Normalization
            val confidence = (score / 100f).coerceIn(0.35f, 0.96f)
            Pair(disease, confidence)
        }

        return scored
            .filter { it.second >= 0.40f }
            .sortedByDescending { it.second }
            .take(5)
    }
}
