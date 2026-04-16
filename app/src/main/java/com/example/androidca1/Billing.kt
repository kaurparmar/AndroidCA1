package com.example.androidca1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidca1.ui.theme.AndroidCA1Theme

class Billing : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidCA1Theme {
                BillingActivity()
            }
        }
    }
}

@Composable
fun BillingActivity(){
    val context= LocalContext.current
    Column(modifier=Modifier.fillMaxSize().padding(70.dp),horizontalAlignment= Alignment.CenterHorizontally){
        Text("Billing",modifier=Modifier.padding(16.dp),fontSize=30.sp, fontWeight= FontWeight.Bold)
        Text("No Available Bills", color = Color.Gray, modifier = Modifier.padding(16.dp))
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            val intent = Intent(context, PatientManagement::class.java)
            context.startActivity(intent)
        }) {
            Text("Go To Dashboard")

        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview5() {
    AndroidCA1Theme {
BillingActivity()
    }
}