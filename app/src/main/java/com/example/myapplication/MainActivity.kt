package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.ui.MainState
import com.example.myapplication.ui.MainViewModel
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    val viewModel = MainViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val state = viewModel.state.collectAsStateWithLifecycle().value

                    Greeting(
                        state = state,
                        modifier = Modifier.padding(innerPadding),
                        valueChange = {
                            viewModel.search(it)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(
    state: MainState,
    modifier: Modifier = Modifier,
    valueChange: (String) -> Unit
) {
    Column {
        TextField(
            value = state.currentQuery.orEmpty(),
            onValueChange = valueChange
        )

        when {
            !state.errorMessage.isNullOrBlank() -> Text(
                text = "Error: ${state.errorMessage}",
            )

            !state.cityName.isNullOrBlank() && !state.temperature.isNullOrBlank() -> {
                Text(
                    text = "City: ${state.cityName}",
                )
                Text(
                    text = "Temperature: ${state.temperature}",
                )
            }

            state.isLoading -> CircularProgressIndicator()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
//        Greeting("Android")
    }
}