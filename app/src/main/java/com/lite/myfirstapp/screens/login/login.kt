package com.lite.myfirstapp.screens.login



import android.graphics.drawable.Icon
import android.text.method.PasswordTransformationMethod
import androidx.compose.foundation.Image
import com.lite.myfirstapp.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.lite.myfirstapp.navigation.ROUTE_REGISTER
import com.lite.myfirstapp.viewmodel.AuthViewModel


@Composable
fun LoginScreen(navController: NavHostController) {
    val context = LocalContext.current
    val myAuth = AuthViewModel(navController, context)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center


    ) {
        Text(
            text = "LOGIN",
            fontSize = 32.sp,
            fontFamily = FontFamily.Monospace,
            color = Color.Magenta

        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Already have an account? Login here",
            fontSize = 24.sp,
            color = Color.Cyan,
            fontFamily = FontFamily.SansSerif
        )
        Spacer(modifier = Modifier.height(20.dp))
        Image(
            painter = painterResource(id = R.drawable.webb),
            contentDescription = "applogo",
            modifier = Modifier.size(150.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        var email by remember { mutableStateOf(value = "") }
        var password by remember { mutableStateOf(value = "") }
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Enter email address") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            leadingIcon={
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription= "emailicon"
                )
            }
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Enter password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
                    leadingIcon={
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription= "lockicon"
                )
            }
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { myAuth.login(email, password)},
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red,
                contentColor = Color.Green
            )
        ) {
            Text(text = "LOGIN", fontSize = 24.sp,)
        }
        //text button-Text that is clickable
        TextButton(
            onClick = {navController.navigate(ROUTE_REGISTER)}
        ) {
            Text(
                text = "Don't have an account?Register Here"
            )
        }


    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen(navController=rememberNavController())
}