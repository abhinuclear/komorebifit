package com.assignment.komorebifit.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.assignment.komorebifit.data.model.Movie
import com.assignment.komorebifit.ui.components.MovieCard
import com.assignment.komorebifit.ui.components.SearchBar
import com.assignment.komorebifit.ui.components.SectionHeader
import com.assignment.komorebifit.ui.theme.BackgroundDark
import com.assignment.komorebifit.ui.theme.TextPrimary
import com.assignment.komorebifit.ui.theme.TextSecondary
import com.assignment.komorebifit.viewmodel.MoviesViewModel

@Composable
fun MoviesShowsScreen(
    viewModel: MoviesViewModel,
    onMovieClick: (Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            FeaturedHeroSection(
                movie = uiState.featuredMovie,
                searchQuery = uiState.searchQuery,
                onSearchChange = viewModel::onSearchQueryChange,
                onMoreDetails = { onMovieClick(uiState.featuredMovie.id) }
            )

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                SectionHeader(title = "Documentaries")
                MovieRow(movies = uiState.documentaries, onMovieClick = onMovieClick)
                Spacer(modifier = Modifier.height(8.dp))

                SectionHeader(title = "New Releases")
                MovieRow(movies = uiState.newReleases, onMovieClick = onMovieClick)
                Spacer(modifier = Modifier.height(8.dp))

                SectionHeader(title = "Trending Now")
                MovieRow(movies = uiState.trending, onMovieClick = onMovieClick)
                Spacer(modifier = Modifier.height(8.dp))

                SectionHeader(title = "Recommended")
                MovieRow(movies = uiState.recommended, onMovieClick = onMovieClick)
                Spacer(modifier = Modifier.height(8.dp))

                SectionHeader(title = "Film Makers")
                MovieRow(movies = uiState.filmmakers, onMovieClick = onMovieClick)
                Spacer(modifier = Modifier.height(8.dp))

                SectionHeader(title = "Musicians")
                MovieRow(movies = uiState.musicians, onMovieClick = onMovieClick)
                Spacer(modifier = Modifier.height(8.dp))

                SectionHeader(title = "Artist")
                MovieRow(movies = uiState.artist, onMovieClick = onMovieClick)
                Spacer(modifier = Modifier.height(8.dp))

                SectionHeader(title = "Podcasts")
                MovieRow(movies = uiState.podcasts, onMovieClick = onMovieClick)
                Spacer(modifier = Modifier.height(8.dp))

                SectionHeader(title = "From India")
                MovieRow(movies = uiState.fromindia, onMovieClick = onMovieClick)
                Spacer(modifier = Modifier.height(8.dp))

                SectionHeader(title = "From Greece")
                MovieRow(movies = uiState.fromgreece, onMovieClick = onMovieClick)
                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { /* TODO: show subscription screen */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE8B84B),
                        contentColor = Color(0xFF1A1200)
                    )
                ) {
                    Text(
                        text = "Subscribe to Unlock More",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun MovieRow(
    movies: List<Movie>,
    onMovieClick: (Int) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(end = 16.dp)
    ) {
        items(movies, key = { it.id }) { movie ->
            MovieCard(
                title = movie.title,
                imageRes = movie.imageRes,
                onClick = { onMovieClick(movie.id) }
            )
        }
    }
}

@Composable
fun FeaturedHeroSection(
    movie: Movie,
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onMoreDetails: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(580.dp)
    ) {
        if (movie.imageRes != 0) {
            Image(
                painter = painterResource(id = movie.imageRes),
                contentDescription = movie.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF2C1810),
                                Color(0xFF4A2820),
                                Color(0xFF3D2015),
                                Color(0xFF1A0A05)
                            )
                        )
                    )
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xCC000000), Color.Transparent)
                    )
                )
                .align(Alignment.TopCenter)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color(0xFF000000))
                    )
                )
                .align(Alignment.BottomCenter)
        )

        Column(modifier = Modifier.fillMaxSize()) {
            Spacer(modifier = Modifier.height(52.dp))
            SearchBar(
                query = searchQuery,
                onQueryChange = onSearchChange,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = movie.subtitle,
                    color = TextSecondary,
                    fontSize = 12.sp,
                    letterSpacing = 1.5.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = movie.title,
                    color = TextPrimary,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier
                        .clickable(onClick = onMoreDetails)
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "More Details",
                        tint = TextPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "More Details",
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}