package com.example.androidca1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import com.example.androidca1.ui.theme.AndroidCA1Theme

class PatientManagement : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidCA1Theme {
                Dashboard()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Dashboard(){
    var expanded by remember{ mutableStateOf(false) }
    val context= LocalContext.current
    TopAppBar(
        title = { Text("Patient Management") },
        actions = {

            IconButton(onClick = { expanded = true }) {
                Icon(
                    imageVector =  Icons.Default.MoreVert,
                    contentDescription = "Menu",
                    modifier=Modifier.size(900.dp)

                )
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Patient Profile") },
                    onClick = {
                        val intent= Intent(context,PatientProfile::class.java)
                        intent.putExtra("name","Aman")
                        intent.putExtra("age","70")
                        intent.putExtra("department","OPD")
                        context.startActivity(intent)
                    }
                )
                DropdownMenuItem(
                    text = { Text("Appointments") },
                    onClick = {
                        val intent = Intent(context, Appointments::class.java)
                        context.startActivity(intent)
                    }
                )

                DropdownMenuItem(
                    text = { Text("Billing") },
                    onClick = {
                        val intent= Intent(context,Billing::class.java)
                        context.startActivity(intent)

                    }
                )
            }
        }
    )

    Column(modifier=Modifier.fillMaxSize(), verticalArrangement= Arrangement.Center, horizontalAlignment= Alignment.CenterHorizontally){
        Text("Dashboard",fontSize=30.sp,modifier=Modifier.padding(10.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    AndroidCA1Theme {
        Dashboard()
    }
}