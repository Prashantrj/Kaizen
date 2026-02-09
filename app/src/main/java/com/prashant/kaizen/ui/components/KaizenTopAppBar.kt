package com.prashant.kaizen.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.prashant.kaizen.R
import com.prashant.kaizen.ui.theme.ElectricPurple


@Preview
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KaizenTopAppBar() {

    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF121212)
        ),
        title = {
            Column {
                Text(
                    text = "KAIZEN",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.SansSerif

                )
                Text(
                    text = "Commit. Practice. Master.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.SansSerif
                )


            }
        },
        actions = {
            IconButton(onClick = { }) {
                Icon(
                    painter = painterResource(R.drawable.ic_analytics),
                    contentDescription = "Analytics_icon",
                    tint = Color.White
                )
            }

            IconButton(onClick = { }) {
                Icon(
                    Icons.Default.Settings,
                    contentDescription = "Settings_icon",
                    tint = Color.White
                )
            }

            IconButton(onClick = { }) {
                Icon(
                    painter = painterResource(R.drawable.ic_premium),
                    contentDescription = "Premium_icon",
                    tint = ElectricPurple
                )
            }
        }


    )
}
