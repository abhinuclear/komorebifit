package com.assignment.komorebifit.viewmodel

import androidx.lifecycle.ViewModel
import com.assignment.komorebifit.data.DummyData
import com.assignment.komorebifit.data.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class MoviesUiState(
    val featuredMovie: Movie = DummyData.featuredMovie,
    val documentaries: List<Movie> = DummyData.documentaries,
    val newReleases: List<Movie> = DummyData.newReleases,
    val trending: List<Movie> = DummyData.trending,
    val recommended: List<Movie> = DummyData.recommended,
    val filmmakers: List<Movie> = DummyData.filmmakers,
    val musicians: List<Movie> = DummyData.musicians,
    val artist: List<Movie> = DummyData.artist,
    val podcasts: List<Movie> = DummyData.podcasts,
    val fromindia: List<Movie> = DummyData.fromindia,
    val fromgreece: List<Movie> = DummyData.fromgreece,
    val searchQuery: String = "",
    val isSearchActive: Boolean = false
)

data class DetailUiState(
    val movie: Movie? = null,
    val selectedTab: Int = 0,
    val trailers: List<com.assignment.komorebifit.data.model.Trailer> = DummyData.trailers,
    val isWishlisted: Boolean = false
)

class MoviesViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MoviesUiState())
    val uiState: StateFlow<MoviesUiState> = _uiState.asStateFlow()

    private val _detailState = MutableStateFlow(DetailUiState())
    val detailState: StateFlow<DetailUiState> = _detailState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }

    fun loadMovieDetail(movieId: Int) {
        val movie = DummyData.getMovieById(movieId) ?: DummyData.featuredMovie
        _detailState.value = _detailState.value.copy(movie = movie)
    }

    fun selectDetailTab(index: Int) {
        _detailState.value = _detailState.value.copy(selectedTab = index)
    }

    fun toggleWishlist() {
        _detailState.value = _detailState.value.copy(
            isWishlisted = !_detailState.value.isWishlisted
        )
    }
}