package com.assignment.komorebifit.data

import com.assignment.komorebifit.R
import com.assignment.komorebifit.data.model.Movie
import com.assignment.komorebifit.data.model.Trailer

object DummyData {

    val featuredMovie = Movie(
        id = 0,
        title = "IRFAN KHAN",
        subtitle = "THE CREATIVE NETWORK ORIGINALS",
        year = "2024",
        duration = "2h 35m",
        genre = "Documentary, Biopic",
        description = "Irfan Khan was an Indian actor who worked in Indian cinema as well as British and American films. Widely regarded as one of the finest actors in world cinema, Khan's career spanned over 30 years and earned him numerous accolades, including a National Film Award, an Asian Film Award, and six Filmfare Awards.",
        isFeatured = true,
        category = "featured",
        imageRes = R.drawable.irfankhan
    )

    val documentaries = listOf(
        Movie(id = 1, title = "ICELAND", imageRes = R.drawable.iceland),
        Movie(id = 2, title = "UKRAINE", imageRes = R.drawable.ukraine),
        Movie(id = 3, title = "ICELAND II", imageRes = R.drawable.iceland),
        Movie(id = 4, title = "PATAN", imageRes = R.drawable.pathan),
        Movie(id = 5, title = "Anymna", imageRes = R.drawable.antman),
    )

    val newReleases = listOf(
        Movie(id = 6, title = "FARHAN AKHTAR", imageRes = R.drawable.farhan),
        Movie(id = 7, title = "HANS ZIMMER", imageRes = R.drawable.hanszimmer),
        Movie(id = 8, title = "MARC QUINN", imageRes = R.drawable.marcquinn),
        Movie(id = 9, title = "AR RAHMAN", imageRes = R.drawable.arrahmna),
        Movie(id = 10, title = "AR RAHMAN ALT", imageRes = R.drawable.antman), // was duplicate id=9
    )

    val trending = listOf(
        Movie(id = 11, title = "AR RAHMAN", imageRes = R.drawable.arrahmna),
        Movie(id = 12, title = "LEONARDO", imageRes = R.drawable.leonardo),
        Movie(id = 13, title = "NOLAN", imageRes = R.drawable.nolan),
        Movie(id = 14, title = "FARHAN AKHTAR", imageRes = R.drawable.farhan),
        Movie(id = 15, title = "Anymna", imageRes = R.drawable.antman),
    )

    val recommended = listOf(
        Movie(id = 16, title = "TESTSO SISTERS", imageRes = R.drawable.tetsosister),
        Movie(id = 17, title = "ZAKIR HUSSAIN", imageRes = R.drawable.zakir),
        Movie(id = 18, title = "ANURAG KASHYAP", imageRes = R.drawable.anuragkashyap),
        Movie(id = 19, title = "AR RAHMAN", imageRes = R.drawable.arrahmna),
        Movie(id = 20, title = "Anymna", imageRes = R.drawable.antman),
    )

    val filmmakers = listOf(
        Movie(id = 21, title = "NOLAN", imageRes = R.drawable.nolan),
        Movie(id = 22, title = "QUENTIN TARANTINO", imageRes = R.drawable.quentin),
        Movie(id = 23, title = "TESTO SISTERS", imageRes = R.drawable.tetsosister),
        Movie(id = 24, title = "Anymna", imageRes = R.drawable.antman),
    )

    val musicians = listOf(
        Movie(id = 25, title = "BJORK", imageRes = R.drawable.bjork),
        Movie(id = 26, title = "JOHN MAYER", imageRes = R.drawable.johnmayer),
        Movie(id = 27, title = "JESSIE REYEZ", imageRes = R.drawable.jessie),
        Movie(id = 28, title = "ZAKIR HUSSAIN", imageRes = R.drawable.zakir),
        Movie(id = 29, title = "Anymna", imageRes = R.drawable.antman),
    )

    val artist = listOf(
        Movie(id = 30, title = "CAI GUO-QIANG", imageRes = R.drawable.caiguo),
        Movie(id = 31, title = "MARC QUINN", imageRes = R.drawable.marcquinn),
        Movie(id = 32, title = "MARINA ABRAMOVIC", imageRes = R.drawable.marina),
        Movie(id = 33, title = "JESSIE REYEZ", imageRes = R.drawable.jessie),
        Movie(id = 34, title = "Anymna", imageRes = R.drawable.antman),
    )

    val podcasts = listOf(
        Movie(id = 35, title = "RADHIKA APTE", imageRes = R.drawable.radhika),
        Movie(id = 36, title = "TARUN KHIWAL", imageRes = R.drawable.tarun),
        Movie(id = 37, title = "VIR DAS", imageRes = R.drawable.virdas),
        Movie(id = 38, title = "CAI GUO-QIANG", imageRes = R.drawable.caiguo),
        Movie(id = 39, title = "Anymna", imageRes = R.drawable.antman),
    )

    val fromindia = listOf(
        Movie(id = 40, title = "DIBAKAR BANERJEE", imageRes = R.drawable.dibakar),
        Movie(id = 41, title = "MANISH ARORA", imageRes = R.drawable.manish),
        Movie(id = 42, title = "NAWAZUDDIN SIDDIQUI", imageRes = R.drawable.nawaz),
        Movie(id = 43, title = "ANURAG KASHYAP", imageRes = R.drawable.anuragkashyap),
        Movie(id = 44, title = "Anymna", imageRes = R.drawable.antman),
    )

    val fromgreece = listOf(
        Movie(id = 45, title = "MARINA SATTI", imageRes = R.drawable.marina),
        Movie(id = 46, title = "W.O.W", imageRes = R.drawable.wow),
        Movie(id = 47, title = "DALE CHIHULY", imageRes = R.drawable.dalechihuly),
        Movie(id = 48, title = "MARINA ABRAMOVIC", imageRes = R.drawable.marina),
        Movie(id = 49, title = "Anymna", imageRes = R.drawable.antman),
    )

    val trailers = listOf(
        Trailer(id = 1, title = "Trailer : The Vanishing of Will Byers", duration = "2 min 13sec"),
        Trailer(id = 2, title = "Trailer : The Vanishing of Will Byers", duration = "2 min 13sec"),
        Trailer(id = 3, title = "Behind the Scenes: Irrfan Khan", duration = "5 min 30sec"),
    )

    fun getAllMovies(): List<Movie> =
        listOf(featuredMovie) + documentaries + newReleases + trending +
                recommended + filmmakers + musicians + artist + podcasts + fromindia + fromgreece

    fun getMovieById(id: Int): Movie? = getAllMovies().find { it.id == id }
}