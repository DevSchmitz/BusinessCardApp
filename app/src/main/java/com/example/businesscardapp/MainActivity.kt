package com.example.businesscardapp

import android.media.Image
import android.media.audiofx.Equalizer
import android.os.Bundle
import android.os.Message
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.runtime.ComposeCompilerApi
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.input.pointer.PointerId
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role.Companion.Image
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.businesscardapp.ui.theme.BusinessCardAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BusinesCardInfoApp()
                }
            }
        }
    }
}

@Composable
fun BusinesCardInfoApp() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD5E8D4)),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        ProfileSection(
            imageCard = painterResource(R.drawable.android_logo),
            fullNameText = "Andrew Fedotov",
            titleText = "Android Developer",
            modifier = Modifier.weight(1f)
        )
        Column(modifier = Modifier.padding(bottom = 32.dp)) {
            ContactRow(
                iconCard = Icons.Default.Phone,
                infoTextIcon = "+380994574496",
                colorTint = Color(0xFF3ddc84)
            )
            ContactRow(
                iconCard = Icons.Default.Share,
                infoTextIcon = "@AndrewFedotov",
                colorTint = Color(0xFF3ddc84)
            )
            ContactRow(
                iconCard = Icons.Default.Email,
                infoTextIcon = "andrew.fedotov@gmail.com",
                colorTint = Color(0xFF3ddc84)
            )
        }
    }
}



@Composable
fun ProfileSection(
    imageCard: Painter, fullNameText: String, titleText: String, modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = imageCard,
            contentDescription = null,
            modifier = Modifier
                .size(120.dp)
                .background(Color(0xFF073042))
        )
        Text(
            text = fullNameText,
            fontSize = 45.sp,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
        )
        Text(
            text = titleText,
            color = Color(0xFF006D3B),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ContactRow(
    iconCard: ImageVector,
    infoTextIcon: String,
    colorTint:Color,
    modifier: Modifier = Modifier
) {
    Row(verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.padding(8.dp)
    ) {
        Icon(
            imageVector = iconCard,
            contentDescription = null,
            tint = colorTint
        )
        Text(
            text = infoTextIcon,
            modifier = Modifier.padding(start = 8.dp)
        )
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BirthdayCardPreview() {
    BusinessCardAppTheme {
        BusinesCardInfoApp()
    }
}