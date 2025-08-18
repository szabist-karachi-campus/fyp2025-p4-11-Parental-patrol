package com.example.parental1

import androidx.compose.foundation.layout.*//provides layout related components
import androidx.compose.material3.Button
import androidx.compose.material3.Text//provides text material
import androidx.compose.material3.TextField//for user input
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier//layout modifier
import androidx.compose.ui.unit.dp//use for layout dimensions

@Composable//it can built ui components in jetpack compose
fun MainScreen(
    modifier: Modifier = Modifier,//use for modifying the layout
    onNavigateToVerification: () -> Unit,//navigates different screens
    onNavigateToForgotPassword: () -> Unit,
    onNavigateToSignup: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onSignup: (String, String) -> Unit // Updated to accept name and email as parameters
) {
    var name by remember { mutableStateOf("") }//store current values of name and email fields
    var email by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()//expand the column to take up the entire screen
            .padding(16.dp),
        verticalArrangement = Arrangement.Center//center alignment
    ) {
        Text(text = "Welcome to Parental Control App")

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = name,
            onValueChange = { name = it },//updates whenever the text changes
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { onSignup(name, email) }) {  // Pass name and email to the onSignup function
            Text(text = "Sign Up")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onNavigateToVerification) {
            Text(text = "Go to Verification")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onNavigateToForgotPassword) {
            Text(text = "Forgot Password")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onNavigateToSignup) {
            Text(text = "Sign Up")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onNavigateToLogin) {
            Text(text = "Login")
        }
    }
}
