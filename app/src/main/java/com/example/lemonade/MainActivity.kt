package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                LemonApp()
            }
        }
    }
}

@Composable
fun LemonApp() {
    // Current step the app is displaying
    var currentStep by remember { mutableStateOf(1) }

    // A surface container using the 'background' color from the theme
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        when (currentStep) {
            1 -> {
                LemonTextAndImage(
                    textResource = R.string.msg_tap_tree,
                    imageResource = R.drawable.lemon_tree,
                    contentDescription = R.string.lemon_tree_content_description,
                    onClick = {
                        currentStep = 2
                    }
                )
            }
            2 -> {
                LemonTextAndImage(
                    textResource = R.string.msg_tap_lemon,
                    imageResource = R.drawable.lemon_squeeze,
                    contentDescription = R.string.lemon_content_description,
                    onClick = {
                        currentStep = 3
                    }
                )
            }
            3 -> {
                LemonTextAndImage(
                    textResource = R.string.msg_tap_to_drink,
                    imageResource = R.drawable.lemon_drink,
                    contentDescription = R.string.glass_of_lemonade_content_description,
                    onClick = {
                        currentStep = 4
                    }
                )
            }
            4 -> {
                LemonTextAndImage(
                    textResource = R.string.msg_tap_empty_glass,
                    imageResource = R.drawable.lemon_restart,
                    contentDescription = R.string.empty_glass_content_description,
                    onClick = {
                        currentStep = 1
                    }
                )
            }
        }
    }

}

@Composable
fun LemonTextAndImage(
        textResource: Int,
        imageResource: Int,
        contentDescription: Int,
        onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Text(text = stringResource(textResource))
        Spacer(modifier = Modifier.height(32.dp))
        Image(
            painter = painterResource(imageResource),
            contentDescription = stringResource(contentDescription),
            modifier = Modifier
                .wrapContentSize()
                .clickable {
                    onClick()
                }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    LemonadeTheme {
        LemonApp()
    }
}