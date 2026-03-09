package com.example.quadrants

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quadrants.ui.theme.QuadrantsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuadrantsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    QuadrantsScreen()
                }
            }
        }
    }
}

@Composable
fun QuadrantsScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {

        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            Quadrant(
                title = stringResource(R.string.england),
                flagImage = R.drawable.england_flag,
                backgroundColour = colorResource(R.color.quadrant_1_bg),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )

            Quadrant(
                title = stringResource(R.string.scotland),
                flagImage = R.drawable.scotland_flag,
                backgroundColour = colorResource(R.color.quadrant_2_bg),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
        }

        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            Quadrant(
                title = stringResource(R.string.wales),
                flagImage = R.drawable.wales_flag,
                backgroundColour = colorResource(R.color.quadrant_3_bg),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )

            Quadrant(
                title = stringResource(R.string.n_ireland),
                flagImage = R.drawable.n_ireland_flag,
                backgroundColour = colorResource(R.color.quadrant_4_bg),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
        }
    }
}

@Composable
fun Quadrant(
    title: String,
    flagImage: Int,
    backgroundColour: Color,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .background(backgroundColour)
            .padding(16.dp)
    ) {

        Image(
            painter = painterResource(id = flagImage),
            contentDescription = title,
            modifier = Modifier
                .size(140.dp)
                .padding(bottom = 16.dp)
        )

        Text(
            text = title,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun QuadrantsPreview() {
    QuadrantsTheme {
        QuadrantsScreen()
    }
}