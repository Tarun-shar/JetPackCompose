package com.tarun.jetpackcompose.Files

import android.R.attr.onClick
import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tarun.jetpackcompose.R
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.vector.ImageVector

// Task 3 -> Profile UI Task

@Composable
@Preview(showSystemUi = true)
fun ProfileUITask() {

    var isFollowing by rememberSaveable { mutableStateOf(false) }
    var isLiked by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Gray),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(0.9f)
                .wrapContentHeight(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        )
        {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp)
                    .background(Color.White),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = "profile image",
                    modifier = Modifier
                        .size(110.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color.Gray, CircleShape),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Tarun Sharma",
                    fontSize = 22.sp,
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Android App Developer",
                    fontSize = 16.sp,
                    fontFamily = FontFamily.Default,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "I create UI designs for mobile Apps",
                    fontSize = 14.sp,
                    fontFamily = FontFamily.Default,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    // Follow Button
                    Button(
                        onClick = {
                            if (isFollowing) isFollowing = false else isFollowing = true
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isFollowing) Color.Gray else Color(0xFF007BFF)
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .height(45.dp)
                            .width(140.dp)
                    ) {
                        Text(
                            text = if (isFollowing) "Following" else "Follow",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Like Section (Icon + Text)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = if (isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Like Button",
                            tint = if (isLiked) Color.Red else Color.Gray,
                            modifier = Modifier
                                .size(36.dp)
                                .clickable { isLiked = !isLiked }
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        Text(
                            text = if (isLiked) "Liked" else "Like",
                            fontSize = 14.sp,
                            color = if (isLiked) Color.Red else Color.Gray,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }



                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ShowRow("1.2K", "Followers")
                    Spacer(modifier = Modifier.width(50.dp))
                    ShowRow("220", "Posts")
                }

            }
        }

    }
}

@Composable
fun ShowRow(number: String, text: String) {

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = number, fontSize = 16.sp, color = Color.Black, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(6.dp))

        Text(text = text, fontSize = 14.sp, color = Color.DarkGray)
    }

}

// Task 1 -> Counter App
@Composable
@Preview(showSystemUi = true)
fun CounterApp() {

    // ✅ Use rememberSaveable instead of remember for save the count value in screen rotate case
    var count by rememberSaveable  {
        mutableStateOf(0)
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "$count", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Row {
            Button(onClick = {
                count++
            }) {
                Text(text = "Increase", fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.width(20.dp))

            Button(onClick = {
                count = 0;
            }) {
                Text(text = "Reset", fontSize = 16.sp)
            }
        }


    }
}


// Task 2 -> Change image color on click
/*
@Composable
@Preview(showSystemUi = true)
fun HandClick() {

    var isClicked by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter = painterResource(id = R.drawable.hand_blue),
            contentDescription = "",
            modifier = Modifier
                .size(70.dp)
                .clickable{
                    if(isClicked) isClicked = false else isClicked = true
                },
            colorFilter = ColorFilter.tint(
                if (isClicked) Color.Blue else Color.Gray
            )
        )
    }
}*/
