package com.assignment.komorebifit.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.assignment.komorebifit.ui.components.BadgeChip
import com.assignment.komorebifit.ui.components.CustomTab
import com.assignment.komorebifit.ui.components.TrailerCard
import com.assignment.komorebifit.ui.theme.BackgroundDark
import com.assignment.komorebifit.ui.theme.TextPrimary
import com.assignment.komorebifit.ui.theme.TextSecondary
import com.assignment.komorebifit.viewmodel.MoviesViewModel

@Composable
fun DetailScreen(
    movieId: Int,
    viewModel: MoviesViewModel,
    onBack: () -> Unit
) {
    val detailState by viewModel.detailState.collectAsState()

    LaunchedEffect(movieId) {
        viewModel.loadMovieDetail(movieId)
    }

    val movie = detailState.movie ?: return

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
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
                                        Color(0xFF3D2015)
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
                                colors = listOf(Color.Transparent, BackgroundDark)
                            )
                        )
                        .align(Alignment.BottomCenter)
                )

                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .size(36.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color(0x88000000))
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = TextPrimary
                    )
                }

                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xAAFFFFFF))
                        .align(Alignment.Center)
                        .clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Play",
                        tint = BackgroundDark,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "THE CREATIVE NETWORK ORIGINALS",
                            color = TextSecondary,
                            fontSize = 11.sp,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${movie.year} • ${movie.duration}",
                            color = TextSecondary,
                            fontSize = 13.sp
                        )
                        Text(
                            text = movie.genre,
                            color = TextSecondary,
                            fontSize = 13.sp
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ActionIconButton(icon = Icons.Default.Download, description = "Download")
                        ActionIconButton(icon = Icons.Default.Share, description = "Share")
                        ActionIconButton(
                            icon = if (detailState.isWishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            description = "Wishlist",
                            tint = if (detailState.isWishlisted) Color.Red else TextPrimary,
                            onClick = viewModel::toggleWishlist
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    BadgeChip(text = "4K")
                    BadgeChip(text = "DOLBY DIGITAL")
                    BadgeChip(text = "IMDb")
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = movie.description,
                    color = TextSecondary,
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CustomTab(
                        title = "Trailers & More",
                        selected = detailState.selectedTab == 0,
                        onClick = { viewModel.selectDetailTab(0) },
                        modifier = Modifier.weight(1f)
                    )
                    CustomTab(
                        title = "Artist",
                        selected = detailState.selectedTab == 1,
                        onClick = { viewModel.selectDetailTab(1) },
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                when (detailState.selectedTab) {
                    0 -> {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            detailState.trailers.forEach { trailer ->
                                TrailerCard(
                                    title = trailer.title,
                                    duration = trailer.duration,
                                    onClick = {}
                                )
                            }
                        }
                    }
                    1 -> {
                        Column {
                            Text(
                                text = "About the Artist",
                                color = TextPrimary,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = movie.description,
                                color = TextSecondary,
                                fontSize = 13.sp,
                                lineHeight = 20.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun ActionIconButton(
    icon: ImageVector,
    description: String,
    tint: Color = TextPrimary,
    onClick: () -> Unit = {}
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier.size(36.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            tint = tint,
            modifier = Modifier.size(22.dp)
        )
    }
}