package com.tarun.jetpackcompose.Files

import androidx.compose.foundation.Image
import com.tarun.jetpackcompose.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
@Preview(showSystemUi = true)
fun ProfileUI() {

    val isOnline = true

    Column(
        modifier = Modifier
            .padding(WindowInsets.statusBars.asPaddingValues())
    ) {

        Column(
            modifier = Modifier
                .padding(top = 30.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            // Replace your Image() code with this Box block inside Column
            Box(
                modifier = Modifier.size(120.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                // Profile Image
                Image(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = "Profile_Image",
                    modifier = Modifier
                        .size(110.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color.Gray, CircleShape),
                    contentScale = ContentScale.Crop
                )

                // Online Status Dot
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .clip(CircleShape)
                        .background(if (isOnline) Color.Green else Color.Gray)
                        .border(2.dp, Color.White, CircleShape)
                )
            }


            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "Tarun Sharma",
                fontSize = 20.sp,
                color = Color.Black,
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(30.dp))


            HeadingRow("Information")

            Spacer(modifier = Modifier.height(16.dp))

            InfoRow(R.drawable.phone, "8000178738", Color.Black)

            Spacer(modifier = Modifier.height(8.dp))

            InfoRow(R.drawable.baseline_email_24, "tarun@gmail.com", Color.Black)

            Spacer(modifier = Modifier.height(24.dp))

            HeadingRow("Related Information")

            Spacer(modifier = Modifier.height(16.dp))

            InfoRow(R.drawable.baseline_double_arrow_24, "Outlet Name:  Microsoft", Color.Black)

            Spacer(modifier = Modifier.height(8.dp))

            InfoRow(R.drawable.baseline_double_arrow_24, "Area:  E-138, E Block, Sector 63, Noida, Chotpur, Uttar Pradesh, 201301", Color.Black)

            Spacer(modifier = Modifier.height(24.dp))

            Divider(
                color = Color.Gray,
                thickness = 2.dp,
                modifier = Modifier.padding(horizontal = 10.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            InfoRow(R.drawable.baseline_logout_24, "Logout", Color.Red)

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Version - 1.0.0",
                fontSize = 16.sp,
                color = Color.Black,
                fontFamily = FontFamily.Default
            )

        }
    }

}

@Composable
fun HeadingRow(text:String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Divider(
            color = Color.Blue,
            thickness = 2.dp,
            modifier = Modifier.padding(horizontal = 10.dp)
        )

    }
}

@Composable
fun InfoRow(
    icon: Int,
    text: String,
    textColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = icon),
            contentDescription = "icon",
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            fontSize = 16.sp,
            color = textColor
        )
    }
}



// show simple text
/*
@Composable
fun ShowGreeting(name: String) {

    Column(
        modifier = Modifier.padding(WindowInsets.statusBars.asPaddingValues())// pushes below status bar
    ) {
        Text(
            text = "Hello $name",
            modifier = Modifier
                .padding(8.dp)
                .background(Color.Yellow)

        )
    }

}*/
