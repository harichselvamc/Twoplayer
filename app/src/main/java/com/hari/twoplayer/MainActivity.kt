package com.hari.twoplayer

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.hari.twoplayer.ui.theme.TwoplayerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TwoplayerTheme {
                twoplayerui()

            }
        }
    }
}



@Composable
fun twoplayerui(){



    var whiteboxstate by remember {
        mutableStateOf<Int?>(null)


    }
    var blackboxstate by remember {
        mutableStateOf<Int?>(null)


    }

    Column(
        Modifier.fillMaxSize()
    ){

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxWidth().weight(1f).background(Color.White).clickable{
                whiteboxstate=(1..12).random()
            }
        ){
            Text(
                text = whiteboxstate?.toString()?:"WHITE BOX",
                color =Color.Black,
                fontSize = 40.sp

            )
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxWidth().weight(1f).background(Color.Black).clickable{
                blackboxstate=(1..12).random()
            }
        ){
            Text(
                text = blackboxstate?.toString()?:"BLACK BOX",
                color =Color.White,
                fontSize = 40.sp

            )
        }


    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun previewtwoplayerui(){
    twoplayerui()
}
