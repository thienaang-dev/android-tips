package com.example.tipsfor30days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tipsfor30days.model.Tip
import com.example.tipsfor30days.model.Tips
import com.example.tipsfor30days.ui.theme.Shapes
import com.example.tipsfor30days.ui.theme.Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Theme {
                App()
            }
        }
    }
}

@Composable
fun TopBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.displaySmall
        )
    }
}

@Composable
fun Card(tip: Tip, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        onClick = { expanded = !expanded },
        shape = Shapes.small,
        modifier = modifier.animateContentSize(),
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.day, tip.dayNumber),
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = stringResource(tip.titleRes),
                style = MaterialTheme.typography.titleLarge
            )

            Image(
                painter = painterResource(tip.imageRes),
                contentDescription = stringResource(tip.titleRes)
            )

            if (expanded) {
                Text(text = stringResource(tip.contentRes))
            }
        }
    }
}

@Composable
fun App(modifier: Modifier = Modifier) {
    Scaffold(topBar = { TopBar() }) { padding ->
        LazyColumn(modifier = modifier.padding(padding)) {
            items(Tips) { tip ->
                Card(tip = tip, modifier = modifier.padding(8.dp))
            }
        }
    }
}

@Preview
@Composable
fun AppPreview() {
    Theme {
        App()
    }
}
