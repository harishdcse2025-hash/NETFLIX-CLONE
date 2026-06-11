package com.example.netflix.data

data class Movie(
    val id: Int,
    val title: String,
    val imageUrl: String,
    val description: String = "",
    val category: String = "",
)

val sampleMovies = listOf(
    // Trending Now
    Movie(1, "The Witcher", "https://image.tmdb.org/t/p/w500/z66uT9N7Y7S3O3rS3S5G6F0Y8S2.jpg", "Geralt of Rivia, a mutated monster-hunter for hire...", "Trending Now"),
    Movie(2, "Stranger Things", "https://image.tmdb.org/t/p/w500/49Wf16U1P9HgSSTMFo2Y0Z6zsST.jpg", "When a young boy vanishes, a small town uncovers a mystery...", "Trending Now"),
    Movie(6, "Cobra Kai", "https://image.tmdb.org/t/p/w500/3U6e1E59S4x68kO9p1X9fC7Xm2P.jpg", "Decades after their 1984 All Valley Karate Tournament bout...", "Trending Now"),
    Movie(10, "The Umbrella Academy", "https://image.tmdb.org/t/p/w500/scZ597Z6o0WfX7v9S9W1Y5W1Y5W.jpg", "A disbanded group of superheroes reunite after their adoptive father dies...", "Trending Now"),
    
    // Popular on Netflix
    Movie(3, "Money Heist", "https://image.tmdb.org/t/p/w500/reEMJA1uzpG6S17997S9nB96o99.jpg", "To pull off the greatest heist in history, a mysterious man...", "Popular on Netflix"),
    Movie(4, "Lucifer", "https://image.tmdb.org/t/p/w500/ekZobS8isE6SqcNBjtPzlgfSZDp.jpg", "Bored and unhappy as the Lord of Hell, Lucifer Morningstar...", "Popular on Netflix"),
    Movie(11, "Dark", "https://image.tmdb.org/t/p/w500/apbrVmU8PsG9SghT9U7sq9Cc96H.jpg", "A family saga with a supernatural twist, set in a German town...", "Popular on Netflix"),
    Movie(12, "Peaky Blinders", "https://image.tmdb.org/t/p/w500/v9ST9_v_v_v.jpg", "A gangster family epic set in 1919 Birmingham, England...", "Popular on Netflix"),

    // Only on Netflix
    Movie(5, "The Crown", "https://images.unsplash.com/photo-1536440136628-849c177e76a1?w=500", "Follows the political rivalries and romance of Queen Elizabeth II's reign...", "Only on Netflix"),
    Movie(8, "Squid Game", "https://images.unsplash.com/photo-1626814026160-2237a95fc5a0?w=500", "Hundreds of cash-strapped players accept a strange invitation to compete in children's games.", "Only on Netflix"),
    Movie(9, "Wednesday", "https://images.unsplash.com/photo-1509248961158-e54f6934749c?w=500", "Smart, sarcastic and a little dead inside, Wednesday Addams investigates a murder spree.", "Only on Netflix"),
    Movie(13, "Bridgerton", "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=500", "Wealth, lust, and betrayal set against the backdrop of Regency-era England...", "Only on Netflix"),
)
