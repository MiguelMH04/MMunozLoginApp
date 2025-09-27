package com.example.mmunozloginapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mmunozloginapp.Screens.LoginRoute
import com.example.mmunozloginapp.Screens.LoginScreen
import com.example.mmunozloginapp.Screens.RegisterRoute
import com.example.mmunozloginapp.Screens.RegisterScreen
import com.example.mmunozloginapp.ui.theme.MMunozLoginAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MMunozLoginAppTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = LoginRoute
                    ){
                        composable <LoginRoute> {
                            LoginScreen(
                            navController = navController,
                            innerPadding = innerPadding
                        ) }
                        composable <RegisterRoute> {
                            RegisterScreen(
                                navController = navController,
                                innerPadding = innerPadding
                            )
                        }
                    }
                }
            }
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
    MMunozLoginAppTheme {
        Greeting("Android")
    }
}