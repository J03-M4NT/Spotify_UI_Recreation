package com.example.spotify_ui.presentation.home

import android.R.attr.contentDescription
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.spotify_ui.ui.theme.Spotify_UITheme
import com.example.spotify_ui.R
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.Surface

// --------------------------------------------------------
// Data class for navigation items (opcional for good for organize)
data class NavItem(val label: String, val icon: ImageVector, val route: String)

val navItems = listOf(
    NavItem("Home", Icons.Filled.Home, "home"),
    NavItem("Search", Icons.Filled.Search, "search"),
    NavItem("Your Library", Icons.Filled.LibraryMusic, "Library")
)
// --------------------------------------------------------

// Data class for songs list
data class Song(
    val id: Int,
    val title: String,
    val artist: String,
    val imageUrl: String    // Using coil dependence for images
)

// Data Samples
val sampleSongs = listOf(
    Song(1, "Busy Woman", "Sabrina Carpenter", "https://picsum.photos/seed/busywoman/200"),
    Song(2, "Die With A Smile", "Lady Gaga, Bruno Mars", "https://picsum.photos/seed/diewithasmile/200"),
    Song(3, "GIMME A HUG", "Drake", "https://picsum.photos/seed/gimmeahug/200"),
    Song(4, "Khé?", "Rauw Alejandro, Romeo Santos", "https://picsum.photos/seed/khe/200"),
    Song(5, "Messy", "Lola Young", "https://picsum.photos/seed/messy/200")

    )


@OptIn(ExperimentalMaterial3Api::class) // Necesario para Scaffold y otros componentes de Material 3
@Composable
// Principal Menu
fun HomeScreen() {
    var currentRoute by remember { mutableStateOf("home") } // Para saber qué pestaña está seleccionada

    Scaffold(
        bottomBar = {
            NavigationBar { // NavigationBar es el nuevo nombre en Material 3
                navItems.forEach { navItem ->
                    NavigationBarItem(
                        icon = { Icon(navItem.icon, contentDescription = navItem.label) },
                        label = { Text(navItem.label) },selected = currentRoute == navItem.route,
                        onClick = { currentRoute = navItem.route }
                    )
                }
            }
        }
    ) { innerPadding ->
        // El contenido de la pantalla irá aquí, usando innerPadding
        // Por ahora, solo mostraremos la pestaña seleccionada

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {

            Box(modifier = Modifier.weight(1f)) {
                when (currentRoute) {
                    "home" -> HomeScreenContent()
                    "search" -> Text("Pantalla de Búsqueda (Search)", modifier = Modifier.align(Alignment.Center))
                    "library" -> Text("Pantalla de tu Biblioteca (Your Library)", modifier = Modifier.align(Alignment.Center))
                }
            }

            // DownPlayBar
            // We use the first song of the list
            BottomPlayerBar(song = sampleSongs.first())

        }

    }
}

// --------------------------------------------------------

@Composable
fun HomeScreenContent() {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),

    ){
        // Item 1 - Superior Section (Image, Title, etc)
        item{
            TopSection()
        }


        // Item 2 (Placeholder) - Song's List Title
        item {
            Text(
                text = "Canciones Populares",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 24.dp)
            )
        }


        // Song List here (using LazyColumn or items())
        items(sampleSongs) { song ->
            SongListItem(song = song)

        }


        // Old Song List Placeholder
        /*

        // Placeholder.
        items(5) { index ->
            Text(
                "Expresso ${index + 1}",    // god i love coffee and that coffee girl aaaaah
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            //--------------
        // Works good but repeats texts many times
            /*
            // Test:
            Text(
                "Expresso", modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            Text(
                "Manchild", modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            Text(
                "Haunted", modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            Text(
                "El Merengue", modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            Text(
                "High", modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            */

            //--------------

        */

        // Alternative to show the scrollbar in the right side:
        /*
        NOTES:
        If we want the scrollbar to the right, by default is not necessary
        because Jetpack compose is already working with an invisible scrollbar,
        but if we want to show the scrollbar we make this change:

        At the beginning:

        @Composable
        fun HomeScreenContent(){
            val listState = rememberLazyListState()

            // We put a box for show the scrollbar with the songs:
            Box(modifier = Modifier.fillMaxSize()){
                LazyColumn( ... ){ ... }  // The rest of the code

                VerticalScrollbar(
                    modifier = Modifier.align(Alignment.CenterEnd).fillMaxHeight(),
                    adapter = rememberScrollbarAdapter(scrollState = listState)
                )
            }
        }

        */

    }

}

