package com.example.mmunozloginapp.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.example.mmunozloginapp.ui.theme.MMunozLoginAppTheme

@Composable
fun LoginScreen(
    navController: NavController,
    innerPadding : PaddingValues
){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)

    ) {
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            Box(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                AsyncImage(
                    model = "data:image/jpeg;base64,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",
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(topStart = 30.dp, bottomStart = 30.dp, bottomEnd = 30.dp))
                        .background(Color.White)
                        .align(Alignment.Center),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = "icono",
                        modifier = Modifier.size(60.dp)
                    )
                }
            }

        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(2f)
                .clip(RoundedCornerShape(topStart = 80.dp))
                .background(Color(0xFFfdfdfd)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ){
            Text(
                text = "Login",
                fontSize = 40.sp,
                modifier = Modifier
                    .padding(top = 40.dp)
            )

            TextField("Email")
            PasswordTextField("Password")

            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black
                ),
                shape = RoundedCornerShape(topStart = 16.dp, bottomStart = 16.dp, bottomEnd = 16.dp),
                modifier = Modifier
                    .padding(horizontal = 30.dp)
                    .fillMaxWidth()
                    .height(65.dp)
            ) {
                Text("Login",
                    fontSize = 18.sp,
                    color = Color.Gray)
            }

            Text("Don't have any account? Sing Up",
                modifier = Modifier
                    .padding(top = 50.dp)
                    .clickable{navController.navigate(RegisterRoute)}
            )
        }
    }
}

@Preview(
    showSystemUi = true
)
@Composable
fun LoginScreenView(){
    MMunozLoginAppTheme {
        LoginScreen( navController = rememberNavController(),
            innerPadding = PaddingValues(0.dp)
        )
    }
}