package com.example.homework17.model

object MovieFilter {

    // Возвращает фильмы с рейтингом не ниже минимального, от большего рейтинга к меньшему.
    fun byMinRating(movies: List<Movie>, minRating: Double): List<Movie> {
        require(minRating in 0.0..10.0) { "Рейтинг должен быть от 0 до 10" }

        return movies
            .filter { it.rating >= minRating }
            .sortedByDescending { it.rating }
    }

    // Возвращает фильмы выбранного жанра без учёта регистра.
    fun byGenre(movies: List<Movie>, genre: String): List<Movie> {
        return movies.filter { it.genre.equals(genre, ignoreCase = true) }
    }
}