// --------------------------------------------------------

@Composable
fun TopSection() {
    // The big image bro

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ------------------------------------------------

        // Cover Image
        Image(
            painter = painterResource(id = R.drawable.placeholder_playlist_art),
            contentDescription = "Portada de la Playlist",
            contentScale = ContentScale.Crop, // Para que la imagen llene el espacio asignado
            modifier = Modifier
                .size(280.dp) // Tamaño de la imagen
                .padding(top = 32.dp, bottom = 16.dp)
        )

        // Playlist Title
        Text(
            text = "Today's Top Hits",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        // Description or Creator
        Text(
            text = "La Música Top del momento. Por Spotify.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,     // Soft Gray Color
            //modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 16.dp)

            // An Alternative for modifier:
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(top = 4.dp, bottom = 16.dp)

        )

        // Action Icons
        ActionButtonsRow()

        // ------------------------------------------------
    }

}

// --------------------------------------------------------

@Composable
fun ActionButtonsRow() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        //----------------------------------
        // Left Icons (Like, Download, More)
        Row(verticalAlignment = Alignment.CenterVertically){
            IconButton(onClick = {/*  TODO: Like Button Logic Here*/}) {
                Icon(
                    imageVector = Icons.Filled.FavoriteBorder,
                    contentDescription = "Me Gusta",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = {/*  TODO: Download Button Logic Here*/}) {
                Icon(
                    imageVector = Icons.Filled.ArrowDownward,
                    contentDescription = "Descargar",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = {/*  TODO: More Options Button Logic Here*/}) {
                Icon(
                    imageVector = Icons.Filled.MoreVert,
                    contentDescription = "Más opciones",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        //----------------------------------
        //----------------------------------
        // Play Button to the right
        FloatingActionButton(
            onClick = {/*  TODO: Play Button Logic Here*/},
            containerColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(56.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.PlayArrow,
                contentDescription = "Reproducir",
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }

        //----------------------------------
        //----------------------------------

    }

}

// --------------------------------------------------------

@Composable
fun SongListItem(song: Song){

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable{/*  TODO: Song reproduction Logic here*/},
        verticalAlignment = Alignment.CenterVertically
    ) {

        //--------------------------------

        // Album/Song Image
        AsyncImage(
            model = song.imageUrl,
            contentDescription = "Portada de ${song.title}",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(4.dp))  // Image with rounded corners
        )

        //--------------------------------

        // Title and Artist Column
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ){
            Text(
                text = song.title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                maxLines = 1,    // Prevent the text from taking up multiple lines
                overflow = TextOverflow.Ellipsis  // Write "..." if text is large
            )

            //--------------

            Text(
                text = song.artist,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,  // Softer color
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

        }

        //--------------------------------

        //More Options Icon
        IconButton(onClick = {  /* TODO: Show menu logic here */  }) {
            Icon(
                imageVector = Icons.Filled.MoreVert,
                contentDescription = "Más opciones para ${song.title}",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        //--------------------------------

    }

}

// --------------------------------------------------------

@Composable
fun BottomPlayerBar(song: Song) {

    Surface(
        // We give it a lift (Elevation) so that it appears to be "floating" above the content.
        shadowElevation = 8.dp,
        // We use onSurface, which in our dark theme is a gray slightly lighter than the background.
        color = MaterialTheme.colorScheme.surface,
        modifier = Modifier.fillMaxWidth()
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ){

            // Left Section: Image and Texts
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ){
                AsyncImage(
                    model = song.imageUrl,
                    contentDescription = "Portada de ${song.title}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(4.dp))
                )

                //----------------------------------

                Column(
                    modifier = Modifier.padding(horizontal = 8.dp)
                ){
                    Text(
                        text = song.title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Text(
                        text = song.artist,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                }

                //----------------------------------

            }


            // Right Section: Control Buttons
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { /* TODO: Device Logic here */ }) {
                    Icon(
                        imageVector = Icons.Default.Devices,  // Devices Icon
                        contentDescription = "Dispositivos",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                //--------------------
                IconButton(onClick = { /* TODO: Play/Pause Logice here */ }) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,  // Big icon play
                        contentDescription = "Reproducir",
                        modifier = Modifier.size(36.dp),
                        tint = MaterialTheme.colorScheme.onSurface // White/Main Color of text

                    )
                }
                //--------------------

            }

        }
    }
}

// --------------------------------------------------------

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Spotify_UITheme {
        HomeScreen()
    }
}
