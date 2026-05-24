package com.example.navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigation.profile.ProfilePage
import com.example.navigation.ui.theme.NavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle =  SystemBarStyle.dark(
                scrim = android.graphics.Color.MAGENTA
            )
        )
        setContent {

            Navigation()
        }
    }
}

//this is the navigation section for my try app
@Composable
fun Navigation() {
    val appController = rememberNavController()
    NavHost(
        navController = appController,
        startDestination = "home"
    ){
composable("home"){
    Greeting(
        name = "Android",
        modifier = Modifier,
        navController = appController
    )
}

        composable("profile"){
            ProfilePage(navController = appController)
        }

    }
}


//@Composable
//fun ProfilePage(navController: NavController) {
//    Column(
//        modifier = Modifier.fillMaxSize(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        Text("Profile Screen")
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Button(onClick = {
//            navController.popBackStack()  // 👈 this goes BACK
//        }) {
//            Text("Go Back")
//        }
//    }
//}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier,navController:NavController) {

    Column(

        modifier = modifier
            .background(Color.Yellow)
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Text(
            text = "Hello $name!",
        )
        Divider()
        Text(
            text= "ohh yeah you wanna cry you little baby"
        )
        Row() {
            Button(
                onClick = {
                    navController.navigate("profile")
                },

            ) {
                Text(
                    text="click to navigate"

                )

            }

            Spacer(modifier = Modifier.width(20.dp))
            Button(
                onClick = {}
            ) {
                Text(
                    text="click to see magic"
                )

            }
        }
    }



}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NavigationTheme {
        val navController = rememberNavController()
        Greeting(
        name = "Android",
        navController = navController
    )

    }
}