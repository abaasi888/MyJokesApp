package tevanox.com.myjokesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview  // ← THIS WAS MISSING
import androidx.compose.ui.unit.dp
import tevanox.com.myjokesapp.ui.theme.MyJokesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyJokesAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

data class JokeModel(
    val id: Int,
    val question: String,
    val answer: String,
    var answerIsVisible: Boolean = false
)

@Composable
fun MyApp(modifier: Modifier = Modifier) {
    // Create an array of jokes
    val jokes = listOf(
        JokeModel(
            id = 1,
            question = "What time is it when an elephant sits on your fence",
            answer = "Time to get a new fence",
            answerIsVisible = false
        ),
        JokeModel(
            id = 2,
            question = "What is red and smells like blue paint?",
            answer = "Red paint",
            answerIsVisible = false
        ),
        JokeModel(
            id = 3,
            question = "What is the difference between a snowman and a snowwoman?",
            answer = "Snowballs",
            answerIsVisible = false
        ),
        JokeModel(
            id = 4,
            question = "What do you call a cow with no legs?",
            answer = "Ground beef",
            answerIsVisible = false
        ),
        JokeModel(
            id = 5,
            question = "What did the mother buffalo say to her child when she left him at kindergarten?",
            answer = "Bison",
            answerIsVisible = false
        )
    )

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(jokes) { joke ->
            JokeCard(joke = joke)
        }
    }
}

@Composable
fun JokeCard(joke: JokeModel) {
    var isAnswerVisible by remember { mutableStateOf(joke.answerIsVisible) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Question
            Text(
                text = joke.question,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Answer (visible after click)
            if (isAnswerVisible) {
                Text(
                    text = joke.answer,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Button to toggle answer visibility
            Button(
                onClick = { isAnswerVisible = !isAnswerVisible },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isAnswerVisible) "Hide Answer" else "Show Answer")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyAppPreview() {
    MyJokesAppTheme {
        MyApp()
    }
}