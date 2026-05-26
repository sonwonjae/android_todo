package com.example.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.todo.data.local.DatabaseProvider
import com.example.todo.data.local.TodoEntity
import com.example.todo.ui.theme.TodoTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Outline
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android", modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val db = remember {
        DatabaseProvider.getDatabase(context)
    }

    val coroutineScope = rememberCoroutineScope()

    var todos by remember {
        mutableStateOf<List<TodoEntity>>(emptyList())
    }

    var todo by remember {
        mutableStateOf("")
    }

    suspend fun refreshTodos() {
        todos = db.todoDao().getAll()
    }

    LaunchedEffect(Unit) {
        refreshTodos()
    }

    Column(modifier) {
        Text("hello, mr.son", modifier)
        todos.forEach {
            Text(text = it.title)
            it.description?.let { description -> Text(text = description) }
        }
        OutlinedTextField(value = todo, onValueChange = { value ->
            todo = value
        }, label = { Text(text = "new todo") })
        Button(
            onClick = {
                coroutineScope.launch {
                    val title = todo.trim()
                    if (title.isEmpty()) {
                        return@launch
                    }

                    db.todoDao().insertAll(
                        TodoEntity(
                            title = title,
                            description = "",
                            checked = false
                        )
                    )

                    todo = ""
                    refreshTodos()
                }
            }) {
            Text(text = "추가")
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TodoTheme {
        Greeting("Android")
    }
}