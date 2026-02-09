package com.prashant.kaizen.ui.components


import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.prashant.kaizen.ui.theme.ElectricPurple


@Composable
fun FloatingButton(onClick: () -> Unit) {

    FloatingActionButton(
        onClick =  onClick ,
        containerColor = ElectricPurple,
        contentColor = Color.White,
        shape = RoundedCornerShape(16.dp),
        elevation = FloatingActionButtonDefaults.elevation(4.dp)
    ) {

        Icon(Icons.Filled.Add, contentDescription = null)
    }
}


