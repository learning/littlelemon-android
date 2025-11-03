package com.example.littlelemon

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.edit
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.littlelemon.ui.theme.LittleLemonTheme

@Composable
fun Profile(navController: NavHostController) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("little-lemon-prefs", android.content.Context.MODE_PRIVATE) }
    var firstName by remember { mutableStateOf(prefs.getString("firstName", "") ?: "") }
    var lastName by remember { mutableStateOf(prefs.getString("lastName", "") ?: "") }
    var email by remember { mutableStateOf(prefs.getString("email", "") ?: "") }

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        // Header with logo at top
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(160.dp, 40.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Profile information:")

        Spacer(modifier = Modifier.height(16.dp))

        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
            Text(text = "First name: $firstName")
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Last name: $lastName")
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Email: $email")
        }

        Spacer(modifier = Modifier.weight(1f))

        androidx.compose.material3.Button(
            onClick = {
                prefs.edit { clear() }
                navController.navigate("onboarding")
            },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 24.dp),
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.primary2)
            )
        ) {
            Text(text = "Log out", color = Color.Black)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    LittleLemonTheme {
        Profile(rememberNavController())
    }
}