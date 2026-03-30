import java.util.Random;
class RandomDotaHeroAndColor {
    public static void main(String[] args) {
        // Массив всех героев Dota 2 (актуально на 2025 год).
        String[] heroes = {
                "Anti-Mage", "Axe", "Bane", "Bloodseeker", "Crystal Maiden", "Drow Ranger", "Earthshaker",
                "Juggernaut", "Mirana", "Morphling", "Shadow Fiend", "Phantom Lancer", "Puck", "Pudge",
                "Razor", "Sand King", "Storm Spirit", "Sven", "Tiny", "Vengeful Spirit", "Windranger",
                "Zeus", "Kunkka", "Lina", "Lion", "Shadow Shaman", "Slardar", "Tidehunter", "Witch Doctor",
                "Lich", "Riki", "Enigma", "Tinker", "Sniper", "Necrophos", "Warlock", "Beastmaster",
                "Queen of Pain", "Venomancer", "Faceless Void", "Wraith King", "Death Prophet", "Phantom Assassin",
                "Pugna", "Templar Assassin", "Viper", "Luna", "Dragon Knight", "Dazzle", "Clockwerk",
                "Leshrac", "Nature's Prophet", "Lifestealer", "Dark Seer", "Clinkz", "Omniknight", "Enchantress",
                "Huskar", "Night Stalker", "Broodmother", "Bounty Hunter", "Weaver", "Jakiro", "Batrider",
                "Chen", "Spectre", "Ancient Apparition", "Doom", "Ursa", "Spirit Breaker", "Gyrocopter",
                "Alchemist", "Invoker", "Silencer", "Outworld Destroyer", "Lycan", "Brewmaster", "Shadow Demon",
                "Lone Druid", "Chaos Knight", "Meepo", "Treant Protector", "Ogre Magi", "Undying", "Rubick",
                "Disruptor", "Nyx Assassin", "Naga Siren", "Keeper of the Light", "Io", "Visage", "Slark",
                "Medusa", "Troll Warlord", "Centaur Warrunner", "Magnus", "Timbersaw", "Bristleback",
                "Tusk", "Skywrath Mage", "Abaddon", "Elder Titan", "Legion Commander", "Techies", "Ember Spirit",
                "Earth Spirit", "Underlord", "Terrorblade", "Phoenix", "Oracle", "Winter Wyvern", "Arc Warden",
                "Monkey King", "Dark Willow", "Pangolier", "Grimstroke", "Hoodwink", "Void Spirit", "Snapfire",
                "Mars", "Dawnbreaker", "Marci", "Primal Beast", "Muerta"
        };

        // Массив чистых цветов радуги (без оттенков)
        String[] rainbowColors = {
                "Красный", "Оранжевый", "Жёлтый", "Зелёный", "Голубой", "Синий", "Фиолетовый"
        };

        // Генератор случайных чисел
        Random random = new Random();

        // Выбор случайного героя и случайного цвета
        int heroIndex = random.nextInt(heroes.length);
        int colorIndex = random.nextInt(rainbowColors.length);

        String selectedHero = heroes[heroIndex];
        String selectedColor = rainbowColors[colorIndex];

        // Вывод результата
        System.out.println("Случайный герой Dota 2: " + selectedHero);
        System.out.println("Случайный цвет радуги: " + selectedColor);
    }
}