package com.class2evs.engine

import com.class2evs.domain.model.EvsCategory
import com.class2evs.domain.model.EvsLesson

object EvsLessonBank {

    val all: List<EvsLesson> = listOf(
        lesson(
            id = 1,
            title = "Neighbourhood",
            category = EvsCategory.COMMUNITY,
            emoji = "🏘️",
            stickerReward = "🏡",
            storyLines = listOf(
                "A neighbourhood is the area around our home.",
                "Riya's neighbourhood has houses, shops, a park, and a school.",
                "Neighbours live nearby and help each other.",
                "There is a post office, hospital, and bus stop nearby.",
                "Knowing our neighbourhood helps us find places safely."
            ),
            quizQuestion = "What is a neighbourhood?",
            options = listOf("The area around our home", "Only a school", "A faraway forest", "The sky"),
            correctIndex = 0
        ),
        lesson(
            id = 2,
            title = "Types of Houses",
            category = EvsCategory.FAMILY,
            emoji = "🏠",
            stickerReward = "🛖",
            storyLines = listOf(
                "People live in different types of houses.",
                "Some live in flats in tall buildings in cities.",
                "Villagers live in huts, cottages, or brick houses.",
                "Houses on hills may be made of wood and stone.",
                "Every house keeps families safe and comfortable."
            ),
            quizQuestion = "Where do many city people live?",
            options = listOf("Flats in buildings", "Only in tents", "In trees", "Under water"),
            correctIndex = 0
        ),
        lesson(
            id = 3,
            title = "Early Humans",
            category = EvsCategory.COMMUNITY,
            emoji = "🪨",
            stickerReward = "🔥",
            storyLines = listOf(
                "Long ago, early humans lived in caves and forests.",
                "They hunted animals and gathered fruits for food.",
                "They discovered fire to cook food and stay warm.",
                "They made tools from stones and sticks.",
                "Early humans learned slowly and passed knowledge to others."
            ),
            quizQuestion = "Where did early humans first live?",
            options = listOf("Caves and forests", "Flats in cities", "Space stations", "Ships only"),
            correctIndex = 0
        ),
        lesson(
            id = 4,
            title = "Growing Plants",
            category = EvsCategory.NATURE,
            emoji = "🌱",
            stickerReward = "🌻",
            storyLines = listOf(
                "A seed grows into a plant with soil, water, and sunlight.",
                "Riya plants a seed in a pot and waters it daily.",
                "First a small root grows, then a stem and leaves appear.",
                "Flowers and fruits come when the plant is fully grown.",
                "Patience and care help plants grow healthy."
            ),
            quizQuestion = "What does a seed need to grow?",
            options = listOf("Soil, water, and sunlight", "Only darkness", "Ice and snow", "Nothing at all"),
            correctIndex = 0
        ),
        lesson(
            id = 5,
            title = "Animals and Young",
            category = EvsCategory.NATURE,
            emoji = "🐣",
            stickerReward = "🐥",
            storyLines = listOf(
                "Baby animals are called by special names.",
                "A baby dog is a puppy and a baby cat is a kitten.",
                "A baby cow is a calf and a baby hen is a chick.",
                "Mother animals feed and protect their young.",
                "Young animals grow bigger with time and care."
            ),
            quizQuestion = "What is a baby dog called?",
            options = listOf("Puppy", "Calf", "Kitten", "Chick"),
            correctIndex = 0
        ),
        lesson(
            id = 6,
            title = "Birds",
            category = EvsCategory.NATURE,
            emoji = "🐦",
            stickerReward = "🪶",
            storyLines = listOf(
                "Birds have feathers, wings, and a beak.",
                "Most birds can fly high in the sky.",
                "They build nests in trees to lay eggs.",
                "Sparrows, crows, parrots, and eagles are common birds.",
                "Birds eat seeds, insects, or fish depending on the type."
            ),
            quizQuestion = "What do birds use to fly?",
            options = listOf("Wings", "Fins", "Legs only", "Tails only"),
            correctIndex = 0
        ),
        lesson(
            id = 7,
            title = "Water Uses",
            category = EvsCategory.NATURE,
            emoji = "💧",
            stickerReward = "🚿",
            storyLines = listOf(
                "We use water for drinking, bathing, and washing clothes.",
                "Farmers use water to grow crops in fields.",
                "Water is used in cooking, cleaning, and factories.",
                "Fish and other animals live in rivers and lakes.",
                "We must save water because it is precious."
            ),
            quizQuestion = "Why do farmers need water?",
            options = listOf("To grow crops", "Only to swim", "To waste it", "They do not need water"),
            correctIndex = 0
        ),
        lesson(
            id = 8,
            title = "Rain",
            category = EvsCategory.NATURE,
            emoji = "🌧️",
            stickerReward = "☔",
            storyLines = listOf(
                "Rain falls from clouds when water vapour cools down.",
                "Rain fills rivers, lakes, and ponds with water.",
                "Plants and crops grow well during the rainy season.",
                "We use umbrellas and raincoats when it rains.",
                "Rain is important but too much rain can cause floods."
            ),
            quizQuestion = "Where does rain come from?",
            options = listOf("Clouds", "The ground", "Rocks", "Fire"),
            correctIndex = 0
        ),
        lesson(
            id = 9,
            title = "Day/Night",
            category = EvsCategory.NATURE,
            emoji = "🌓",
            stickerReward = "🌙",
            storyLines = listOf(
                "The Earth spins and this causes day and night.",
                "When our part faces the Sun, it is daytime.",
                "When our part turns away from the Sun, it is night.",
                "We work and play during the day and sleep at night.",
                "Day and night happen every 24 hours."
            ),
            quizQuestion = "What causes day and night?",
            options = listOf("Earth spinning", "Moon eating the Sun", "Clouds only", "Rain"),
            correctIndex = 0
        ),
        lesson(
            id = 10,
            title = "Moon/Sun",
            category = EvsCategory.NATURE,
            emoji = "☀️",
            stickerReward = "🌕",
            storyLines = listOf(
                "The Sun gives us light and heat during the day.",
                "The Moon shines at night and changes shape sometimes.",
                "The Sun is a star and is very far from Earth.",
                "The Moon has no light of its own; it reflects sunlight.",
                "Never look directly at the bright Sun; it can hurt eyes."
            ),
            quizQuestion = "Which gives us light and heat during the day?",
            options = listOf("The Sun", "The Moon", "Stars only", "Clouds"),
            correctIndex = 0
        ),
        lesson(
            id = 11,
            title = "Festivals",
            category = EvsCategory.FAMILY,
            emoji = "🪔",
            stickerReward = "🎉",
            storyLines = listOf(
                "Festivals are happy times when families celebrate together.",
                "Diwali is the festival of lights with lamps and sweets.",
                "Holi is the festival of colours when people play with colours.",
                "Eid, Christmas, and Pongal are also celebrated in India.",
                "Festivals bring joy, sharing, and love among people."
            ),
            quizQuestion = "Which festival is called the festival of lights?",
            options = listOf("Diwali", "Holi", "Rainy day", "Sports day"),
            correctIndex = 0
        ),
        lesson(
            id = 12,
            title = "India Our Country",
            category = EvsCategory.COMMUNITY,
            emoji = "🇮🇳",
            stickerReward = "🏛️",
            storyLines = listOf(
                "India is our country with many states and languages.",
                "Our national flag has saffron, white, green, and a blue wheel.",
                "The national anthem is Jana Gana Mana.",
                "India has mountains, rivers, deserts, and beaches.",
                "We are proud to be Indians and respect our country."
            ),
            quizQuestion = "What are the colours on India's flag?",
            options = listOf("Saffron, white, and green", "Only red", "Only blue", "Black and yellow"),
            correctIndex = 0
        ),
        lesson(
            id = 13,
            title = "Means of Transport",
            category = EvsCategory.COMMUNITY,
            emoji = "🚌",
            stickerReward = "🚂",
            storyLines = listOf(
                "Transport helps us travel from one place to another.",
                "Buses, cars, and auto-rickshaws run on roads.",
                "Trains run on railway tracks across the country.",
                "Aeroplanes fly in the sky for long distances.",
                "Boats and ships travel on water in rivers and seas."
            ),
            quizQuestion = "Which transport runs on railway tracks?",
            options = listOf("Train", "Bus", "Bicycle", "Aeroplane"),
            correctIndex = 0
        ),
        lesson(
            id = 14,
            title = "Communication",
            category = EvsCategory.COMMUNITY,
            emoji = "📱",
            stickerReward = "✉️",
            storyLines = listOf(
                "Communication means sharing news and messages with others.",
                "We talk face to face, call on phone, or send messages.",
                "Letters and postcards are sent through the post office.",
                "Television and radio share news with many people.",
                "Good communication helps us stay connected with family and friends."
            ),
            quizQuestion = "How can we send a letter to someone far away?",
            options = listOf("Through the post office", "By throwing it in air", "By burying it", "We cannot send letters"),
            correctIndex = 0
        ),
        lesson(
            id = 15,
            title = "The Earth",
            category = EvsCategory.NATURE,
            emoji = "🌍",
            stickerReward = "♻️",
            storyLines = listOf(
                "Earth is our home planet with land, water, and air.",
                "About two-thirds of Earth is covered with water.",
                "We should keep rivers, parks, and streets clean.",
                "Planting trees helps birds and gives us fresh air.",
                "When we care for Earth, it stays beautiful for everyone."
            ),
            quizQuestion = "How can you help keep Earth clean?",
            options = listOf("Use dustbins and plant trees", "Throw trash anywhere", "Waste water", "Break plants"),
            correctIndex = 0
        )
    )

    fun byId(id: Int): EvsLesson = all.first { it.id == id }

    fun byIndex(index: Int): EvsLesson = all[index.coerceIn(0, all.lastIndex)]

    private fun lesson(
        id: Int,
        title: String,
        category: EvsCategory,
        emoji: String,
        stickerReward: String,
        storyLines: List<String>,
        quizQuestion: String,
        options: List<String>,
        correctIndex: Int
    ): EvsLesson = EvsLesson(
        id = id,
        title = title,
        category = category,
        storyLines = storyLines,
        emoji = emoji,
        quizQuestion = quizQuestion,
        quizOptions = options,
        quizCorrectIndex = correctIndex,
        stickerReward = stickerReward
    )
}
