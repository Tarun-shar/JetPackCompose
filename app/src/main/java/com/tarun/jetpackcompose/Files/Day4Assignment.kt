package com.tarun.jetpackcompose.Files

import android.widget.Toast
import com.tarun.jetpackcompose.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tarun.jetpackcompose.Modules.LazyRowModule
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import com.tarun.jetpackcompose.Modules.LazyColumnModel
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.platform.LocalContext



val LazyRowList = listOf(
    LazyRowModule(R.drawable.profile, "App One"),
    LazyRowModule(R.drawable.profile, "App Two"),
    LazyRowModule(R.drawable.profile, "App Three"),
    LazyRowModule(R.drawable.profile, "App Four"),
    LazyRowModule(R.drawable.profile, "App Five")
)

val LazyColumnList = listOf(
    LazyColumnModel(R.drawable.profile, "App One", "Android Developer", R.drawable.rating),
    LazyColumnModel(R.drawable.profile, "App Two", "Frontend Developer", R.drawable.rating),
    LazyColumnModel(R.drawable.profile, "App Three", "Backend Developer", R.drawable.rating),
    LazyColumnModel(R.drawable.profile, "App Four", "RN Developer", R.drawable.rating),
    LazyColumnModel(R.drawable.profile, "App Five", "Devops Engineer", R.drawable.rating)
)


@Composable
@Preview(showSystemUi = true)
fun LazyListing() {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.9f)
                .padding(5.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)

        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Featured Apps", fontSize = 20.sp, fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(items = LazyRowList) { app ->
                        CardRow(app.icon, app.name)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(items = LazyColumnList) { app ->
                        CardColumn(app.image, app.name, app.developer, app.rating)
                    }
                }
            }
        }

    }
}

@Composable
fun CardColumn(
    image: Int,
    name: String,
    developer: String,
    rating: Int
) {
    val context = LocalContext.current

    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(15.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = image),
                contentDescription = null,
                modifier = Modifier.size(60.dp)
            )

            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(2f)) {
                Text(text = name, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = developer, fontSize = 12.sp, color = Color.DarkGray)
                Spacer(modifier = Modifier.height(6.dp))
                Image(
                    painter = painterResource(id = rating),
                    contentDescription = null,
                    modifier = Modifier.height(15.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button(
                onClick = {
                    Toast.makeText(context, "App Installed Successfully!", Toast.LENGTH_SHORT).show()
                },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50),
                    contentColor = Color.White
                ),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp), // smaller padding
                modifier = Modifier.width(IntrinsicSize.Min) // make width minimum required for content
            ) {
                Text(
                    text = "INSTALL",
                    fontSize = 10.sp
                )
            }

        }
    }
}


@Composable
fun CardRow(image: Int, name: String) {

    Row {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(id = image),
                contentDescription = null,
                modifier = Modifier.size(60.dp)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = name,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center, // ✅ centers text content
            )
        }

        Spacer(modifier = Modifier.width(10.dp))
    }
}

