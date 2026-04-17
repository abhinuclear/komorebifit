package com.assignment.komorebifit.data.model

data class Movie(
    val id: Int,
    val title: String,
    val subtitle: String = "",
    val year: String = "",
    val duration: String = "",
    val genre: String = "",
    val description: String = "",
    val imageRes: Int = 0,
    
    val isFeatured: Boolean = false,
    val rating: String = "",
    val category: String = ""
)




sealed class Screen(val route: String) {
    object MoviesShows : Screen("movies_shows")
    object Detail : Screen("detail/{movieId}") {
        fun createRoute(movieId: Int) = "detail/$movieId"
    }
}