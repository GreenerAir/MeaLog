package GreenerAIr.Hplus.MeaLog.intro

import GreenerAIr.Hplus.MeaLog.mainFrags.entrance
import GreenerAIr.Hplus.MeaLog.resources.MeaLogTheme
import GreenerAIr.Hplus.MeaLog.resources.RoundedInputField
import GreenerAIr.Hplus.MeaLog.resources.ThemeAwareLogo
import GreenerAIr.Hplus.MeaLog.resources.stringResource
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class LogIn : ComponentActivity() {
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = Firebase.auth

        setContent {
            MeaLogTheme {
                LoginForm(auth)
            }
        }
    }
}
@Composable
fun LoginForm(auth: FirebaseAuth) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {

        Column(modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
            verticalArrangement = Arrangement.Center){

            ThemeAwareLogo(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Email field
            RoundedInputField(
                value = email,
                onValueChange = { email = it },
                placeholder = stringResource("email")
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Password field
            RoundedInputField(
                value = password,
                onValueChange = { password = it },
                placeholder = stringResource("password"),
                isPassword = true
            )

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                FloatingActionButton(
                    onClick = { attemptLogin(email, password, auth, context = context) { message -> errorMessage = message } },
                    modifier = Modifier.width(50.dp).height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(Icons.Filled.Add,"LogIn", tint = MaterialTheme.colorScheme.background)
                }

                Spacer(modifier = Modifier.height(12.dp))

                FloatingActionButton(
                    onClick = { goToSignIn(context = context) },
                    modifier = Modifier.width(50.dp).height(50.dp),
                    containerColor = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(12.dp)

                ) {
                    Icon(Icons.Filled.ArrowForward, "LogIn", tint = MaterialTheme.colorScheme.background)
                }
            }
        }


    }
}
private fun goToSignIn(context: Context){
    val intent = Intent(context, SignIn::class.java)
    context.startActivity(intent)
}
private fun attemptLogin(email: String, password: String, auth: FirebaseAuth, context: Context, onError: (String) -> Unit) {
    if (email.isBlank() || password.isBlank()) {
        onError("Please enter both email and password")
        return
    }

    auth.signInWithEmailAndPassword(email, password)
        .addOnCompleteListener { task ->
            if (task.isSuccessful) {
                println("Login successful!")
                val intent = Intent(context, entrance::class.java)
                context.startActivity(intent)
            } else {
                val errorMsg = task.exception?.message ?: "Login failed"
                println("Login failed:             $errorMsg")
                onError(errorMsg)
            }
        }
}
