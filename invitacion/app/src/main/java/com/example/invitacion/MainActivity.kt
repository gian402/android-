package com.example.invitacion
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.invitacion.ui.theme.InvitacionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent{
            InvitacionTheme{
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GreetingImage(
                        message = "bienvenidos al sistema de android",
                        from = " inicio ",
                        extra ="salir",
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

        }

    }
}

@Composable
fun GreetingText(message: String, from: String, extra: String,modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize()
    ) {
        Text(
            text = message,
            fontSize = 60.sp,
            lineHeight = 60.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .offset(y =90.dp)


        )

        Text(
            text = from,
            fontSize = 36.sp,
            modifier = Modifier
                .padding(17.dp)
                .align(alignment = Alignment.Start)
                .offset(y = 300.dp)
        )

        Text(
            text = extra,
            fontSize = 36.sp,
            modifier = Modifier
                .padding(17.dp)
                .align(alignment = Alignment.End)
                .offset(y = 223.dp)

        )


    }

}

@Composable
fun GreetingImage(message: String, from: String, extra: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.ic_launcher_background)
    val image1 = painterResource(R.drawable.ic_launcher_foreground)

    Box(modifier) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 1.1F,
            modifier = Modifier.fillMaxSize()
        )

        Image(
            painter = image1,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 1.5F,
            modifier = Modifier.fillMaxSize()
                .offset(y = (-200).dp)
        )

        GreetingText(
            message = message,
            from = from,
            extra = extra,
            modifier = Modifier
                .fillMaxSize()
                .padding(7.dp)

        )

    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    InvitacionTheme {
        GreetingImage("bienvenidos al sistema de android  ", from = "inicio",extra="salir")

    }
}