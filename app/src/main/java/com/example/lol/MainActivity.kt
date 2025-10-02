package com.example.lol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.example.lol.data.ChampionRepository
import com.example.lol.ui.components.ChampionItem
import com.example.lol.ui.theme.LolTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LolTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    ChampionList()
                }
            }
        }
    }
}

@Composable
fun ChampionList() {
    LazyColumn {
        items(ChampionRepository.champions) { champion ->
            ChampionItem(champion = champion)
        }
    }
}
