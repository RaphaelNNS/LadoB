package com.example.ladob.ui.screens

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ladob.model.Song
import com.example.ladob.ui.theme.LadoBTheme
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.foundation.lazy.items

val supabase = createSupabaseClient(
    supabaseUrl = "a",
    supabaseKey = "b"
) {
    install(Postgrest)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LadoBTheme {
                Log.i("raffa", "start")

                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    InstrumentsList()
                }
            }
        }
    }
}

@Composable
fun InstrumentsList() {
    Log.i("raffa","start intrument list method")

    var songs by remember { mutableStateOf<List<Song>>(listOf()) }
    LaunchedEffect(Unit) {
        Log.i("raffa","start lauch")

        withContext(Dispatchers.IO) {
            Log.i("raffa","start context")

            var response = supabase.from("song")
                .select()
            Log.i("raffa",response.data.toString())
            var songs = response.decodeList<Song>()
            Log.i("raffa",songs.toString())

        }
    }
    LazyColumn {
        items(
            songs,
            key = { song ->  song.id},
        ) { song ->
            Log.i("raffa",song.toString())
            Text(
                song.toString(),
                modifier = Modifier.padding(8.dp),
            )
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LadoBTheme {
        Greeting("Android")
    }
}