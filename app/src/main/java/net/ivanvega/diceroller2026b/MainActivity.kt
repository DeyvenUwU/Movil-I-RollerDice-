package net.ivanvega.diceroller2026b

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.ivanvega.diceroller2026b.ui.theme.DiceRoller2026BTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceRoller2026BTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DiceRollerApp()
                }
            }
        }
    }
}

@Composable
fun DiceWithButtonAndImage(
    modifier: Modifier = Modifier
) {
    var diceImage1 by remember { mutableIntStateOf(getRandomDiceImage()) }
    var diceImage2 by remember { mutableIntStateOf(getRandomDiceImage()) }

    var cajatexto by remember { mutableStateOf("") }
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var eventoCaja: (String) -> Unit = { texto: String ->
            cajatexto = texto
            Log.d("XXXMainActivity", "Caja de texto $cajatexto")
        }

        eventoCaja = ::println

        TextField(
            value = cajatexto,
            onValueChange = { cajatexto = it }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(id = diceImage1),
                contentDescription = getDiceContentDescription(diceImage1),
            )
            Image(
                painter = painterResource(id = diceImage2),
                contentDescription = getDiceContentDescription(diceImage2),
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            diceImage1 = getRandomDiceImage()
            diceImage2 = getRandomDiceImage()
            Log.d(
                "XXXMainActivity",
                "Button Clicked: dado1=${getDiceContentDescription(diceImage1)}, dado2=${getDiceContentDescription(diceImage2)}"
            )
        }) {
            Text(text = stringResource(R.string.roll))
        }
    }
}

private fun getRandomDiceImage(): Int {
    return when ((1..6).random()) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }
}

private fun getDiceContentDescription(imageResource: Int): String = when (imageResource) {
    R.drawable.dice_1 -> "1"
    R.drawable.dice_2 -> "2"
    R.drawable.dice_3 -> "3"
    R.drawable.dice_4 -> "4"
    R.drawable.dice_5 -> "5"
    else -> "6"
}

@Preview
@Composable
fun DiceRollerApp() {
    DiceWithButtonAndImage(
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    )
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
    DiceRoller2026BTheme {
        Greeting("Android")
    }
}