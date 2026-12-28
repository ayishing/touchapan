package com.example.touchapan

import android.os.Bundle
import android.service.autofill.OnClickAction
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

import com.example.touchapan.ui.theme.TouchapanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TouchapanTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyFirstScreen()
                }
            }
        }
    }
}



@Composable
fun MyFirstScreen(){
   Column(verticalArrangement = Arrangement.spacedBy(20.dp), horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.background(
       Color.Magenta)
       .fillMaxSize()) {
       Text(text = "Welcome to touch a pan", color = Color.White)
       Button (
           onClick = {
               println("HELLO GUYS")
           }, modifier = Modifier.background(Color.White))
           {
               Text(text = "Say hello", color = Color.Magenta)
           }

       Button (
           onClick = {
               println("GOOOOOD BUY GUYS")
           }){
           Text("Say Goodbye")
       }
   }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TouchapanTheme {
        MyFirstScreen()
    }
}