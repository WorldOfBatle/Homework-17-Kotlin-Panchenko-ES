package com.example.homework17.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MovieFilterTest {

    private val movies = listOf(
        Movie(1, "Фильм А", 2010, 7.5, "Драма"),
        Movie(2, "Фильм Б", 2015, 8.9, "Фантастика"),
        Movie(3, "Фильм В", 2020, 6.1, "Драма")
    )

    @Test
    fun byMinRating_returnsSortedMoviesAboveThreshold() {
        val result = MovieFilter.byMinRating(movies, 7.0)

        assertEquals(listOf("Фильм Б", "Фильм А"), result.map { it.title })
    }

    @Test
    fun byMinRating_returnsEmptyListWhenNothingMatches() {
        val result = MovieFilter.byMinRating(movies, 9.5)

        assertTrue(result.isEmpty())
    }

    @Test(expected = IllegalArgumentException::class)
    fun byMinRating_throwsOnInvalidRating() {
        MovieFilter.byMinRating(movies, 11.0)
    }

    @Test
    fun byGenre_ignoresCase() {
        val result = MovieFilter.byGenre(movies, "драма")

        assertEquals(2, result.size)
    }
}